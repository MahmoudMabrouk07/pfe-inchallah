import { TestBed } from '@angular/core/testing';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideHttpClient } from '@angular/common/http';

import { IModelAI } from '../model-ai.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../model-ai.test-samples';

import { ModelAIService } from './model-ai.service';

const requireRestSample: IModelAI = {
  ...sampleWithRequiredData,
};

describe('ModelAI Service', () => {
  let service: ModelAIService;
  let httpMock: HttpTestingController;
  let expectedResult: IModelAI | IModelAI[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(ModelAIService);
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

    it('should create a ModelAI', () => {
      const modelAI = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(modelAI).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a ModelAI', () => {
      const modelAI = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(modelAI).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a ModelAI', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of ModelAI', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a ModelAI', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addModelAIToCollectionIfMissing', () => {
      it('should add a ModelAI to an empty array', () => {
        const modelAI: IModelAI = sampleWithRequiredData;
        expectedResult = service.addModelAIToCollectionIfMissing([], modelAI);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(modelAI);
      });

      it('should not add a ModelAI to an array that contains it', () => {
        const modelAI: IModelAI = sampleWithRequiredData;
        const modelAICollection: IModelAI[] = [
          {
            ...modelAI,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addModelAIToCollectionIfMissing(modelAICollection, modelAI);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a ModelAI to an array that doesn't contain it", () => {
        const modelAI: IModelAI = sampleWithRequiredData;
        const modelAICollection: IModelAI[] = [sampleWithPartialData];
        expectedResult = service.addModelAIToCollectionIfMissing(modelAICollection, modelAI);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(modelAI);
      });

      it('should add only unique ModelAI to an array', () => {
        const modelAIArray: IModelAI[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const modelAICollection: IModelAI[] = [sampleWithRequiredData];
        expectedResult = service.addModelAIToCollectionIfMissing(modelAICollection, ...modelAIArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const modelAI: IModelAI = sampleWithRequiredData;
        const modelAI2: IModelAI = sampleWithPartialData;
        expectedResult = service.addModelAIToCollectionIfMissing([], modelAI, modelAI2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(modelAI);
        expect(expectedResult).toContain(modelAI2);
      });

      it('should accept null and undefined values', () => {
        const modelAI: IModelAI = sampleWithRequiredData;
        expectedResult = service.addModelAIToCollectionIfMissing([], null, modelAI, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(modelAI);
      });

      it('should return initial array if no ModelAI is added', () => {
        const modelAICollection: IModelAI[] = [sampleWithRequiredData];
        expectedResult = service.addModelAIToCollectionIfMissing(modelAICollection, undefined, null);
        expect(expectedResult).toEqual(modelAICollection);
      });
    });

    describe('compareModelAI', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareModelAI(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 6418 };
        const entity2 = null;

        const compareResult1 = service.compareModelAI(entity1, entity2);
        const compareResult2 = service.compareModelAI(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 6418 };
        const entity2 = { id: 2494 };

        const compareResult1 = service.compareModelAI(entity1, entity2);
        const compareResult2 = service.compareModelAI(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 6418 };
        const entity2 = { id: 6418 };

        const compareResult1 = service.compareModelAI(entity1, entity2);
        const compareResult2 = service.compareModelAI(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
