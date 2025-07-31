import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../claim-template.test-samples';

import { ClaimTemplateFormService } from './claim-template-form.service';

describe('ClaimTemplate Form Service', () => {
  let service: ClaimTemplateFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ClaimTemplateFormService);
  });

  describe('Service methods', () => {
    describe('createClaimTemplateFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createClaimTemplateFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            name: expect.any(Object),
            type: expect.any(Object),
          }),
        );
      });

      it('passing IClaimTemplate should create a new form with FormGroup', () => {
        const formGroup = service.createClaimTemplateFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            name: expect.any(Object),
            type: expect.any(Object),
          }),
        );
      });
    });

    describe('getClaimTemplate', () => {
      it('should return NewClaimTemplate for default ClaimTemplate initial value', () => {
        const formGroup = service.createClaimTemplateFormGroup(sampleWithNewData);

        const claimTemplate = service.getClaimTemplate(formGroup) as any;

        expect(claimTemplate).toMatchObject(sampleWithNewData);
      });

      it('should return NewClaimTemplate for empty ClaimTemplate initial value', () => {
        const formGroup = service.createClaimTemplateFormGroup();

        const claimTemplate = service.getClaimTemplate(formGroup) as any;

        expect(claimTemplate).toMatchObject({});
      });

      it('should return IClaimTemplate', () => {
        const formGroup = service.createClaimTemplateFormGroup(sampleWithRequiredData);

        const claimTemplate = service.getClaimTemplate(formGroup) as any;

        expect(claimTemplate).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IClaimTemplate should not enable id FormControl', () => {
        const formGroup = service.createClaimTemplateFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewClaimTemplate should disable id FormControl', () => {
        const formGroup = service.createClaimTemplateFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
