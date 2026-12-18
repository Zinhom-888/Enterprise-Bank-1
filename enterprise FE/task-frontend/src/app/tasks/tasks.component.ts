
import { Component, OnInit } from '@angular/core';
import { TaskService } from '../services/task.service';

@Component({
  selector: 'app-tasks',
  templateUrl: './tasks.component.html',
  styleUrls: ['./tasks.component.css']
})
export class TasksComponent implements OnInit {

  showForm: boolean = false;
  isEditing: boolean = false;

  tasks: any[] = [];
  task: any = this.emptyTask();

  constructor(private taskService: TaskService) {}

  ngOnInit(): void {
    this.loadTasks();
  }

  loadTasks(): void {
    this.taskService.getAllTasks().subscribe({
      next: (data) => {
        this.tasks = data;
      },
      error: (error) => {
        console.error(error);
        alert('Failed to load tasks');
      }
    });
  }

  emptyTask(): any {
    return {
      taskId: null,
      title: '',
      description: '',
      status: 'PENDING',
      dueDate: '',
      requestId: null,
      assignedToId: null
    };
  }

  saveTask(): void {

    if (
      !this.task.title ||
      !this.task.description ||
      !this.task.dueDate ||
      !this.task.requestId ||
      !this.task.assignedToId
    ) {
      alert('Please fill all required fields');
      return;
    }

    // Send only fields accepted by TaskRequestDTO
    const taskData = {
      title: this.task.title,
      description: this.task.description,
      dueDate: this.task.dueDate,
      requestId: this.task.requestId,
      assignedToId: this.task.assignedToId
    };

    if (this.isEditing) {

      this.taskService.updateTask(
        this.task.taskId,
        taskData
      ).subscribe({
        next: () => {
          this.loadTasks();
          this.cancelForm();
        },
        error: (error) => {
          console.error(error);
          alert('Failed to update task');
        }
      });

    } else {

      this.taskService.createTask(taskData).subscribe({
        next: () => {
          this.loadTasks();
          this.cancelForm();
        },
        error: (error) => {
          console.error(error);
          alert('Failed to create task');
        }
      });

    }
  }

  editTask(item: any): void {
    this.task = { ...item };
    this.isEditing = true;
    this.showForm = true;
  }

  deleteTask(id: number): void {

    if (confirm('Are you sure you want to delete this task?')) {

      this.taskService.deleteTask(id).subscribe({
        next: () => {
          this.loadTasks();
        },
        error: (error) => {
          console.error(error);
          alert('Failed to delete task');
        }
      });

    }
  }

  cancelForm(): void {
    this.showForm = false;
    this.isEditing = false;
    this.task = this.emptyTask();
  }

}
