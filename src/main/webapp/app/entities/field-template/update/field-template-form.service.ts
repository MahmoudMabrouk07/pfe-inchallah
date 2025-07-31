import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IFieldTemplate, NewFieldTemplate } from '../field-template.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IFieldTemplate for edit and NewFieldTemplateFormGroupInput for create.
 */
type FieldTemplateFormGroupInput = IFieldTemplate | PartialWithRequiredKeyOf<NewFieldTemplate>;

type FieldTemplateFormDefaults = Pick<NewFieldTemplate, 'id'>;

type FieldTemplateFormGroupContent = {
  id: FormControl<IFieldTemplate['id'] | NewFieldTemplate['id']>;
  fieldName: FormControl<IFieldTemplate['fieldName']>;
  fieldType: FormControl<IFieldTemplate['fieldType']>;
  regexValidation: FormControl<IFieldTemplate['regexValidation']>;
  claimTemplate: FormControl<IFieldTemplate['claimTemplate']>;
};

export type FieldTemplateFormGroup = FormGroup<FieldTemplateFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class FieldTemplateFormService {
  createFieldTemplateFormGroup(fieldTemplate: FieldTemplateFormGroupInput = { id: null }): FieldTemplateFormGroup {
    const fieldTemplateRawValue = {
      ...this.getFormDefaults(),
      ...fieldTemplate,
    };
    return new FormGroup<FieldTemplateFormGroupContent>({
      id: new FormControl(
        { value: fieldTemplateRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      fieldName: new FormControl(fieldTemplateRawValue.fieldName, {
        validators: [Validators.required],
      }),
      fieldType: new FormControl(fieldTemplateRawValue.fieldType, {
        validators: [Validators.required],
      }),
      regexValidation: new FormControl(fieldTemplateRawValue.regexValidation),
      claimTemplate: new FormControl(fieldTemplateRawValue.claimTemplate),
    });
  }

  getFieldTemplate(form: FieldTemplateFormGroup): IFieldTemplate | NewFieldTemplate {
    return form.getRawValue() as IFieldTemplate | NewFieldTemplate;
  }

  resetForm(form: FieldTemplateFormGroup, fieldTemplate: FieldTemplateFormGroupInput): void {
    const fieldTemplateRawValue = { ...this.getFormDefaults(), ...fieldTemplate };
    form.reset(
      {
        ...fieldTemplateRawValue,
        id: { value: fieldTemplateRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): FieldTemplateFormDefaults {
    return {
      id: null,
    };
  }
}
