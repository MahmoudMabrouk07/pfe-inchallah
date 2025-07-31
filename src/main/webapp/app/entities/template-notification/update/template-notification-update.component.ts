import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { ITemplateNotification } from '../template-notification.model';
import { TemplateNotificationService } from '../service/template-notification.service';
import { TemplateNotificationFormGroup, TemplateNotificationFormService } from './template-notification-form.service';

@Component({
  selector: 'jhi-template-notification-update',
  templateUrl: './template-notification-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class TemplateNotificationUpdateComponent implements OnInit {
  isSaving = false;
  templateNotification: ITemplateNotification | null = null;

  protected templateNotificationService = inject(TemplateNotificationService);
  protected templateNotificationFormService = inject(TemplateNotificationFormService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: TemplateNotificationFormGroup = this.templateNotificationFormService.createTemplateNotificationFormGroup();

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ templateNotification }) => {
      this.templateNotification = templateNotification;
      if (templateNotification) {
        this.updateForm(templateNotification);
      }
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const templateNotification = this.templateNotificationFormService.getTemplateNotification(this.editForm);
    if (templateNotification.id !== null) {
      this.subscribeToSaveResponse(this.templateNotificationService.update(templateNotification));
    } else {
      this.subscribeToSaveResponse(this.templateNotificationService.create(templateNotification));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<ITemplateNotification>>): void {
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

  protected updateForm(templateNotification: ITemplateNotification): void {
    this.templateNotification = templateNotification;
    this.templateNotificationFormService.resetForm(this.editForm, templateNotification);
  }
}
