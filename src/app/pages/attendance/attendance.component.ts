import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import {
  ReactiveFormsModule,
  FormBuilder,
  FormGroup,
  Validators
} from '@angular/forms';
import { AttendanceService } from '../../core/services/attendance.service';

@Component({
  selector: 'app-attendance',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './attendance.component.html',
  styleUrls: ['./attendance.component.css']
})
export class AttendanceComponent implements OnInit {

  form!: FormGroup;
  attendanceList: any[] = [];
  loading = false;

  constructor(
    private fb: FormBuilder,
    private service: AttendanceService
  ) {}

  ngOnInit(): void {

    this.form = this.fb.group({
      employeeId: ['', [Validators.required, Validators.pattern("^[0-9]+$")]],
      status: ['PRESENT', Validators.required],
      date: ['', Validators.required]
    });

    this.load();
  }

  // ================= LOAD =================
  load(): void {
    this.loading = true;

    this.service.getAll().subscribe({
      next: (res) => {
        this.attendanceList = res;
        this.loading = false;
      },
      error: (err) => {
        console.error('Load error:', err);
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

    const employeeId = Number(this.form.value.employeeId);

    if (!employeeId) {
      alert("Valid Employee ID enter பண்ணுங்க");
      return;
    }

    const payload = {
      employeeId: employeeId,      // 🔥 IMPORTANT FIX
      status: this.form.value.status,
      date: this.form.value.date   // YYYY-MM-DD (correct format)
    };

    console.log("Sending payload:", payload);

    this.service.create(payload).subscribe({
      next: () => {
        this.load();
        this.form.reset({
          employeeId: '',
          status: 'PRESENT',
          date: ''
        });
      },
      error: (err) => {
        console.error("Save error:", err);
      }
    });
  }

  // ================= DELETE =================
  delete(id: number): void {

    if (!id) return;

    if (!confirm("Are you sure you want to delete?")) return;

    this.service.delete(id).subscribe({
      next: () => {
        this.load();
      },
      error: (err) => {
        console.error("Delete error:", err);
      }
    });
  }
}
