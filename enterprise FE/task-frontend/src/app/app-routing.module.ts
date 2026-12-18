import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';

import { LoginComponent } from './login/login.component';
import { DashboardComponent } from './dashboard/dashboard.component';
import { EmployeesComponent } from './employees/employees.component';
import { DepartmentsComponent } from './departments/departments.component';
import { JobPositionsComponent } from './job-positions/job-positions.component';
import { RolesComponent } from './roles/roles.component';
import { InternalRequestsComponent } from './internal-requests/internal-requests.component';
import { TasksComponent } from './tasks/tasks.component';


const routes: Routes = [
  { path: '', component: LoginComponent },
  { path: 'dashboard', component: DashboardComponent },
  { path: 'employees', component: EmployeesComponent },
  { path: 'departments', component: DepartmentsComponent },
  { path: 'job-positions', component: JobPositionsComponent },
  { path: 'roles', component: RolesComponent },
  { path: 'internal-requests', component: InternalRequestsComponent },
  { path: 'tasks', component: TasksComponent },

];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }