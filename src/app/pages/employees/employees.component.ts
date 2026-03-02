import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule, FormBuilder, FormGroup, Validators } from '@angular/forms';
import { EmployeeService } from '../../core/services/employee.service';

@Component({
  selector: 'app-employees',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './employees.component.html',
  styleUrls: ['./employees.component.css']
})
export class EmployeesComponent implements OnInit {

  employees: any[] = [];
  form!: FormGroup;
  editingId: number | null = null;

  constructor(
    private fb: FormBuilder,
    private service: EmployeeService
  ) {}

  ngOnInit(): void {
    this.form = this.fb.group({
      firstName: ['', Validators.required],
      lastName: ['', Validators.required],
      email: ['', Validators.required],
      department: ['', Validators.required],
      role: ['', Validators.required],
      phone: ['', Validators.required]
    });

    this.loadEmployees();
  }

  loadEmployees() {
    this.service.getAll().subscribe(res => {
      this.employees = res;
    });
  }

  onSubmit() {
    if (this.form.invalid) return;

    const data = this.form.value;

    if (this.editingId !== null) {
      this.service.update(this.editingId, data).subscribe(() => {
        this.loadEmployees();
        this.resetForm();
      });
    } else {
      this.service.create(data).subscribe(() => {
        this.loadEmployees();
        this.resetForm();
      });
    }
  }

  edit(emp: any) {
    this.editingId = emp.id;
    this.form.patchValue(emp);
  }

  delete(id: number) {
    if (confirm('Are you sure?')) {
      this.service.delete(id).subscribe(() => {
        this.loadEmployees();
      });
    }
  }

  resetForm() {
    this.form.reset();
    this.editingId = null;
  }
}
