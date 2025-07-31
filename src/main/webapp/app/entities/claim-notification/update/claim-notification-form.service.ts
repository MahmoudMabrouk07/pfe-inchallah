import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';
import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IClaimNotification, NewClaimNotification } from '../claim-notification.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IClaimNotification for edit and NewClaimNotificationFormGroupInput for create.
 */
type ClaimNotificationFormGroupInput = IClaimNotification | PartialWithRequiredKeyOf<NewClaimNotification>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IClaimNotification | NewClaimNotification> = Omit<T, 'sentDate'> & {
  sentDate?: string | null;
};

type ClaimNotificationFormRawValue = FormValueOf<IClaimNotification>;

type NewClaimNotificationFormRawValue = FormValueOf<NewClaimNotification>;

type ClaimNotificationFormDefaults = Pick<NewClaimNotification, 'id' | 'sentDate'>;

type ClaimNotificationFormGroupContent = {
  id: FormControl<ClaimNotificationFormRawValue['id'] | NewClaimNotification['id']>;
  message: FormControl<ClaimNotificationFormRawValue['message']>;
  sentDate: FormControl<ClaimNotificationFormRawValue['sentDate']>;
  type: FormControl<ClaimNotificationFormRawValue['type']>;
  claim: FormControl<ClaimNotificationFormRawValue['claim']>;
  customer: FormControl<ClaimNotificationFormRawValue['customer']>;
  agent: FormControl<ClaimNotificationFormRawValue['agent']>;
  administrator: FormControl<ClaimNotificationFormRawValue['administrator']>;
};

export type ClaimNotificationFormGroup = FormGroup<ClaimNotificationFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class ClaimNotificationFormService {
  createClaimNotificationFormGroup(claimNotification: ClaimNotificationFormGroupInput = { id: null }): ClaimNotificationFormGroup {
    const claimNotificationRawValue = this.convertClaimNotificationToClaimNotificationRawValue({
      ...this.getFormDefaults(),
      ...claimNotification,
    });
    return new FormGroup<ClaimNotificationFormGroupContent>({
      id: new FormControl(
        { value: claimNotificationRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      message: new FormControl(claimNotificationRawValue.message, {
        validators: [Validators.required],
      }),
      sentDate: new FormControl(claimNotificationRawValue.sentDate, {
        validators: [Validators.required],
      }),
      type: new FormControl(claimNotificationRawValue.type, {
        validators: [Validators.required],
      }),
      claim: new FormControl(claimNotificationRawValue.claim),
      customer: new FormControl(claimNotificationRawValue.customer),
      agent: new FormControl(claimNotificationRawValue.agent),
      administrator: new FormControl(claimNotificationRawValue.administrator),
    });
  }

  getClaimNotification(form: ClaimNotificationFormGroup): IClaimNotification | NewClaimNotification {
    return this.convertClaimNotificationRawValueToClaimNotification(
      form.getRawValue() as ClaimNotificationFormRawValue | NewClaimNotificationFormRawValue,
    );
  }

  resetForm(form: ClaimNotificationFormGroup, claimNotification: ClaimNotificationFormGroupInput): void {
    const claimNotificationRawValue = this.convertClaimNotificationToClaimNotificationRawValue({
      ...this.getFormDefaults(),
      ...claimNotification,
    });
    form.reset(
      {
        ...claimNotificationRawValue,
        id: { value: claimNotificationRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): ClaimNotificationFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      sentDate: currentTime,
    };
  }

  private convertClaimNotificationRawValueToClaimNotification(
    rawClaimNotification: ClaimNotificationFormRawValue | NewClaimNotificationFormRawValue,
  ): IClaimNotification | NewClaimNotification {
    return {
      ...rawClaimNotification,
      sentDate: dayjs(rawClaimNotification.sentDate, DATE_TIME_FORMAT),
    };
  }

  private convertClaimNotificationToClaimNotificationRawValue(
    claimNotification: IClaimNotification | (Partial<NewClaimNotification> & ClaimNotificationFormDefaults),
  ): ClaimNotificationFormRawValue | PartialWithRequiredKeyOf<NewClaimNotificationFormRawValue> {
    return {
      ...claimNotification,
      sentDate: claimNotification.sentDate ? claimNotification.sentDate.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
