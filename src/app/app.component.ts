import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { EmployeesComponent } from './pages/employees/employees.component';
import { AttendanceComponent } from './pages/attendance/attendance.component';
import { LeaveComponent } from './pages/leave/leave.component';
import { PerformanceComponent }
from './pages/performance/performance.component';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [
    CommonModule,
    EmployeesComponent,
    AttendanceComponent ,  // ✅ ADD THIS
    LeaveComponent ,
    PerformanceComponent
  ],
  template: `
    <div class="container">

      <!-- Employees Section -->
      <app-employees></app-employees>

      <hr style="margin:40px 0;">

      <!-- Attendance Section -->
      <app-attendance></app-attendance>

      <app-leave></app-leave>

      <app-performance> </app-performance>

    </div>
  `
})
export class AppComponent {}
