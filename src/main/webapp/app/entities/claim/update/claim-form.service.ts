import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';
import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IClaim, NewClaim } from '../claim.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IClaim for edit and NewClaimFormGroupInput for create.
 */
type ClaimFormGroupInput = IClaim | PartialWithRequiredKeyOf<NewClaim>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IClaim | NewClaim> = Omit<T, 'submissionDate' | 'resolutionDate'> & {
  submissionDate?: string | null;
  resolutionDate?: string | null;
};

type ClaimFormRawValue = FormValueOf<IClaim>;

type NewClaimFormRawValue = FormValueOf<NewClaim>;

type ClaimFormDefaults = Pick<NewClaim, 'id' | 'submissionDate' | 'resolutionDate' | 'fraudConfirmed'>;

type ClaimFormGroupContent = {
  id: FormControl<ClaimFormRawValue['id'] | NewClaim['id']>;
  title: FormControl<ClaimFormRawValue['title']>;
  description: FormControl<ClaimFormRawValue['description']>;
  priority: FormControl<ClaimFormRawValue['priority']>;
  status: FormControl<ClaimFormRawValue['status']>;
  type: FormControl<ClaimFormRawValue['type']>;
  submissionDate: FormControl<ClaimFormRawValue['submissionDate']>;
  resolutionDate: FormControl<ClaimFormRawValue['resolutionDate']>;
  fraudConfirmed: FormControl<ClaimFormRawValue['fraudConfirmed']>;
  claimTemplate: FormControl<ClaimFormRawValue['claimTemplate']>;
  customer: FormControl<ClaimFormRawValue['customer']>;
  agent: FormControl<ClaimFormRawValue['agent']>;
  administrator: FormControl<ClaimFormRawValue['administrator']>;
  modelAI: FormControl<ClaimFormRawValue['modelAI']>;
};

export type ClaimFormGroup = FormGroup<ClaimFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class ClaimFormService {
  createClaimFormGroup(claim: ClaimFormGroupInput = { id: null }): ClaimFormGroup {
    const claimRawValue = this.convertClaimToClaimRawValue({
      ...this.getFormDefaults(),
      ...claim,
    });
    return new FormGroup<ClaimFormGroupContent>({
      id: new FormControl(
        { value: claimRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      title: new FormControl(claimRawValue.title, {
        validators: [Validators.required],
      }),
      description: new FormControl(claimRawValue.description, {
        validators: [Validators.required],
      }),
      priority: new FormControl(claimRawValue.priority, {
        validators: [Validators.required],
      }),
      status: new FormControl(claimRawValue.status, {
        validators: [Validators.required],
      }),
      type: new FormControl(claimRawValue.type),
      submissionDate: new FormControl(claimRawValue.submissionDate, {
        validators: [Validators.required],
      }),
      resolutionDate: new FormControl(claimRawValue.resolutionDate),
      fraudConfirmed: new FormControl(claimRawValue.fraudConfirmed),
      claimTemplate: new FormControl(claimRawValue.claimTemplate),
      customer: new FormControl(claimRawValue.customer),
      agent: new FormControl(claimRawValue.agent),
      administrator: new FormControl(claimRawValue.administrator),
      modelAI: new FormControl(claimRawValue.modelAI),
    });
  }

  getClaim(form: ClaimFormGroup): IClaim | NewClaim {
    return this.convertClaimRawValueToClaim(form.getRawValue() as ClaimFormRawValue | NewClaimFormRawValue);
  }

  resetForm(form: ClaimFormGroup, claim: ClaimFormGroupInput): void {
    const claimRawValue = this.convertClaimToClaimRawValue({ ...this.getFormDefaults(), ...claim });
    form.reset(
      {
        ...claimRawValue,
        id: { value: claimRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): ClaimFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      submissionDate: currentTime,
      resolutionDate: currentTime,
      fraudConfirmed: false,
    };
  }

  private convertClaimRawValueToClaim(rawClaim: ClaimFormRawValue | NewClaimFormRawValue): IClaim | NewClaim {
    return {
      ...rawClaim,
      submissionDate: dayjs(rawClaim.submissionDate, DATE_TIME_FORMAT),
      resolutionDate: dayjs(rawClaim.resolutionDate, DATE_TIME_FORMAT),
    };
  }

  private convertClaimToClaimRawValue(
    claim: IClaim | (Partial<NewClaim> & ClaimFormDefaults),
  ): ClaimFormRawValue | PartialWithRequiredKeyOf<NewClaimFormRawValue> {
    return {
      ...claim,
      submissionDate: claim.submissionDate ? claim.submissionDate.format(DATE_TIME_FORMAT) : undefined,
      resolutionDate: claim.resolutionDate ? claim.resolutionDate.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
