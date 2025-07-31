import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IClaimTemplate, NewClaimTemplate } from '../claim-template.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IClaimTemplate for edit and NewClaimTemplateFormGroupInput for create.
 */
type ClaimTemplateFormGroupInput = IClaimTemplate | PartialWithRequiredKeyOf<NewClaimTemplate>;

type ClaimTemplateFormDefaults = Pick<NewClaimTemplate, 'id'>;

type ClaimTemplateFormGroupContent = {
  id: FormControl<IClaimTemplate['id'] | NewClaimTemplate['id']>;
  name: FormControl<IClaimTemplate['name']>;
  type: FormControl<IClaimTemplate['type']>;
};

export type ClaimTemplateFormGroup = FormGroup<ClaimTemplateFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class ClaimTemplateFormService {
  createClaimTemplateFormGroup(claimTemplate: ClaimTemplateFormGroupInput = { id: null }): ClaimTemplateFormGroup {
    const claimTemplateRawValue = {
      ...this.getFormDefaults(),
      ...claimTemplate,
    };
    return new FormGroup<ClaimTemplateFormGroupContent>({
      id: new FormControl(
        { value: claimTemplateRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      name: new FormControl(claimTemplateRawValue.name, {
        validators: [Validators.required],
      }),
      type: new FormControl(claimTemplateRawValue.type, {
        validators: [Validators.required],
      }),
    });
  }

  getClaimTemplate(form: ClaimTemplateFormGroup): IClaimTemplate | NewClaimTemplate {
    return form.getRawValue() as IClaimTemplate | NewClaimTemplate;
  }

  resetForm(form: ClaimTemplateFormGroup, claimTemplate: ClaimTemplateFormGroupInput): void {
    const claimTemplateRawValue = { ...this.getFormDefaults(), ...claimTemplate };
    form.reset(
      {
        ...claimTemplateRawValue,
        id: { value: claimTemplateRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): ClaimTemplateFormDefaults {
    return {
      id: null,
    };
  }
}
