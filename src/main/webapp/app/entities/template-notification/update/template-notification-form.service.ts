import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { ITemplateNotification, NewTemplateNotification } from '../template-notification.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts ITemplateNotification for edit and NewTemplateNotificationFormGroupInput for create.
 */
type TemplateNotificationFormGroupInput = ITemplateNotification | PartialWithRequiredKeyOf<NewTemplateNotification>;

type TemplateNotificationFormDefaults = Pick<NewTemplateNotification, 'id'>;

type TemplateNotificationFormGroupContent = {
  id: FormControl<ITemplateNotification['id'] | NewTemplateNotification['id']>;
  name: FormControl<ITemplateNotification['name']>;
  type: FormControl<ITemplateNotification['type']>;
};

export type TemplateNotificationFormGroup = FormGroup<TemplateNotificationFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class TemplateNotificationFormService {
  createTemplateNotificationFormGroup(
    templateNotification: TemplateNotificationFormGroupInput = { id: null },
  ): TemplateNotificationFormGroup {
    const templateNotificationRawValue = {
      ...this.getFormDefaults(),
      ...templateNotification,
    };
    return new FormGroup<TemplateNotificationFormGroupContent>({
      id: new FormControl(
        { value: templateNotificationRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      name: new FormControl(templateNotificationRawValue.name, {
        validators: [Validators.required],
      }),
      type: new FormControl(templateNotificationRawValue.type, {
        validators: [Validators.required],
      }),
    });
  }

  getTemplateNotification(form: TemplateNotificationFormGroup): ITemplateNotification | NewTemplateNotification {
    return form.getRawValue() as ITemplateNotification | NewTemplateNotification;
  }

  resetForm(form: TemplateNotificationFormGroup, templateNotification: TemplateNotificationFormGroupInput): void {
    const templateNotificationRawValue = { ...this.getFormDefaults(), ...templateNotification };
    form.reset(
      {
        ...templateNotificationRawValue,
        id: { value: templateNotificationRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): TemplateNotificationFormDefaults {
    return {
      id: null,
    };
  }
}
