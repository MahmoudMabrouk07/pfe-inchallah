import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../fraud-detection.test-samples';

import { FraudDetectionFormService } from './fraud-detection-form.service';

describe('FraudDetection Form Service', () => {
  let service: FraudDetectionFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(FraudDetectionFormService);
  });

  describe('Service methods', () => {
    describe('createFraudDetectionFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createFraudDetectionFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            model: expect.any(Object),
            score: expect.any(Object),
            detectionDate: expect.any(Object),
            riskLevel: expect.any(Object),
            details: expect.any(Object),
            modelAI: expect.any(Object),
          }),
        );
      });

      it('passing IFraudDetection should create a new form with FormGroup', () => {
        const formGroup = service.createFraudDetectionFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            model: expect.any(Object),
            score: expect.any(Object),
            detectionDate: expect.any(Object),
            riskLevel: expect.any(Object),
            details: expect.any(Object),
            modelAI: expect.any(Object),
          }),
        );
      });
    });

    describe('getFraudDetection', () => {
      it('should return NewFraudDetection for default FraudDetection initial value', () => {
        const formGroup = service.createFraudDetectionFormGroup(sampleWithNewData);

        const fraudDetection = service.getFraudDetection(formGroup) as any;

        expect(fraudDetection).toMatchObject(sampleWithNewData);
      });

      it('should return NewFraudDetection for empty FraudDetection initial value', () => {
        const formGroup = service.createFraudDetectionFormGroup();

        const fraudDetection = service.getFraudDetection(formGroup) as any;

        expect(fraudDetection).toMatchObject({});
      });

      it('should return IFraudDetection', () => {
        const formGroup = service.createFraudDetectionFormGroup(sampleWithRequiredData);

        const fraudDetection = service.getFraudDetection(formGroup) as any;

        expect(fraudDetection).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IFraudDetection should not enable id FormControl', () => {
        const formGroup = service.createFraudDetectionFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewFraudDetection should disable id FormControl', () => {
        const formGroup = service.createFraudDetectionFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
