import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { IClaimTemplate } from '../claim-template.model';
import { ClaimTemplateService } from '../service/claim-template.service';
import { ClaimTemplateFormGroup, ClaimTemplateFormService } from './claim-template-form.service';

@Component({
  selector: 'jhi-claim-template-update',
  templateUrl: './claim-template-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class ClaimTemplateUpdateComponent implements OnInit {
  isSaving = false;
  claimTemplate: IClaimTemplate | null = null;

  protected claimTemplateService = inject(ClaimTemplateService);
  protected claimTemplateFormService = inject(ClaimTemplateFormService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: ClaimTemplateFormGroup = this.claimTemplateFormService.createClaimTemplateFormGroup();

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ claimTemplate }) => {
      this.claimTemplate = claimTemplate;
      if (claimTemplate) {
        this.updateForm(claimTemplate);
      }
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const claimTemplate = this.claimTemplateFormService.getClaimTemplate(this.editForm);
    if (claimTemplate.id !== null) {
      this.subscribeToSaveResponse(this.claimTemplateService.update(claimTemplate));
    } else {
      this.subscribeToSaveResponse(this.claimTemplateService.create(claimTemplate));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IClaimTemplate>>): void {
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

  protected updateForm(claimTemplate: IClaimTemplate): void {
    this.claimTemplate = claimTemplate;
    this.claimTemplateFormService.resetForm(this.editForm, claimTemplate);
  }
}
