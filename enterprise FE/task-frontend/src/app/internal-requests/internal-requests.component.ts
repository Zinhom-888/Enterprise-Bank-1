
import { Component, OnInit } from '@angular/core';
import { InternalRequestService } from '../services/internal-request.service';

@Component({
  selector: 'app-internal-requests',
  templateUrl: './internal-requests.component.html',
  styleUrls: ['./internal-requests.component.css']
})
export class InternalRequestsComponent implements OnInit {

  showForm = false;
  isEditing = false;

  requests: any[] = [];
  request: any = this.emptyRequest();

  constructor(private internalRequestService: InternalRequestService) {}

  ngOnInit(): void {
    this.loadRequests();
  }

  loadRequests(): void {
    this.internalRequestService.getAllRequests().subscribe({
      next: (data) => {
        this.requests = data.map((item: any) => ({
          ...item,
          requestId: item.requestId ?? item.id
        }));
        console.log('Loaded requests:', this.requests);
      },
      error: (error) => {
        console.error(error);
        alert('Failed to load requests');
      }
    });
  }

  emptyRequest(): any {
    return {
      requestId: null,
      title: '',
      description: '',
      priority: '',
      requesterId: null,
      departmentId: null
    };
  }

  saveRequest(): void {
    if (
      !this.request.title ||
      !this.request.description ||
      !this.request.priority ||
      !this.request.requesterId ||
      !this.request.departmentId
    ) {
      alert('Please fill all required fields');
      return;
    }

    const requestData = {
      title: this.request.title,
      description: this.request.description,
      priority: this.request.priority,
      requesterId: Number(this.request.requesterId),
      departmentId: Number(this.request.departmentId)
    };

    if (this.isEditing) {
      this.internalRequestService.updateRequest(
        this.request.requestId,
        requestData
      ).subscribe({
        next: () => {
          this.loadRequests();
          this.cancelForm();
        },
        error: (error) => {
          console.error(error);
          alert(error.error?.message || 'Failed to update request');
        }
      });
    } else {
      this.internalRequestService.createRequest(requestData).subscribe({
        next: () => {
          this.loadRequests();
          this.cancelForm();
        },
        error: (error) => {
          console.error(error);
          alert(error.error?.message || 'Failed to create request');
        }
      });
    }
  }

  editRequest(item: any): void {
    this.request = { ...item };
    this.isEditing = true;
    this.showForm = true;
  }

  deleteRequest(id: number): void {
    if (!id) {
      alert('Request ID is missing');
      return;
    }

    if (confirm('Are you sure you want to delete this request?')) {
      this.internalRequestService.deleteRequest(id).subscribe({
        next: () => this.loadRequests(),
        error: (error) => {
          console.error(error);
          alert('Failed to delete request');
        }
      });
    }
  }

  approveRequest(item: any): void {
     console.log('Clicked item:', item);
    const id = item.requestId ?? item.id;

    if (!id) {
      alert('Request ID is missing. Please reload the page.');
      return;
    }

    const managerId = Number(prompt('Enter Manager Employee ID'));

    if (!managerId) {
      alert('Manager ID is required');
      return;
    }

    const decisionComment = prompt('Enter approval comment');

    if (decisionComment === null) return;

    this.internalRequestService.approveRequest(id, {
      managerId,
      decisionComment
    }).subscribe({
      next: () => {
        alert('Request approved successfully');
        this.loadRequests();
      },
      error: (error) => {
        console.error(error);
        alert(error.error?.message || 'Failed to approve request');
      }
    });
  }

  rejectRequest(item: any): void {
     console.log('Clicked item:', item);
    const id = item.requestId ?? item.id;

    if (!id) {
      alert('Request ID is missing. Please reload the page.');
      return;
    }

    const managerId = Number(prompt('Enter Manager Employee ID'));

    if (!managerId) {
      alert('Manager ID is required');
      return;
    }

    const decisionComment = prompt('Enter rejection reason');

    if (decisionComment === null) return;

    this.internalRequestService.rejectRequest(id, {
      managerId,
      decisionComment
    }).subscribe({
      next: () => {
        alert('Request rejected successfully');
        this.loadRequests();
      },
      error: (error) => {
        console.error(error);
        alert(error.error?.message || 'Failed to reject request');
      }
    });
  }

  cancelForm(): void {
    this.showForm = false;
    this.isEditing = false;
    this.request = this.emptyRequest();
  }
}
