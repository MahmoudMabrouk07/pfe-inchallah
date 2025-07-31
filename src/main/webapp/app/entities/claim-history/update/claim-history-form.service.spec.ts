import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../claim-history.test-samples';

import { ClaimHistoryFormService } from './claim-history-form.service';

describe('ClaimHistory Form Service', () => {
  let service: ClaimHistoryFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ClaimHistoryFormService);
  });

  describe('Service methods', () => {
    describe('createClaimHistoryFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createClaimHistoryFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            modificationDate: expect.any(Object),
            oldStatus: expect.any(Object),
            newStatus: expect.any(Object),
            comment: expect.any(Object),
          }),
        );
      });

      it('passing IClaimHistory should create a new form with FormGroup', () => {
        const formGroup = service.createClaimHistoryFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            modificationDate: expect.any(Object),
            oldStatus: expect.any(Object),
            newStatus: expect.any(Object),
            comment: expect.any(Object),
          }),
        );
      });
    });

    describe('getClaimHistory', () => {
      it('should return NewClaimHistory for default ClaimHistory initial value', () => {
        const formGroup = service.createClaimHistoryFormGroup(sampleWithNewData);

        const claimHistory = service.getClaimHistory(formGroup) as any;

        expect(claimHistory).toMatchObject(sampleWithNewData);
      });

      it('should return NewClaimHistory for empty ClaimHistory initial value', () => {
        const formGroup = service.createClaimHistoryFormGroup();

        const claimHistory = service.getClaimHistory(formGroup) as any;

        expect(claimHistory).toMatchObject({});
      });

      it('should return IClaimHistory', () => {
        const formGroup = service.createClaimHistoryFormGroup(sampleWithRequiredData);

        const claimHistory = service.getClaimHistory(formGroup) as any;

        expect(claimHistory).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IClaimHistory should not enable id FormControl', () => {
        const formGroup = service.createClaimHistoryFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewClaimHistory should disable id FormControl', () => {
        const formGroup = service.createClaimHistoryFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
