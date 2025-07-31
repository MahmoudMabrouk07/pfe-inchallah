import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { IClaim } from 'app/entities/claim/claim.model';
import { ClaimService } from 'app/entities/claim/service/claim.service';
import { IWorkflowInstance } from '../workflow-instance.model';
import { WorkflowInstanceService } from '../service/workflow-instance.service';
import { WorkflowInstanceFormGroup, WorkflowInstanceFormService } from './workflow-instance-form.service';

@Component({
  selector: 'jhi-workflow-instance-update',
  templateUrl: './workflow-instance-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class WorkflowInstanceUpdateComponent implements OnInit {
  isSaving = false;
  workflowInstance: IWorkflowInstance | null = null;

  claimsSharedCollection: IClaim[] = [];

  protected workflowInstanceService = inject(WorkflowInstanceService);
  protected workflowInstanceFormService = inject(WorkflowInstanceFormService);
  protected claimService = inject(ClaimService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: WorkflowInstanceFormGroup = this.workflowInstanceFormService.createWorkflowInstanceFormGroup();

  compareClaim = (o1: IClaim | null, o2: IClaim | null): boolean => this.claimService.compareClaim(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ workflowInstance }) => {
      this.workflowInstance = workflowInstance;
      if (workflowInstance) {
        this.updateForm(workflowInstance);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const workflowInstance = this.workflowInstanceFormService.getWorkflowInstance(this.editForm);
    if (workflowInstance.id !== null) {
      this.subscribeToSaveResponse(this.workflowInstanceService.update(workflowInstance));
    } else {
      this.subscribeToSaveResponse(this.workflowInstanceService.create(workflowInstance));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IWorkflowInstance>>): void {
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

  protected updateForm(workflowInstance: IWorkflowInstance): void {
    this.workflowInstance = workflowInstance;
    this.workflowInstanceFormService.resetForm(this.editForm, workflowInstance);

    this.claimsSharedCollection = this.claimService.addClaimToCollectionIfMissing<IClaim>(
      this.claimsSharedCollection,
      workflowInstance.claim,
    );
  }

  protected loadRelationshipsOptions(): void {
    this.claimService
      .query()
      .pipe(map((res: HttpResponse<IClaim[]>) => res.body ?? []))
      .pipe(map((claims: IClaim[]) => this.claimService.addClaimToCollectionIfMissing<IClaim>(claims, this.workflowInstance?.claim)))
      .subscribe((claims: IClaim[]) => (this.claimsSharedCollection = claims));
  }
}
