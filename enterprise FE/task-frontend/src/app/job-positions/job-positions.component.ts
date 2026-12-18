import { Component, OnInit } from '@angular/core';
import { JobPositionService } from '../services/job-position.service';

@Component({
  selector: 'app-job-positions',
  templateUrl: './job-positions.component.html',
  styleUrls: ['./job-positions.component.css']
})
export class JobPositionsComponent implements OnInit {

  showForm: boolean = false;
  isEditing: boolean = false;

  jobPositions: any[] = [];

  jobPosition: any = this.emptyJobPosition();

  constructor(private jobPositionService: JobPositionService) { }

  ngOnInit(): void {
    this.loadJobPositions();
  }

  loadJobPositions(): void {
    this.jobPositionService.getAllJobPositions().subscribe({
      next: (data) => {
        this.jobPositions = data;
      },
      error: (error) => {
        console.error(error);
        alert('Failed to load job positions');
      }
    });
  }

  emptyJobPosition(): any {
    return {
      jobPositionId: null,
      title: '',
      description: ''
    };
  }

  saveJobPosition(): void {

    if (!this.jobPosition.title) {
      alert('Please enter job position title');
      return;
    }

    const jobPositionData = {
      title: this.jobPosition.title,
      description: this.jobPosition.description
    };

    if (this.isEditing) {

      this.jobPositionService.updateJobPosition(
        this.jobPosition.jobPositionId,
        jobPositionData
      ).subscribe({
        next: () => {
          this.loadJobPositions();
          this.cancelForm();
        },
        error: (error) => {
          console.error(error);
          alert('Failed to update job position');
        }
      });

    } else {

      this.jobPositionService.createJobPosition(jobPositionData).subscribe({
        next: () => {
          this.loadJobPositions();
          this.cancelForm();
        },
        error: (error) => {
          console.error(error);
          alert('Failed to create job position');
        }
      });

    }
  }

  editJobPosition(position: any): void {
    this.jobPosition = { ...position };
    this.isEditing = true;
    this.showForm = true;
  }

  deleteJobPosition(id: number): void {

    if (confirm('Are you sure you want to delete this job position?')) {

      this.jobPositionService.deleteJobPosition(id).subscribe({
        next: () => {
          this.loadJobPositions();
        },
        error: (error) => {
          console.error(error);
          alert('Failed to delete job position');
        }
      });

    }
  }

  cancelForm(): void {
    this.showForm = false;
    this.isEditing = false;
    this.jobPosition = this.emptyJobPosition();
  }

}