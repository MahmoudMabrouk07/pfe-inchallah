import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { IClaimTemplate } from 'app/entities/claim-template/claim-template.model';
import { ClaimTemplateService } from 'app/entities/claim-template/service/claim-template.service';
import { IFieldTemplate } from '../field-template.model';
import { FieldTemplateService } from '../service/field-template.service';
import { FieldTemplateFormGroup, FieldTemplateFormService } from './field-template-form.service';

@Component({
  selector: 'jhi-field-template-update',
  templateUrl: './field-template-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class FieldTemplateUpdateComponent implements OnInit {
  isSaving = false;
  fieldTemplate: IFieldTemplate | null = null;

  claimTemplatesSharedCollection: IClaimTemplate[] = [];

  protected fieldTemplateService = inject(FieldTemplateService);
  protected fieldTemplateFormService = inject(FieldTemplateFormService);
  protected claimTemplateService = inject(ClaimTemplateService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: FieldTemplateFormGroup = this.fieldTemplateFormService.createFieldTemplateFormGroup();

  compareClaimTemplate = (o1: IClaimTemplate | null, o2: IClaimTemplate | null): boolean =>
    this.claimTemplateService.compareClaimTemplate(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ fieldTemplate }) => {
      this.fieldTemplate = fieldTemplate;
      if (fieldTemplate) {
        this.updateForm(fieldTemplate);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const fieldTemplate = this.fieldTemplateFormService.getFieldTemplate(this.editForm);
    if (fieldTemplate.id !== null) {
      this.subscribeToSaveResponse(this.fieldTemplateService.update(fieldTemplate));
    } else {
      this.subscribeToSaveResponse(this.fieldTemplateService.create(fieldTemplate));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IFieldTemplate>>): void {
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

  protected updateForm(fieldTemplate: IFieldTemplate): void {
    this.fieldTemplate = fieldTemplate;
    this.fieldTemplateFormService.resetForm(this.editForm, fieldTemplate);

    this.claimTemplatesSharedCollection = this.claimTemplateService.addClaimTemplateToCollectionIfMissing<IClaimTemplate>(
      this.claimTemplatesSharedCollection,
      fieldTemplate.claimTemplate,
    );
  }

  protected loadRelationshipsOptions(): void {
    this.claimTemplateService
      .query()
      .pipe(map((res: HttpResponse<IClaimTemplate[]>) => res.body ?? []))
      .pipe(
        map((claimTemplates: IClaimTemplate[]) =>
          this.claimTemplateService.addClaimTemplateToCollectionIfMissing<IClaimTemplate>(
            claimTemplates,
            this.fieldTemplate?.claimTemplate,
          ),
        ),
      )
      .subscribe((claimTemplates: IClaimTemplate[]) => (this.claimTemplatesSharedCollection = claimTemplates));
  }
}
