import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { INotificationChannelTemplate, NewNotificationChannelTemplate } from '../notification-channel-template.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts INotificationChannelTemplate for edit and NewNotificationChannelTemplateFormGroupInput for create.
 */
type NotificationChannelTemplateFormGroupInput = INotificationChannelTemplate | PartialWithRequiredKeyOf<NewNotificationChannelTemplate>;

type NotificationChannelTemplateFormDefaults = Pick<NewNotificationChannelTemplate, 'id'>;

type NotificationChannelTemplateFormGroupContent = {
  id: FormControl<INotificationChannelTemplate['id'] | NewNotificationChannelTemplate['id']>;
  notificationId: FormControl<INotificationChannelTemplate['notificationId']>;
  channelNotificationId: FormControl<INotificationChannelTemplate['channelNotificationId']>;
  notificationChannel: FormControl<INotificationChannelTemplate['notificationChannel']>;
  templateNotification: FormControl<INotificationChannelTemplate['templateNotification']>;
  claimNotification: FormControl<INotificationChannelTemplate['claimNotification']>;
};

export type NotificationChannelTemplateFormGroup = FormGroup<NotificationChannelTemplateFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class NotificationChannelTemplateFormService {
  createNotificationChannelTemplateFormGroup(
    notificationChannelTemplate: NotificationChannelTemplateFormGroupInput = { id: null },
  ): NotificationChannelTemplateFormGroup {
    const notificationChannelTemplateRawValue = {
      ...this.getFormDefaults(),
      ...notificationChannelTemplate,
    };
    return new FormGroup<NotificationChannelTemplateFormGroupContent>({
      id: new FormControl(
        { value: notificationChannelTemplateRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      notificationId: new FormControl(notificationChannelTemplateRawValue.notificationId),
      channelNotificationId: new FormControl(notificationChannelTemplateRawValue.channelNotificationId),
      notificationChannel: new FormControl(notificationChannelTemplateRawValue.notificationChannel),
      templateNotification: new FormControl(notificationChannelTemplateRawValue.templateNotification),
      claimNotification: new FormControl(notificationChannelTemplateRawValue.claimNotification),
    });
  }

  getNotificationChannelTemplate(
    form: NotificationChannelTemplateFormGroup,
  ): INotificationChannelTemplate | NewNotificationChannelTemplate {
    return form.getRawValue() as INotificationChannelTemplate | NewNotificationChannelTemplate;
  }

  resetForm(form: NotificationChannelTemplateFormGroup, notificationChannelTemplate: NotificationChannelTemplateFormGroupInput): void {
    const notificationChannelTemplateRawValue = { ...this.getFormDefaults(), ...notificationChannelTemplate };
    form.reset(
      {
        ...notificationChannelTemplateRawValue,
        id: { value: notificationChannelTemplateRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): NotificationChannelTemplateFormDefaults {
    return {
      id: null,
    };
  }
}
