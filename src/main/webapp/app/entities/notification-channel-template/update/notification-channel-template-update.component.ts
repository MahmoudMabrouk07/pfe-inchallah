import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { INotificationChannel } from 'app/entities/notification-channel/notification-channel.model';
import { NotificationChannelService } from 'app/entities/notification-channel/service/notification-channel.service';
import { ITemplateNotification } from 'app/entities/template-notification/template-notification.model';
import { TemplateNotificationService } from 'app/entities/template-notification/service/template-notification.service';
import { IClaimNotification } from 'app/entities/claim-notification/claim-notification.model';
import { ClaimNotificationService } from 'app/entities/claim-notification/service/claim-notification.service';
import { NotificationChannelTemplateService } from '../service/notification-channel-template.service';
import { INotificationChannelTemplate } from '../notification-channel-template.model';
import { NotificationChannelTemplateFormGroup, NotificationChannelTemplateFormService } from './notification-channel-template-form.service';

@Component({
  selector: 'jhi-notification-channel-template-update',
  templateUrl: './notification-channel-template-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class NotificationChannelTemplateUpdateComponent implements OnInit {
  isSaving = false;
  notificationChannelTemplate: INotificationChannelTemplate | null = null;

  notificationChannelsSharedCollection: INotificationChannel[] = [];
  templateNotificationsSharedCollection: ITemplateNotification[] = [];
  claimNotificationsSharedCollection: IClaimNotification[] = [];

  protected notificationChannelTemplateService = inject(NotificationChannelTemplateService);
  protected notificationChannelTemplateFormService = inject(NotificationChannelTemplateFormService);
  protected notificationChannelService = inject(NotificationChannelService);
  protected templateNotificationService = inject(TemplateNotificationService);
  protected claimNotificationService = inject(ClaimNotificationService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: NotificationChannelTemplateFormGroup = this.notificationChannelTemplateFormService.createNotificationChannelTemplateFormGroup();

  compareNotificationChannel = (o1: INotificationChannel | null, o2: INotificationChannel | null): boolean =>
    this.notificationChannelService.compareNotificationChannel(o1, o2);

  compareTemplateNotification = (o1: ITemplateNotification | null, o2: ITemplateNotification | null): boolean =>
    this.templateNotificationService.compareTemplateNotification(o1, o2);

  compareClaimNotification = (o1: IClaimNotification | null, o2: IClaimNotification | null): boolean =>
    this.claimNotificationService.compareClaimNotification(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ notificationChannelTemplate }) => {
      this.notificationChannelTemplate = notificationChannelTemplate;
      if (notificationChannelTemplate) {
        this.updateForm(notificationChannelTemplate);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const notificationChannelTemplate = this.notificationChannelTemplateFormService.getNotificationChannelTemplate(this.editForm);
    if (notificationChannelTemplate.id !== null) {
      this.subscribeToSaveResponse(this.notificationChannelTemplateService.update(notificationChannelTemplate));
    } else {
      this.subscribeToSaveResponse(this.notificationChannelTemplateService.create(notificationChannelTemplate));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<INotificationChannelTemplate>>): void {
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

  protected updateForm(notificationChannelTemplate: INotificationChannelTemplate): void {
    this.notificationChannelTemplate = notificationChannelTemplate;
    this.notificationChannelTemplateFormService.resetForm(this.editForm, notificationChannelTemplate);

    this.notificationChannelsSharedCollection =
      this.notificationChannelService.addNotificationChannelToCollectionIfMissing<INotificationChannel>(
        this.notificationChannelsSharedCollection,
        notificationChannelTemplate.notificationChannel,
      );
    this.templateNotificationsSharedCollection =
      this.templateNotificationService.addTemplateNotificationToCollectionIfMissing<ITemplateNotification>(
        this.templateNotificationsSharedCollection,
        notificationChannelTemplate.templateNotification,
      );
    this.claimNotificationsSharedCollection = this.claimNotificationService.addClaimNotificationToCollectionIfMissing<IClaimNotification>(
      this.claimNotificationsSharedCollection,
      notificationChannelTemplate.claimNotification,
    );
  }

  protected loadRelationshipsOptions(): void {
    this.notificationChannelService
      .query()
      .pipe(map((res: HttpResponse<INotificationChannel[]>) => res.body ?? []))
      .pipe(
        map((notificationChannels: INotificationChannel[]) =>
          this.notificationChannelService.addNotificationChannelToCollectionIfMissing<INotificationChannel>(
            notificationChannels,
            this.notificationChannelTemplate?.notificationChannel,
          ),
        ),
      )
      .subscribe((notificationChannels: INotificationChannel[]) => (this.notificationChannelsSharedCollection = notificationChannels));

    this.templateNotificationService
      .query()
      .pipe(map((res: HttpResponse<ITemplateNotification[]>) => res.body ?? []))
      .pipe(
        map((templateNotifications: ITemplateNotification[]) =>
          this.templateNotificationService.addTemplateNotificationToCollectionIfMissing<ITemplateNotification>(
            templateNotifications,
            this.notificationChannelTemplate?.templateNotification,
          ),
        ),
      )
      .subscribe((templateNotifications: ITemplateNotification[]) => (this.templateNotificationsSharedCollection = templateNotifications));

    this.claimNotificationService
      .query()
      .pipe(map((res: HttpResponse<IClaimNotification[]>) => res.body ?? []))
      .pipe(
        map((claimNotifications: IClaimNotification[]) =>
          this.claimNotificationService.addClaimNotificationToCollectionIfMissing<IClaimNotification>(
            claimNotifications,
            this.notificationChannelTemplate?.claimNotification,
          ),
        ),
      )
      .subscribe((claimNotifications: IClaimNotification[]) => (this.claimNotificationsSharedCollection = claimNotifications));
  }
}
