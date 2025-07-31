import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { IWorkflowInstance } from 'app/entities/workflow-instance/workflow-instance.model';
import { WorkflowInstanceService } from 'app/entities/workflow-instance/service/workflow-instance.service';
import { ITask } from '../task.model';
import { TaskService } from '../service/task.service';
import { TaskFormGroup, TaskFormService } from './task-form.service';

@Component({
  selector: 'jhi-task-update',
  templateUrl: './task-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class TaskUpdateComponent implements OnInit {
  isSaving = false;
  task: ITask | null = null;

  workflowInstancesSharedCollection: IWorkflowInstance[] = [];

  protected taskService = inject(TaskService);
  protected taskFormService = inject(TaskFormService);
  protected workflowInstanceService = inject(WorkflowInstanceService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: TaskFormGroup = this.taskFormService.createTaskFormGroup();

  compareWorkflowInstance = (o1: IWorkflowInstance | null, o2: IWorkflowInstance | null): boolean =>
    this.workflowInstanceService.compareWorkflowInstance(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ task }) => {
      this.task = task;
      if (task) {
        this.updateForm(task);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const task = this.taskFormService.getTask(this.editForm);
    if (task.id !== null) {
      this.subscribeToSaveResponse(this.taskService.update(task));
    } else {
      this.subscribeToSaveResponse(this.taskService.create(task));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<ITask>>): void {
    result.pipe(finalize(() => this.onSaveFinalize())).subscribe({
      next: () => this.onSaveSuccess(),
      error: () => this.onSaveError(),
    });
  }

  protected onSaveSuccess(): void {
    this.previousState();
  }

  protected onSaveError(): void {
    // Api for inheritance.
  }

  protected onSaveFinalize(): void {
    this.isSaving = false;
  }

  protected updateForm(task: ITask): void {
    this.task = task;
    this.taskFormService.resetForm(this.editForm, task);

    this.workflowInstancesSharedCollection = this.workflowInstanceService.addWorkflowInstanceToCollectionIfMissing<IWorkflowInstance>(
      this.workflowInstancesSharedCollection,
      task.workflowInstance,
    );
  }

  protected loadRelationshipsOptions(): void {
    this.workflowInstanceService
      .query()
      .pipe(map((res: HttpResponse<IWorkflowInstance[]>) => res.body ?? []))
      .pipe(
        map((workflowInstances: IWorkflowInstance[]) =>
          this.workflowInstanceService.addWorkflowInstanceToCollectionIfMissing<IWorkflowInstance>(
            workflowInstances,
            this.task?.workflowInstance,
          ),
        ),
      )
      .subscribe((workflowInstances: IWorkflowInstance[]) => (this.workflowInstancesSharedCollection = workflowInstances));
  }
}
