import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../notification-channel-template.test-samples';

import { NotificationChannelTemplateFormService } from './notification-channel-template-form.service';

describe('NotificationChannelTemplate Form Service', () => {
  let service: NotificationChannelTemplateFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(NotificationChannelTemplateFormService);
  });

  describe('Service methods', () => {
    describe('createNotificationChannelTemplateFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createNotificationChannelTemplateFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            notificationId: expect.any(Object),
            channelNotificationId: expect.any(Object),
            notificationChannel: expect.any(Object),
            templateNotification: expect.any(Object),
            claimNotification: expect.any(Object),
          }),
        );
      });

      it('passing INotificationChannelTemplate should create a new form with FormGroup', () => {
        const formGroup = service.createNotificationChannelTemplateFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            notificationId: expect.any(Object),
            channelNotificationId: expect.any(Object),
            notificationChannel: expect.any(Object),
            templateNotification: expect.any(Object),
            claimNotification: expect.any(Object),
          }),
        );
      });
    });

    describe('getNotificationChannelTemplate', () => {
      it('should return NewNotificationChannelTemplate for default NotificationChannelTemplate initial value', () => {
        const formGroup = service.createNotificationChannelTemplateFormGroup(sampleWithNewData);

        const notificationChannelTemplate = service.getNotificationChannelTemplate(formGroup) as any;

        expect(notificationChannelTemplate).toMatchObject(sampleWithNewData);
      });

      it('should return NewNotificationChannelTemplate for empty NotificationChannelTemplate initial value', () => {
        const formGroup = service.createNotificationChannelTemplateFormGroup();

        const notificationChannelTemplate = service.getNotificationChannelTemplate(formGroup) as any;

        expect(notificationChannelTemplate).toMatchObject({});
      });

      it('should return INotificationChannelTemplate', () => {
        const formGroup = service.createNotificationChannelTemplateFormGroup(sampleWithRequiredData);

        const notificationChannelTemplate = service.getNotificationChannelTemplate(formGroup) as any;

        expect(notificationChannelTemplate).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing INotificationChannelTemplate should not enable id FormControl', () => {
        const formGroup = service.createNotificationChannelTemplateFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewNotificationChannelTemplate should disable id FormControl', () => {
        const formGroup = service.createNotificationChannelTemplateFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
