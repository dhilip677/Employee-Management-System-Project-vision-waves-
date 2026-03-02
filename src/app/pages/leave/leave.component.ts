
import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule, FormBuilder, FormGroup, Validators } from '@angular/forms';
import { LeaveService } from '../../core/services/leave.service';

@Component({
  selector: 'app-leave',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './leave.component.html',
  styleUrls: ['./leave.component.css']
})
export class LeaveComponent implements OnInit {

  form!: FormGroup;
  leaves: any[] = [];
  editId: number | null = null;

  constructor(
    private fb: FormBuilder,
    private service: LeaveService
  ) {}

  ngOnInit(): void {
    this.form = this.fb.group({
      employeeId: ['', Validators.required],
      startDate: ['', Validators.required],
      endDate: ['', Validators.required],
      reason: ['', Validators.required]
    });

    this.load();
  }

  load(): void {
    this.service.getAll().subscribe(res => {
      this.leaves = res;
    });
  }

  submit(): void {

    if (this.form.invalid) return;

    const payload = this.form.value;

    if (this.editId) {
      this.service.update(this.editId, payload).subscribe(() => {
        this.reset();
      });
    } else {
      this.service.create(payload).subscribe(() => {
        this.reset();
      });
    }
  }

  edit(leave: any): void {
    this.editId = leave.id;
    this.form.patchValue({
      employeeId: leave.employeeId,
      startDate: leave.startDate,
      endDate: leave.endDate,
      reason: leave.reason
    });
  }

  delete(id: number): void {
    if (!confirm("Delete this leave?")) return;

    this.service.delete(id).subscribe(() => {
      this.load();
    });
  }

  reset(): void {
    this.form.reset();
    this.editId = null;
    this.load();
  }
}
