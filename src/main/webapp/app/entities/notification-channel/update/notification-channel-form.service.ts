import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { INotificationChannel, NewNotificationChannel } from '../notification-channel.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts INotificationChannel for edit and NewNotificationChannelFormGroupInput for create.
 */
type NotificationChannelFormGroupInput = INotificationChannel | PartialWithRequiredKeyOf<NewNotificationChannel>;

type NotificationChannelFormDefaults = Pick<NewNotificationChannel, 'id'>;

type NotificationChannelFormGroupContent = {
  id: FormControl<INotificationChannel['id'] | NewNotificationChannel['id']>;
  notificationType: FormControl<INotificationChannel['notificationType']>;
  configuration: FormControl<INotificationChannel['configuration']>;
  templateNotification: FormControl<INotificationChannel['templateNotification']>;
};

export type NotificationChannelFormGroup = FormGroup<NotificationChannelFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class NotificationChannelFormService {
  createNotificationChannelFormGroup(notificationChannel: NotificationChannelFormGroupInput = { id: null }): NotificationChannelFormGroup {
    const notificationChannelRawValue = {
      ...this.getFormDefaults(),
      ...notificationChannel,
    };
    return new FormGroup<NotificationChannelFormGroupContent>({
      id: new FormControl(
        { value: notificationChannelRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      notificationType: new FormControl(notificationChannelRawValue.notificationType, {
        validators: [Validators.required],
      }),
      configuration: new FormControl(notificationChannelRawValue.configuration, {
        validators: [Validators.required],
      }),
      templateNotification: new FormControl(notificationChannelRawValue.templateNotification),
    });
  }

  getNotificationChannel(form: NotificationChannelFormGroup): INotificationChannel | NewNotificationChannel {
    return form.getRawValue() as INotificationChannel | NewNotificationChannel;
  }

  resetForm(form: NotificationChannelFormGroup, notificationChannel: NotificationChannelFormGroupInput): void {
    const notificationChannelRawValue = { ...this.getFormDefaults(), ...notificationChannel };
    form.reset(
      {
        ...notificationChannelRawValue,
        id: { value: notificationChannelRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): NotificationChannelFormDefaults {
    return {
      id: null,
    };
  }
}
