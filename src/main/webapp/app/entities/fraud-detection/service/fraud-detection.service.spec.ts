import { TestBed } from '@angular/core/testing';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideHttpClient } from '@angular/common/http';

import { IFraudDetection } from '../fraud-detection.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../fraud-detection.test-samples';

import { FraudDetectionService, RestFraudDetection } from './fraud-detection.service';

const requireRestSample: RestFraudDetection = {
  ...sampleWithRequiredData,
  detectionDate: sampleWithRequiredData.detectionDate?.toJSON(),
};

describe('FraudDetection Service', () => {
  let service: FraudDetectionService;
  let httpMock: HttpTestingController;
  let expectedResult: IFraudDetection | IFraudDetection[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(FraudDetectionService);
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

    it('should create a FraudDetection', () => {
      const fraudDetection = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(fraudDetection).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a FraudDetection', () => {
      const fraudDetection = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(fraudDetection).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a FraudDetection', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of FraudDetection', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a FraudDetection', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addFraudDetectionToCollectionIfMissing', () => {
      it('should add a FraudDetection to an empty array', () => {
        const fraudDetection: IFraudDetection = sampleWithRequiredData;
        expectedResult = service.addFraudDetectionToCollectionIfMissing([], fraudDetection);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(fraudDetection);
      });

      it('should not add a FraudDetection to an array that contains it', () => {
        const fraudDetection: IFraudDetection = sampleWithRequiredData;
        const fraudDetectionCollection: IFraudDetection[] = [
          {
            ...fraudDetection,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addFraudDetectionToCollectionIfMissing(fraudDetectionCollection, fraudDetection);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a FraudDetection to an array that doesn't contain it", () => {
        const fraudDetection: IFraudDetection = sampleWithRequiredData;
        const fraudDetectionCollection: IFraudDetection[] = [sampleWithPartialData];
        expectedResult = service.addFraudDetectionToCollectionIfMissing(fraudDetectionCollection, fraudDetection);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(fraudDetection);
      });

      it('should add only unique FraudDetection to an array', () => {
        const fraudDetectionArray: IFraudDetection[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const fraudDetectionCollection: IFraudDetection[] = [sampleWithRequiredData];
        expectedResult = service.addFraudDetectionToCollectionIfMissing(fraudDetectionCollection, ...fraudDetectionArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const fraudDetection: IFraudDetection = sampleWithRequiredData;
        const fraudDetection2: IFraudDetection = sampleWithPartialData;
        expectedResult = service.addFraudDetectionToCollectionIfMissing([], fraudDetection, fraudDetection2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(fraudDetection);
        expect(expectedResult).toContain(fraudDetection2);
      });

      it('should accept null and undefined values', () => {
        const fraudDetection: IFraudDetection = sampleWithRequiredData;
        expectedResult = service.addFraudDetectionToCollectionIfMissing([], null, fraudDetection, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(fraudDetection);
      });

      it('should return initial array if no FraudDetection is added', () => {
        const fraudDetectionCollection: IFraudDetection[] = [sampleWithRequiredData];
        expectedResult = service.addFraudDetectionToCollectionIfMissing(fraudDetectionCollection, undefined, null);
        expect(expectedResult).toEqual(fraudDetectionCollection);
      });
    });

    describe('compareFraudDetection', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareFraudDetection(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 14195 };
        const entity2 = null;

        const compareResult1 = service.compareFraudDetection(entity1, entity2);
        const compareResult2 = service.compareFraudDetection(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 14195 };
        const entity2 = { id: 17926 };

        const compareResult1 = service.compareFraudDetection(entity1, entity2);
        const compareResult2 = service.compareFraudDetection(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 14195 };
        const entity2 = { id: 14195 };

        const compareResult1 = service.compareFraudDetection(entity1, entity2);
        const compareResult2 = service.compareFraudDetection(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
