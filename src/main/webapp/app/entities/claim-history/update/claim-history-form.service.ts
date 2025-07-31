import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';
import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IClaimHistory, NewClaimHistory } from '../claim-history.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IClaimHistory for edit and NewClaimHistoryFormGroupInput for create.
 */
type ClaimHistoryFormGroupInput = IClaimHistory | PartialWithRequiredKeyOf<NewClaimHistory>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IClaimHistory | NewClaimHistory> = Omit<T, 'modificationDate'> & {
  modificationDate?: string | null;
};

type ClaimHistoryFormRawValue = FormValueOf<IClaimHistory>;

type NewClaimHistoryFormRawValue = FormValueOf<NewClaimHistory>;

type ClaimHistoryFormDefaults = Pick<NewClaimHistory, 'id' | 'modificationDate'>;

type ClaimHistoryFormGroupContent = {
  id: FormControl<ClaimHistoryFormRawValue['id'] | NewClaimHistory['id']>;
  modificationDate: FormControl<ClaimHistoryFormRawValue['modificationDate']>;
  oldStatus: FormControl<ClaimHistoryFormRawValue['oldStatus']>;
  newStatus: FormControl<ClaimHistoryFormRawValue['newStatus']>;
  comment: FormControl<ClaimHistoryFormRawValue['comment']>;
};

export type ClaimHistoryFormGroup = FormGroup<ClaimHistoryFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class ClaimHistoryFormService {
  createClaimHistoryFormGroup(claimHistory: ClaimHistoryFormGroupInput = { id: null }): ClaimHistoryFormGroup {
    const claimHistoryRawValue = this.convertClaimHistoryToClaimHistoryRawValue({
      ...this.getFormDefaults(),
      ...claimHistory,
    });
    return new FormGroup<ClaimHistoryFormGroupContent>({
      id: new FormControl(
        { value: claimHistoryRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      modificationDate: new FormControl(claimHistoryRawValue.modificationDate, {
        validators: [Validators.required],
      }),
      oldStatus: new FormControl(claimHistoryRawValue.oldStatus),
      newStatus: new FormControl(claimHistoryRawValue.newStatus, {
        validators: [Validators.required],
      }),
      comment: new FormControl(claimHistoryRawValue.comment),
    });
  }

  getClaimHistory(form: ClaimHistoryFormGroup): IClaimHistory | NewClaimHistory {
    return this.convertClaimHistoryRawValueToClaimHistory(form.getRawValue() as ClaimHistoryFormRawValue | NewClaimHistoryFormRawValue);
  }

  resetForm(form: ClaimHistoryFormGroup, claimHistory: ClaimHistoryFormGroupInput): void {
    const claimHistoryRawValue = this.convertClaimHistoryToClaimHistoryRawValue({ ...this.getFormDefaults(), ...claimHistory });
    form.reset(
      {
        ...claimHistoryRawValue,
        id: { value: claimHistoryRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): ClaimHistoryFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      modificationDate: currentTime,
    };
  }

  private convertClaimHistoryRawValueToClaimHistory(
    rawClaimHistory: ClaimHistoryFormRawValue | NewClaimHistoryFormRawValue,
  ): IClaimHistory | NewClaimHistory {
    return {
      ...rawClaimHistory,
      modificationDate: dayjs(rawClaimHistory.modificationDate, DATE_TIME_FORMAT),
    };
  }

  private convertClaimHistoryToClaimHistoryRawValue(
    claimHistory: IClaimHistory | (Partial<NewClaimHistory> & ClaimHistoryFormDefaults),
  ): ClaimHistoryFormRawValue | PartialWithRequiredKeyOf<NewClaimHistoryFormRawValue> {
    return {
      ...claimHistory,
      modificationDate: claimHistory.modificationDate ? claimHistory.modificationDate.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
