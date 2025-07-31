import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../notification-channel.test-samples';

import { NotificationChannelFormService } from './notification-channel-form.service';

describe('NotificationChannel Form Service', () => {
  let service: NotificationChannelFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(NotificationChannelFormService);
  });

  describe('Service methods', () => {
    describe('createNotificationChannelFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createNotificationChannelFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            notificationType: expect.any(Object),
            configuration: expect.any(Object),
            templateNotification: expect.any(Object),
          }),
        );
      });

      it('passing INotificationChannel should create a new form with FormGroup', () => {
        const formGroup = service.createNotificationChannelFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            notificationType: expect.any(Object),
            configuration: expect.any(Object),
            templateNotification: expect.any(Object),
          }),
        );
      });
    });

    describe('getNotificationChannel', () => {
      it('should return NewNotificationChannel for default NotificationChannel initial value', () => {
        const formGroup = service.createNotificationChannelFormGroup(sampleWithNewData);

        const notificationChannel = service.getNotificationChannel(formGroup) as any;

        expect(notificationChannel).toMatchObject(sampleWithNewData);
      });

      it('should return NewNotificationChannel for empty NotificationChannel initial value', () => {
        const formGroup = service.createNotificationChannelFormGroup();

        const notificationChannel = service.getNotificationChannel(formGroup) as any;

        expect(notificationChannel).toMatchObject({});
      });

      it('should return INotificationChannel', () => {
        const formGroup = service.createNotificationChannelFormGroup(sampleWithRequiredData);

        const notificationChannel = service.getNotificationChannel(formGroup) as any;

        expect(notificationChannel).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing INotificationChannel should not enable id FormControl', () => {
        const formGroup = service.createNotificationChannelFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewNotificationChannel should disable id FormControl', () => {
        const formGroup = service.createNotificationChannelFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
