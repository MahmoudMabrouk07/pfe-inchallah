import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';
import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IFraudDetection, NewFraudDetection } from '../fraud-detection.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IFraudDetection for edit and NewFraudDetectionFormGroupInput for create.
 */
type FraudDetectionFormGroupInput = IFraudDetection | PartialWithRequiredKeyOf<NewFraudDetection>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IFraudDetection | NewFraudDetection> = Omit<T, 'detectionDate'> & {
  detectionDate?: string | null;
};

type FraudDetectionFormRawValue = FormValueOf<IFraudDetection>;

type NewFraudDetectionFormRawValue = FormValueOf<NewFraudDetection>;

type FraudDetectionFormDefaults = Pick<NewFraudDetection, 'id' | 'detectionDate'>;

type FraudDetectionFormGroupContent = {
  id: FormControl<FraudDetectionFormRawValue['id'] | NewFraudDetection['id']>;
  model: FormControl<FraudDetectionFormRawValue['model']>;
  score: FormControl<FraudDetectionFormRawValue['score']>;
  detectionDate: FormControl<FraudDetectionFormRawValue['detectionDate']>;
  riskLevel: FormControl<FraudDetectionFormRawValue['riskLevel']>;
  details: FormControl<FraudDetectionFormRawValue['details']>;
  modelAI: FormControl<FraudDetectionFormRawValue['modelAI']>;
};

export type FraudDetectionFormGroup = FormGroup<FraudDetectionFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class FraudDetectionFormService {
  createFraudDetectionFormGroup(fraudDetection: FraudDetectionFormGroupInput = { id: null }): FraudDetectionFormGroup {
    const fraudDetectionRawValue = this.convertFraudDetectionToFraudDetectionRawValue({
      ...this.getFormDefaults(),
      ...fraudDetection,
    });
    return new FormGroup<FraudDetectionFormGroupContent>({
      id: new FormControl(
        { value: fraudDetectionRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      model: new FormControl(fraudDetectionRawValue.model),
      score: new FormControl(fraudDetectionRawValue.score, {
        validators: [Validators.required],
      }),
      detectionDate: new FormControl(fraudDetectionRawValue.detectionDate, {
        validators: [Validators.required],
      }),
      riskLevel: new FormControl(fraudDetectionRawValue.riskLevel, {
        validators: [Validators.required],
      }),
      details: new FormControl(fraudDetectionRawValue.details, {
        validators: [Validators.required],
      }),
      modelAI: new FormControl(fraudDetectionRawValue.modelAI),
    });
  }

  getFraudDetection(form: FraudDetectionFormGroup): IFraudDetection | NewFraudDetection {
    return this.convertFraudDetectionRawValueToFraudDetection(
      form.getRawValue() as FraudDetectionFormRawValue | NewFraudDetectionFormRawValue,
    );
  }

  resetForm(form: FraudDetectionFormGroup, fraudDetection: FraudDetectionFormGroupInput): void {
    const fraudDetectionRawValue = this.convertFraudDetectionToFraudDetectionRawValue({ ...this.getFormDefaults(), ...fraudDetection });
    form.reset(
      {
        ...fraudDetectionRawValue,
        id: { value: fraudDetectionRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): FraudDetectionFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      detectionDate: currentTime,
    };
  }

  private convertFraudDetectionRawValueToFraudDetection(
    rawFraudDetection: FraudDetectionFormRawValue | NewFraudDetectionFormRawValue,
  ): IFraudDetection | NewFraudDetection {
    return {
      ...rawFraudDetection,
      detectionDate: dayjs(rawFraudDetection.detectionDate, DATE_TIME_FORMAT),
    };
  }

  private convertFraudDetectionToFraudDetectionRawValue(
    fraudDetection: IFraudDetection | (Partial<NewFraudDetection> & FraudDetectionFormDefaults),
  ): FraudDetectionFormRawValue | PartialWithRequiredKeyOf<NewFraudDetectionFormRawValue> {
    return {
      ...fraudDetection,
      detectionDate: fraudDetection.detectionDate ? fraudDetection.detectionDate.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
