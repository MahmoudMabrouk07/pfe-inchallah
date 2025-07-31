import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../template-notification.test-samples';

import { TemplateNotificationFormService } from './template-notification-form.service';

describe('TemplateNotification Form Service', () => {
  let service: TemplateNotificationFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(TemplateNotificationFormService);
  });

  describe('Service methods', () => {
    describe('createTemplateNotificationFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createTemplateNotificationFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            name: expect.any(Object),
            type: expect.any(Object),
          }),
        );
      });

      it('passing ITemplateNotification should create a new form with FormGroup', () => {
        const formGroup = service.createTemplateNotificationFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            name: expect.any(Object),
            type: expect.any(Object),
          }),
        );
      });
    });

    describe('getTemplateNotification', () => {
      it('should return NewTemplateNotification for default TemplateNotification initial value', () => {
        const formGroup = service.createTemplateNotificationFormGroup(sampleWithNewData);

        const templateNotification = service.getTemplateNotification(formGroup) as any;

        expect(templateNotification).toMatchObject(sampleWithNewData);
      });

      it('should return NewTemplateNotification for empty TemplateNotification initial value', () => {
        const formGroup = service.createTemplateNotificationFormGroup();

        const templateNotification = service.getTemplateNotification(formGroup) as any;

        expect(templateNotification).toMatchObject({});
      });

      it('should return ITemplateNotification', () => {
        const formGroup = service.createTemplateNotificationFormGroup(sampleWithRequiredData);

        const templateNotification = service.getTemplateNotification(formGroup) as any;

        expect(templateNotification).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing ITemplateNotification should not enable id FormControl', () => {
        const formGroup = service.createTemplateNotificationFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewTemplateNotification should disable id FormControl', () => {
        const formGroup = service.createTemplateNotificationFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
