import { TestBed } from '@angular/core/testing';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideHttpClient } from '@angular/common/http';

import { IFieldTemplate } from '../field-template.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../field-template.test-samples';

import { FieldTemplateService } from './field-template.service';

const requireRestSample: IFieldTemplate = {
  ...sampleWithRequiredData,
};

describe('FieldTemplate Service', () => {
  let service: FieldTemplateService;
  let httpMock: HttpTestingController;
  let expectedResult: IFieldTemplate | IFieldTemplate[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(FieldTemplateService);
    httpMock = TestBed.inject(HttpTestingController);
  });

  describe('Service methods', () => {
    it('should find an element', () => {
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.find(123).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should create a FieldTemplate', () => {
      const fieldTemplate = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(fieldTemplate).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a FieldTemplate', () => {
      const fieldTemplate = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(fieldTemplate).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a FieldTemplate', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of FieldTemplate', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a FieldTemplate', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addFieldTemplateToCollectionIfMissing', () => {
      it('should add a FieldTemplate to an empty array', () => {
        const fieldTemplate: IFieldTemplate = sampleWithRequiredData;
        expectedResult = service.addFieldTemplateToCollectionIfMissing([], fieldTemplate);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(fieldTemplate);
      });

      it('should not add a FieldTemplate to an array that contains it', () => {
        const fieldTemplate: IFieldTemplate = sampleWithRequiredData;
        const fieldTemplateCollection: IFieldTemplate[] = [
          {
            ...fieldTemplate,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addFieldTemplateToCollectionIfMissing(fieldTemplateCollection, fieldTemplate);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a FieldTemplate to an array that doesn't contain it", () => {
        const fieldTemplate: IFieldTemplate = sampleWithRequiredData;
        const fieldTemplateCollection: IFieldTemplate[] = [sampleWithPartialData];
        expectedResult = service.addFieldTemplateToCollectionIfMissing(fieldTemplateCollection, fieldTemplate);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(fieldTemplate);
      });

      it('should add only unique FieldTemplate to an array', () => {
        const fieldTemplateArray: IFieldTemplate[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const fieldTemplateCollection: IFieldTemplate[] = [sampleWithRequiredData];
        expectedResult = service.addFieldTemplateToCollectionIfMissing(fieldTemplateCollection, ...fieldTemplateArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const fieldTemplate: IFieldTemplate = sampleWithRequiredData;
        const fieldTemplate2: IFieldTemplate = sampleWithPartialData;
        expectedResult = service.addFieldTemplateToCollectionIfMissing([], fieldTemplate, fieldTemplate2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(fieldTemplate);
        expect(expectedResult).toContain(fieldTemplate2);
      });

      it('should accept null and undefined values', () => {
        const fieldTemplate: IFieldTemplate = sampleWithRequiredData;
        expectedResult = service.addFieldTemplateToCollectionIfMissing([], null, fieldTemplate, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(fieldTemplate);
      });

      it('should return initial array if no FieldTemplate is added', () => {
        const fieldTemplateCollection: IFieldTemplate[] = [sampleWithRequiredData];
        expectedResult = service.addFieldTemplateToCollectionIfMissing(fieldTemplateCollection, undefined, null);
        expect(expectedResult).toEqual(fieldTemplateCollection);
      });
    });

    describe('compareFieldTemplate', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareFieldTemplate(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 9115 };
        const entity2 = null;

        const compareResult1 = service.compareFieldTemplate(entity1, entity2);
        const compareResult2 = service.compareFieldTemplate(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 9115 };
        const entity2 = { id: 15210 };

        const compareResult1 = service.compareFieldTemplate(entity1, entity2);
        const compareResult2 = service.compareFieldTemplate(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 9115 };
        const entity2 = { id: 9115 };

        const compareResult1 = service.compareFieldTemplate(entity1, entity2);
        const compareResult2 = service.compareFieldTemplate(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
