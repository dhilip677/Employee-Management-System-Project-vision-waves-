import { Employee } from './employee.model';

export enum AttendanceStatus {
  PRESENT = 'PRESENT',
  ABSENT = 'ABSENT',
  LEAVE = 'LEAVE'
}

export interface Attendance {
  id?: number;
  employeeId: number;   // 🔥 change here
  status: string;
  date: string;
}
