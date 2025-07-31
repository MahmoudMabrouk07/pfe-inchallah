import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../claim-notification.test-samples';

import { ClaimNotificationFormService } from './claim-notification-form.service';

describe('ClaimNotification Form Service', () => {
  let service: ClaimNotificationFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ClaimNotificationFormService);
  });

  describe('Service methods', () => {
    describe('createClaimNotificationFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createClaimNotificationFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            message: expect.any(Object),
            sentDate: expect.any(Object),
            type: expect.any(Object),
            claim: expect.any(Object),
            customer: expect.any(Object),
            agent: expect.any(Object),
            administrator: expect.any(Object),
          }),
        );
      });

      it('passing IClaimNotification should create a new form with FormGroup', () => {
        const formGroup = service.createClaimNotificationFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            message: expect.any(Object),
            sentDate: expect.any(Object),
            type: expect.any(Object),
            claim: expect.any(Object),
            customer: expect.any(Object),
            agent: expect.any(Object),
            administrator: expect.any(Object),
          }),
        );
      });
    });

    describe('getClaimNotification', () => {
      it('should return NewClaimNotification for default ClaimNotification initial value', () => {
        const formGroup = service.createClaimNotificationFormGroup(sampleWithNewData);

        const claimNotification = service.getClaimNotification(formGroup) as any;

        expect(claimNotification).toMatchObject(sampleWithNewData);
      });

      it('should return NewClaimNotification for empty ClaimNotification initial value', () => {
        const formGroup = service.createClaimNotificationFormGroup();

        const claimNotification = service.getClaimNotification(formGroup) as any;

        expect(claimNotification).toMatchObject({});
      });

      it('should return IClaimNotification', () => {
        const formGroup = service.createClaimNotificationFormGroup(sampleWithRequiredData);

        const claimNotification = service.getClaimNotification(formGroup) as any;

        expect(claimNotification).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IClaimNotification should not enable id FormControl', () => {
        const formGroup = service.createClaimNotificationFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewClaimNotification should disable id FormControl', () => {
        const formGroup = service.createClaimNotificationFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
