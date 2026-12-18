import { Component, OnInit } from '@angular/core';
import { RoleService } from '../services/role.service';

@Component({
  selector: 'app-roles',
  templateUrl: './roles.component.html',
  styleUrls: ['./roles.component.css']
})
export class RolesComponent implements OnInit {

  showForm: boolean = false;
  isEditing: boolean = false;

  roles: any[] = [];

  role: any = this.emptyRole();

  constructor(private roleService: RoleService) { }

  ngOnInit(): void {
    this.loadRoles();
  }

  loadRoles(): void {
    this.roleService.getAllRoles().subscribe({
      next: (data) => {
        this.roles = data;
      },
      error: (error) => {
        console.error(error);
        alert('Failed to load roles');
      }
    });
  }

  emptyRole(): any {
    return {
      roleId: null,
      name: '',
      description: ''
    };
  }

  saveRole(): void {

    if (!this.role.name) {
      alert('Please enter role name');
      return;
    }

    const roleData = {
      name: this.role.name,
      description: this.role.description
    };

    if (this.isEditing) {

      this.roleService.updateRole(
        this.role.roleId,
        roleData
      ).subscribe({
        next: () => {
          this.loadRoles();
          this.cancelForm();
        },
        error: (error) => {
          console.error(error);
          alert('Failed to update role');
        }
      });

    } else {

      this.roleService.createRole(roleData).subscribe({
        next: () => {
          this.loadRoles();
          this.cancelForm();
        },
        error: (error) => {
          console.error(error);
          alert('Failed to create role');
        }
      });

    }
  }

  editRole(item: any): void {
    this.role = { ...item };
    this.isEditing = true;
    this.showForm = true;
  }

  deleteRole(id: number): void {

    if (confirm('Are you sure you want to delete this role?')) {

      this.roleService.deleteRole(id).subscribe({
        next: () => {
          this.loadRoles();
        },
        error: (error) => {
          console.error(error);
          alert('Failed to delete role');
        }
      });

    }
  }

  cancelForm(): void {
    this.showForm = false;
    this.isEditing = false;
    this.role = this.emptyRole();
  }

}