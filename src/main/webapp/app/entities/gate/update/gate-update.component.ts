import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { IWorkflowInstance } from 'app/entities/workflow-instance/workflow-instance.model';
import { WorkflowInstanceService } from 'app/entities/workflow-instance/service/workflow-instance.service';
import { IGate } from '../gate.model';
import { GateService } from '../service/gate.service';
import { GateFormGroup, GateFormService } from './gate-form.service';

@Component({
  selector: 'jhi-gate-update',
  templateUrl: './gate-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class GateUpdateComponent implements OnInit {
  isSaving = false;
  gate: IGate | null = null;

  workflowInstancesSharedCollection: IWorkflowInstance[] = [];

  protected gateService = inject(GateService);
  protected gateFormService = inject(GateFormService);
  protected workflowInstanceService = inject(WorkflowInstanceService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: GateFormGroup = this.gateFormService.createGateFormGroup();

  compareWorkflowInstance = (o1: IWorkflowInstance | null, o2: IWorkflowInstance | null): boolean =>
    this.workflowInstanceService.compareWorkflowInstance(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ gate }) => {
      this.gate = gate;
      if (gate) {
        this.updateForm(gate);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const gate = this.gateFormService.getGate(this.editForm);
    if (gate.id !== null) {
      this.subscribeToSaveResponse(this.gateService.update(gate));
    } else {
      this.subscribeToSaveResponse(this.gateService.create(gate));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IGate>>): void {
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

  protected updateForm(gate: IGate): void {
    this.gate = gate;
    this.gateFormService.resetForm(this.editForm, gate);

    this.workflowInstancesSharedCollection = this.workflowInstanceService.addWorkflowInstanceToCollectionIfMissing<IWorkflowInstance>(
      this.workflowInstancesSharedCollection,
      gate.workflowInstance,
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
            this.gate?.workflowInstance,
          ),
        ),
      )
      .subscribe((workflowInstances: IWorkflowInstance[]) => (this.workflowInstancesSharedCollection = workflowInstances));
  }
}
