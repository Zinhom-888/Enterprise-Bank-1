
import { Component, OnInit } from '@angular/core';
import { DepartmentService } from '../services/department.service';

@Component({
  selector: 'app-departments',
  templateUrl: './departments.component.html',
  styleUrls: ['./departments.component.css']
})
export class DepartmentsComponent implements OnInit {

  showForm: boolean = false;
  isEditing: boolean = false;

  departments: any[] = [];

  department: any = this.emptyDepartment();

  constructor(private departmentService: DepartmentService) { }

  ngOnInit(): void {
    this.loadDepartments();
  }

  loadDepartments(): void {
    this.departmentService.getAllDepartments().subscribe({
      next: (data) => {
        this.departments = data;
      },
      error: (error) => {
        console.error(error);
        alert('Failed to load departments');
      }
    });
  }

  emptyDepartment(): any {
    return {
      departmentId: null,
      name: '',
      description: '',
      location: '',
      status: 'Active',
      managerId: null
    };
  }

  saveDepartment(): void {

    if (!this.department.name || !this.department.status) {
      alert('Please enter department name and status');
      return;
    }

    const departmentData = {
      name: this.department.name,
      description: this.department.description,
      location: this.department.location,
      status: this.department.status,
      managerId: this.department.managerId
    };

    if (this.isEditing) {

      this.departmentService.updateDepartment(
        this.department.departmentId,
        departmentData
      ).subscribe({
        next: () => {
          this.loadDepartments();
          this.cancelForm();
        },
        error: (error) => {
          console.error(error);
          alert('Failed to update department');
        }
      });

    } else {

      this.departmentService.createDepartment(departmentData).subscribe({
        next: () => {
          this.loadDepartments();
          this.cancelForm();
        },
        error: (error) => {
          console.error(error);
          alert('Failed to create department');
        }
      });

    }
  }

  editDepartment(item: any): void {
    this.department = { ...item };
    this.isEditing = true;
    this.showForm = true;
  }

  deleteDepartment(id: number): void {

    if (confirm('Are you sure you want to delete this department?')) {

      this.departmentService.deleteDepartment(id).subscribe({
        next: () => {
          this.loadDepartments();
        },
        error: (error) => {
          console.error(error);
          alert('Failed to delete department');
        }
      });

    }
  }

  cancelForm(): void {
    this.showForm = false;
    this.isEditing = false;
    this.department = this.emptyDepartment();
  }

}
