import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { ITemplateNotification } from 'app/entities/template-notification/template-notification.model';
import { TemplateNotificationService } from 'app/entities/template-notification/service/template-notification.service';
import { INotificationChannel } from '../notification-channel.model';
import { NotificationChannelService } from '../service/notification-channel.service';
import { NotificationChannelFormGroup, NotificationChannelFormService } from './notification-channel-form.service';

@Component({
  selector: 'jhi-notification-channel-update',
  templateUrl: './notification-channel-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class NotificationChannelUpdateComponent implements OnInit {
  isSaving = false;
  notificationChannel: INotificationChannel | null = null;

  templateNotificationsSharedCollection: ITemplateNotification[] = [];

  protected notificationChannelService = inject(NotificationChannelService);
  protected notificationChannelFormService = inject(NotificationChannelFormService);
  protected templateNotificationService = inject(TemplateNotificationService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: NotificationChannelFormGroup = this.notificationChannelFormService.createNotificationChannelFormGroup();

  compareTemplateNotification = (o1: ITemplateNotification | null, o2: ITemplateNotification | null): boolean =>
    this.templateNotificationService.compareTemplateNotification(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ notificationChannel }) => {
      this.notificationChannel = notificationChannel;
      if (notificationChannel) {
        this.updateForm(notificationChannel);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const notificationChannel = this.notificationChannelFormService.getNotificationChannel(this.editForm);
    if (notificationChannel.id !== null) {
      this.subscribeToSaveResponse(this.notificationChannelService.update(notificationChannel));
    } else {
      this.subscribeToSaveResponse(this.notificationChannelService.create(notificationChannel));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<INotificationChannel>>): void {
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

  protected updateForm(notificationChannel: INotificationChannel): void {
    this.notificationChannel = notificationChannel;
    this.notificationChannelFormService.resetForm(this.editForm, notificationChannel);

    this.templateNotificationsSharedCollection =
      this.templateNotificationService.addTemplateNotificationToCollectionIfMissing<ITemplateNotification>(
        this.templateNotificationsSharedCollection,
        notificationChannel.templateNotification,
      );
  }

  protected loadRelationshipsOptions(): void {
    this.templateNotificationService
      .query()
      .pipe(map((res: HttpResponse<ITemplateNotification[]>) => res.body ?? []))
      .pipe(
        map((templateNotifications: ITemplateNotification[]) =>
          this.templateNotificationService.addTemplateNotificationToCollectionIfMissing<ITemplateNotification>(
            templateNotifications,
            this.notificationChannel?.templateNotification,
          ),
        ),
      )
      .subscribe((templateNotifications: ITemplateNotification[]) => (this.templateNotificationsSharedCollection = templateNotifications));
  }
}
