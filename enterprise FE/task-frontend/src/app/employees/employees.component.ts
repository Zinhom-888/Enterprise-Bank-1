
import { Component, OnInit } from '@angular/core';
import { EmployeeService } from '../services/employee.service';

@Component({
  selector: 'app-employees',
  templateUrl: './employees.component.html',
  styleUrls: ['./employees.component.css']
})
export class EmployeesComponent implements OnInit {

  showForm: boolean = false;
  isEditing: boolean = false;

  employees: any[] = [];

  employee: any = this.emptyEmployee();

  constructor(private employeeService: EmployeeService) { }

  ngOnInit(): void {
    this.loadEmployees();
  }

  loadEmployees(): void {
    this.employeeService.getAllEmployees().subscribe({
      next: (data) => {
        this.employees = data;
      },
      error: (error) => {
        console.error(error);
        alert('Failed to load employees');
      }
    });
  }

  emptyEmployee(): any {
    return {
      employeeId: null,
      fullName: '',
      email: '',
      phone: '',
      username: '',
      password: '',
      accountStatus: 'Active',
      hireDate: '',
      departmentId: null,
      jobPositionId: null,
      roleId: null
    };
  }

  saveEmployee(): void {

    if (!this.employee.fullName ||
        !this.employee.email ||
        !this.employee.username ||
        (!this.isEditing && !this.employee.password) ||
        !this.employee.hireDate ||
        !this.employee.departmentId ||
        !this.employee.jobPositionId ||
        !this.employee.roleId) {

      alert('Please fill all required fields');
      return;
    }

    const employeeData = {
      fullName: this.employee.fullName,
      email: this.employee.email,
      phone: this.employee.phone,
      username: this.employee.username,
      password: this.employee.password,
      accountStatus: this.employee.accountStatus,
      hireDate: this.employee.hireDate,
      departmentId: this.employee.departmentId,
      jobPositionId: this.employee.jobPositionId,
      roleId: this.employee.roleId
    };

    if (this.isEditing) {

      this.employeeService.updateEmployee(
        this.employee.employeeId,
        employeeData
      ).subscribe({
        next: () => {
          this.loadEmployees();
          this.cancelForm();
        },
        error: (error) => {
          console.error(error);
          alert('Failed to update employee');
        }
      });

    } else {

      this.employeeService.createEmployee(employeeData).subscribe({
        next: () => {
          this.loadEmployees();
          this.cancelForm();
        },
        error: (error) => {
          console.error(error);
          alert('Failed to create employee');
        }
      });

    }
  }

  editEmployee(emp: any): void {
    this.employee = { ...emp };
    this.employee.password = '';
    this.isEditing = true;
    this.showForm = true;
  }

  deleteEmployee(id: number): void {

    if (confirm('Are you sure you want to delete this employee?')) {

      this.employeeService.deleteEmployee(id).subscribe({
        next: () => {
          this.loadEmployees();
        },
        error: (error) => {
          console.error(error);
          alert('Failed to delete employee');
        }
      });

    }
  }

  cancelForm(): void {
    this.showForm = false;
    this.isEditing = false;
    this.employee = this.emptyEmployee();
  }

}
