import { TestBed } from '@angular/core/testing';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideHttpClient } from '@angular/common/http';

import { IClaimTemplate } from '../claim-template.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../claim-template.test-samples';

import { ClaimTemplateService } from './claim-template.service';

const requireRestSample: IClaimTemplate = {
  ...sampleWithRequiredData,
};

describe('ClaimTemplate Service', () => {
  let service: ClaimTemplateService;
  let httpMock: HttpTestingController;
  let expectedResult: IClaimTemplate | IClaimTemplate[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(ClaimTemplateService);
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

    it('should create a ClaimTemplate', () => {
      const claimTemplate = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(claimTemplate).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a ClaimTemplate', () => {
      const claimTemplate = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(claimTemplate).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a ClaimTemplate', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of ClaimTemplate', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a ClaimTemplate', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addClaimTemplateToCollectionIfMissing', () => {
      it('should add a ClaimTemplate to an empty array', () => {
        const claimTemplate: IClaimTemplate = sampleWithRequiredData;
        expectedResult = service.addClaimTemplateToCollectionIfMissing([], claimTemplate);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(claimTemplate);
      });

      it('should not add a ClaimTemplate to an array that contains it', () => {
        const claimTemplate: IClaimTemplate = sampleWithRequiredData;
        const claimTemplateCollection: IClaimTemplate[] = [
          {
            ...claimTemplate,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addClaimTemplateToCollectionIfMissing(claimTemplateCollection, claimTemplate);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a ClaimTemplate to an array that doesn't contain it", () => {
        const claimTemplate: IClaimTemplate = sampleWithRequiredData;
        const claimTemplateCollection: IClaimTemplate[] = [sampleWithPartialData];
        expectedResult = service.addClaimTemplateToCollectionIfMissing(claimTemplateCollection, claimTemplate);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(claimTemplate);
      });

      it('should add only unique ClaimTemplate to an array', () => {
        const claimTemplateArray: IClaimTemplate[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const claimTemplateCollection: IClaimTemplate[] = [sampleWithRequiredData];
        expectedResult = service.addClaimTemplateToCollectionIfMissing(claimTemplateCollection, ...claimTemplateArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const claimTemplate: IClaimTemplate = sampleWithRequiredData;
        const claimTemplate2: IClaimTemplate = sampleWithPartialData;
        expectedResult = service.addClaimTemplateToCollectionIfMissing([], claimTemplate, claimTemplate2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(claimTemplate);
        expect(expectedResult).toContain(claimTemplate2);
      });

      it('should accept null and undefined values', () => {
        const claimTemplate: IClaimTemplate = sampleWithRequiredData;
        expectedResult = service.addClaimTemplateToCollectionIfMissing([], null, claimTemplate, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(claimTemplate);
      });

      it('should return initial array if no ClaimTemplate is added', () => {
        const claimTemplateCollection: IClaimTemplate[] = [sampleWithRequiredData];
        expectedResult = service.addClaimTemplateToCollectionIfMissing(claimTemplateCollection, undefined, null);
        expect(expectedResult).toEqual(claimTemplateCollection);
      });
    });

    describe('compareClaimTemplate', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareClaimTemplate(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 27213 };
        const entity2 = null;

        const compareResult1 = service.compareClaimTemplate(entity1, entity2);
        const compareResult2 = service.compareClaimTemplate(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 27213 };
        const entity2 = { id: 12390 };

        const compareResult1 = service.compareClaimTemplate(entity1, entity2);
        const compareResult2 = service.compareClaimTemplate(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 27213 };
        const entity2 = { id: 27213 };

        const compareResult1 = service.compareClaimTemplate(entity1, entity2);
        const compareResult2 = service.compareClaimTemplate(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
