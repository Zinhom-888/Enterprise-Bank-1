import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';

import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { LoginComponent } from './login/login.component';
import { FormsModule } from '@angular/forms';
import { DashboardComponent } from './dashboard/dashboard.component';
import { EmployeesComponent } from './employees/employees.component';
import { DepartmentsComponent } from './departments/departments.component';
import { JobPositionsComponent } from './job-positions/job-positions.component';
import { RolesComponent } from './roles/roles.component';
import { InternalRequestsComponent } from './internal-requests/internal-requests.component';
import { TasksComponent } from './tasks/tasks.component';
import { HttpClientModule } from '@angular/common/http';


@NgModule({
  declarations: [
    AppComponent,
    LoginComponent,
    DashboardComponent,
    EmployeesComponent,
    DepartmentsComponent,
    JobPositionsComponent,
    RolesComponent,
    InternalRequestsComponent,
    TasksComponent
  ],
  imports: [
  BrowserModule,
  AppRoutingModule,
  FormsModule,
  HttpClientModule
],
  
  providers: [],
  bootstrap: [AppComponent]
})
export class AppModule { }
