import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../administrator.test-samples';

import { AdministratorFormService } from './administrator-form.service';

describe('Administrator Form Service', () => {
  let service: AdministratorFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(AdministratorFormService);
  });

  describe('Service methods', () => {
    describe('createAdministratorFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createAdministratorFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            firstName: expect.any(Object),
            lastName: expect.any(Object),
            email: expect.any(Object),
            password: expect.any(Object),
            phoneNumber: expect.any(Object),
            department: expect.any(Object),
            user: expect.any(Object),
            organization: expect.any(Object),
          }),
        );
      });

      it('passing IAdministrator should create a new form with FormGroup', () => {
        const formGroup = service.createAdministratorFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            firstName: expect.any(Object),
            lastName: expect.any(Object),
            email: expect.any(Object),
            password: expect.any(Object),
            phoneNumber: expect.any(Object),
            department: expect.any(Object),
            user: expect.any(Object),
            organization: expect.any(Object),
          }),
        );
      });
    });

    describe('getAdministrator', () => {
      it('should return NewAdministrator for default Administrator initial value', () => {
        const formGroup = service.createAdministratorFormGroup(sampleWithNewData);

        const administrator = service.getAdministrator(formGroup) as any;

        expect(administrator).toMatchObject(sampleWithNewData);
      });

      it('should return NewAdministrator for empty Administrator initial value', () => {
        const formGroup = service.createAdministratorFormGroup();

        const administrator = service.getAdministrator(formGroup) as any;

        expect(administrator).toMatchObject({});
      });

      it('should return IAdministrator', () => {
        const formGroup = service.createAdministratorFormGroup(sampleWithRequiredData);

        const administrator = service.getAdministrator(formGroup) as any;

        expect(administrator).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IAdministrator should not enable id FormControl', () => {
        const formGroup = service.createAdministratorFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewAdministrator should disable id FormControl', () => {
        const formGroup = service.createAdministratorFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
