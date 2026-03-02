import { Attendance } from './attendance.model';
import { Performance } from './performance.model';

export interface Leave {
  id?: number;
  startDate: string;
  endDate: string;
  reason: string;
  employeeId: number;

  employee?: {
    id: number;
    firstName: string;
    lastName: string;
    email: string;
    department: string;
    role: string;
    phone: string;
  };
}
