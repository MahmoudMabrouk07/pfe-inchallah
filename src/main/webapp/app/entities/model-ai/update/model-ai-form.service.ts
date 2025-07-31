import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IModelAI, NewModelAI } from '../model-ai.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IModelAI for edit and NewModelAIFormGroupInput for create.
 */
type ModelAIFormGroupInput = IModelAI | PartialWithRequiredKeyOf<NewModelAI>;

type ModelAIFormDefaults = Pick<NewModelAI, 'id'>;

type ModelAIFormGroupContent = {
  id: FormControl<IModelAI['id'] | NewModelAI['id']>;
  fraudScore: FormControl<IModelAI['fraudScore']>;
  classification: FormControl<IModelAI['classification']>;
};

export type ModelAIFormGroup = FormGroup<ModelAIFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class ModelAIFormService {
  createModelAIFormGroup(modelAI: ModelAIFormGroupInput = { id: null }): ModelAIFormGroup {
    const modelAIRawValue = {
      ...this.getFormDefaults(),
      ...modelAI,
    };
    return new FormGroup<ModelAIFormGroupContent>({
      id: new FormControl(
        { value: modelAIRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      fraudScore: new FormControl(modelAIRawValue.fraudScore, {
        validators: [Validators.required],
      }),
      classification: new FormControl(modelAIRawValue.classification, {
        validators: [Validators.required],
      }),
    });
  }

  getModelAI(form: ModelAIFormGroup): IModelAI | NewModelAI {
    return form.getRawValue() as IModelAI | NewModelAI;
  }

  resetForm(form: ModelAIFormGroup, modelAI: ModelAIFormGroupInput): void {
    const modelAIRawValue = { ...this.getFormDefaults(), ...modelAI };
    form.reset(
      {
        ...modelAIRawValue,
        id: { value: modelAIRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): ModelAIFormDefaults {
    return {
      id: null,
    };
  }
}
