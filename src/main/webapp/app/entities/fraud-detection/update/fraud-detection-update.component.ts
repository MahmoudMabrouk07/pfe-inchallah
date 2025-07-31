import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { IModelAI } from 'app/entities/model-ai/model-ai.model';
import { ModelAIService } from 'app/entities/model-ai/service/model-ai.service';
import { IFraudDetection } from '../fraud-detection.model';
import { FraudDetectionService } from '../service/fraud-detection.service';
import { FraudDetectionFormGroup, FraudDetectionFormService } from './fraud-detection-form.service';

@Component({
  selector: 'jhi-fraud-detection-update',
  templateUrl: './fraud-detection-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class FraudDetectionUpdateComponent implements OnInit {
  isSaving = false;
  fraudDetection: IFraudDetection | null = null;

  modelAISSharedCollection: IModelAI[] = [];

  protected fraudDetectionService = inject(FraudDetectionService);
  protected fraudDetectionFormService = inject(FraudDetectionFormService);
  protected modelAIService = inject(ModelAIService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: FraudDetectionFormGroup = this.fraudDetectionFormService.createFraudDetectionFormGroup();

  compareModelAI = (o1: IModelAI | null, o2: IModelAI | null): boolean => this.modelAIService.compareModelAI(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ fraudDetection }) => {
      this.fraudDetection = fraudDetection;
      if (fraudDetection) {
        this.updateForm(fraudDetection);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const fraudDetection = this.fraudDetectionFormService.getFraudDetection(this.editForm);
    if (fraudDetection.id !== null) {
      this.subscribeToSaveResponse(this.fraudDetectionService.update(fraudDetection));
    } else {
      this.subscribeToSaveResponse(this.fraudDetectionService.create(fraudDetection));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IFraudDetection>>): void {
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

  protected updateForm(fraudDetection: IFraudDetection): void {
    this.fraudDetection = fraudDetection;
    this.fraudDetectionFormService.resetForm(this.editForm, fraudDetection);

    this.modelAISSharedCollection = this.modelAIService.addModelAIToCollectionIfMissing<IModelAI>(
      this.modelAISSharedCollection,
      fraudDetection.modelAI,
    );
  }

  protected loadRelationshipsOptions(): void {
    this.modelAIService
      .query()
      .pipe(map((res: HttpResponse<IModelAI[]>) => res.body ?? []))
      .pipe(
        map((modelAIS: IModelAI[]) =>
          this.modelAIService.addModelAIToCollectionIfMissing<IModelAI>(modelAIS, this.fraudDetection?.modelAI),
        ),
      )
      .subscribe((modelAIS: IModelAI[]) => (this.modelAISSharedCollection = modelAIS));
  }
}
