import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { IModelAI } from '../model-ai.model';
import { ModelAIService } from '../service/model-ai.service';
import { ModelAIFormGroup, ModelAIFormService } from './model-ai-form.service';

@Component({
  selector: 'jhi-model-ai-update',
  templateUrl: './model-ai-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class ModelAIUpdateComponent implements OnInit {
  isSaving = false;
  modelAI: IModelAI | null = null;

  protected modelAIService = inject(ModelAIService);
  protected modelAIFormService = inject(ModelAIFormService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: ModelAIFormGroup = this.modelAIFormService.createModelAIFormGroup();

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ modelAI }) => {
      this.modelAI = modelAI;
      if (modelAI) {
        this.updateForm(modelAI);
      }
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const modelAI = this.modelAIFormService.getModelAI(this.editForm);
    if (modelAI.id !== null) {
      this.subscribeToSaveResponse(this.modelAIService.update(modelAI));
    } else {
      this.subscribeToSaveResponse(this.modelAIService.create(modelAI));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IModelAI>>): void {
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

  protected updateForm(modelAI: IModelAI): void {
    this.modelAI = modelAI;
    this.modelAIFormService.resetForm(this.editForm, modelAI);
  }
}
