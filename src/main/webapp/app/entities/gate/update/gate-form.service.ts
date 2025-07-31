import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IGate, NewGate } from '../gate.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IGate for edit and NewGateFormGroupInput for create.
 */
type GateFormGroupInput = IGate | PartialWithRequiredKeyOf<NewGate>;

type GateFormDefaults = Pick<NewGate, 'id'>;

type GateFormGroupContent = {
  id: FormControl<IGate['id'] | NewGate['id']>;
  condition: FormControl<IGate['condition']>;
  actionSiVrai: FormControl<IGate['actionSiVrai']>;
  actionSiFaux: FormControl<IGate['actionSiFaux']>;
  workflowInstance: FormControl<IGate['workflowInstance']>;
};

export type GateFormGroup = FormGroup<GateFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class GateFormService {
  createGateFormGroup(gate: GateFormGroupInput = { id: null }): GateFormGroup {
    const gateRawValue = {
      ...this.getFormDefaults(),
      ...gate,
    };
    return new FormGroup<GateFormGroupContent>({
      id: new FormControl(
        { value: gateRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      condition: new FormControl(gateRawValue.condition, {
        validators: [Validators.required],
      }),
      actionSiVrai: new FormControl(gateRawValue.actionSiVrai, {
        validators: [Validators.required],
      }),
      actionSiFaux: new FormControl(gateRawValue.actionSiFaux, {
        validators: [Validators.required],
      }),
      workflowInstance: new FormControl(gateRawValue.workflowInstance),
    });
  }

  getGate(form: GateFormGroup): IGate | NewGate {
    return form.getRawValue() as IGate | NewGate;
  }

  resetForm(form: GateFormGroup, gate: GateFormGroupInput): void {
    const gateRawValue = { ...this.getFormDefaults(), ...gate };
    form.reset(
      {
        ...gateRawValue,
        id: { value: gateRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): GateFormDefaults {
    return {
      id: null,
    };
  }
}
