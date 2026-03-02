import { Employee } from './employee.model';

export interface Performance {
  id?: number;
  review: string;
  rating: number;
  employeeId: number;
  employee?: any;
}
