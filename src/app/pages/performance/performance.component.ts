import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import {
  ReactiveFormsModule,
  FormBuilder,
  FormGroup,
  Validators
} from '@angular/forms';
import { PerformanceService } from '../../core/services/performance.service';

@Component({
  selector: 'app-performance',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './performance.component.html',
  styleUrls: ['./performance.component.css']
})
export class PerformanceComponent implements OnInit {

  form!: FormGroup;
  performances: any[] = [];
  editId: number | null = null;
  loading = false;

  constructor(
    private fb: FormBuilder,
    private service: PerformanceService
  ) {}

  ngOnInit(): void {

    this.form = this.fb.group({
      employeeId: ['', [Validators.required, Validators.pattern("^[0-9]+$")]],
      review: ['', Validators.required],
      rating: ['', [Validators.required, Validators.min(1), Validators.max(10)]]
    });

    this.load();
  }

  // ================= LOAD =================
  load(): void {
    this.loading = true;

    this.service.getAll().subscribe({
      next: (res) => {
        console.log("Performance data:", res);
        this.performances = res;
        this.loading = false;
      },
      error: (err) => {
        console.error("Load error:", err);
        this.loading = false;
      }
    });
  }

  // ================= SUBMIT =================
  submit(): void {

    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }

    const payload = {
      employeeId: Number(this.form.value.employeeId),
      review: this.form.value.review,
      rating: Number(this.form.value.rating)
    };

    if (this.editId) {
      this.service.update(this.editId, payload).subscribe({
        next: () => this.reset(),
        error: (err) => console.error("Update error:", err)
      });
    } else {
      this.service.create(payload).subscribe({
        next: () => this.reset(),
        error: (err) => console.error("Create error:", err)
      });
    }
  }

  // ================= EDIT =================
  edit(performance: any): void {

    this.editId = performance.id;

    this.form.patchValue({
      employeeId: performance.employeeId,
      review: performance.review,
      rating: performance.rating
    });
  }

  // ================= DELETE =================
  delete(id: number): void {

    if (!confirm("Delete this performance record?")) return;

    this.service.delete(id).subscribe({
      next: () => this.load(),
      error: (err) => console.error("Delete error:", err)
    });
  }

  // ================= RESET =================
  reset(): void {
    this.form.reset();
    this.editId = null;
    this.load();
  }
}
