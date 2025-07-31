import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IAdministrator, NewAdministrator } from '../administrator.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IAdministrator for edit and NewAdministratorFormGroupInput for create.
 */
type AdministratorFormGroupInput = IAdministrator | PartialWithRequiredKeyOf<NewAdministrator>;

type AdministratorFormDefaults = Pick<NewAdministrator, 'id'>;

type AdministratorFormGroupContent = {
  id: FormControl<IAdministrator['id'] | NewAdministrator['id']>;
  firstName: FormControl<IAdministrator['firstName']>;
  lastName: FormControl<IAdministrator['lastName']>;
  email: FormControl<IAdministrator['email']>;
  password: FormControl<IAdministrator['password']>;
  phoneNumber: FormControl<IAdministrator['phoneNumber']>;
  department: FormControl<IAdministrator['department']>;
  user: FormControl<IAdministrator['user']>;
  organization: FormControl<IAdministrator['organization']>;
};

export type AdministratorFormGroup = FormGroup<AdministratorFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class AdministratorFormService {
  createAdministratorFormGroup(administrator: AdministratorFormGroupInput = { id: null }): AdministratorFormGroup {
    const administratorRawValue = {
      ...this.getFormDefaults(),
      ...administrator,
    };
    return new FormGroup<AdministratorFormGroupContent>({
      id: new FormControl(
        { value: administratorRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      firstName: new FormControl(administratorRawValue.firstName, {
        validators: [Validators.required],
      }),
      lastName: new FormControl(administratorRawValue.lastName, {
        validators: [Validators.required],
      }),
      email: new FormControl(administratorRawValue.email, {
        validators: [Validators.required],
      }),
      password: new FormControl(administratorRawValue.password, {
        validators: [Validators.required],
      }),
      phoneNumber: new FormControl(administratorRawValue.phoneNumber),
      department: new FormControl(administratorRawValue.department, {
        validators: [Validators.required],
      }),
      user: new FormControl(administratorRawValue.user),
      organization: new FormControl(administratorRawValue.organization),
    });
  }

  getAdministrator(form: AdministratorFormGroup): IAdministrator | NewAdministrator {
    return form.getRawValue() as IAdministrator | NewAdministrator;
  }

  resetForm(form: AdministratorFormGroup, administrator: AdministratorFormGroupInput): void {
    const administratorRawValue = { ...this.getFormDefaults(), ...administrator };
    form.reset(
      {
        ...administratorRawValue,
        id: { value: administratorRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): AdministratorFormDefaults {
    return {
      id: null,
    };
  }
}
