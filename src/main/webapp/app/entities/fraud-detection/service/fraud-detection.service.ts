import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable, map } from 'rxjs';

import dayjs from 'dayjs/esm';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IFraudDetection, NewFraudDetection } from '../fraud-detection.model';

export type PartialUpdateFraudDetection = Partial<IFraudDetection> & Pick<IFraudDetection, 'id'>;

type RestOf<T extends IFraudDetection | NewFraudDetection> = Omit<T, 'detectionDate'> & {
  detectionDate?: string | null;
};

export type RestFraudDetection = RestOf<IFraudDetection>;

export type NewRestFraudDetection = RestOf<NewFraudDetection>;

export type PartialUpdateRestFraudDetection = RestOf<PartialUpdateFraudDetection>;

export type EntityResponseType = HttpResponse<IFraudDetection>;
export type EntityArrayResponseType = HttpResponse<IFraudDetection[]>;

@Injectable({ providedIn: 'root' })
export class FraudDetectionService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/fraud-detections');

  create(fraudDetection: NewFraudDetection): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(fraudDetection);
    return this.http
      .post<RestFraudDetection>(this.resourceUrl, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(fraudDetection: IFraudDetection): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(fraudDetection);
    return this.http
      .put<RestFraudDetection>(`${this.resourceUrl}/${this.getFraudDetectionIdentifier(fraudDetection)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(fraudDetection: PartialUpdateFraudDetection): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(fraudDetection);
    return this.http
      .patch<RestFraudDetection>(`${this.resourceUrl}/${this.getFraudDetectionIdentifier(fraudDetection)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http
      .get<RestFraudDetection>(`${this.resourceUrl}/${id}`, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http
      .get<RestFraudDetection[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => this.convertResponseArrayFromServer(res)));
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getFraudDetectionIdentifier(fraudDetection: Pick<IFraudDetection, 'id'>): number {
    return fraudDetection.id;
  }

  compareFraudDetection(o1: Pick<IFraudDetection, 'id'> | null, o2: Pick<IFraudDetection, 'id'> | null): boolean {
    return o1 && o2 ? this.getFraudDetectionIdentifier(o1) === this.getFraudDetectionIdentifier(o2) : o1 === o2;
  }

  addFraudDetectionToCollectionIfMissing<Type extends Pick<IFraudDetection, 'id'>>(
    fraudDetectionCollection: Type[],
    ...fraudDetectionsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const fraudDetections: Type[] = fraudDetectionsToCheck.filter(isPresent);
    if (fraudDetections.length > 0) {
      const fraudDetectionCollectionIdentifiers = fraudDetectionCollection.map(fraudDetectionItem =>
        this.getFraudDetectionIdentifier(fraudDetectionItem),
      );
      const fraudDetectionsToAdd = fraudDetections.filter(fraudDetectionItem => {
        const fraudDetectionIdentifier = this.getFraudDetectionIdentifier(fraudDetectionItem);
        if (fraudDetectionCollectionIdentifiers.includes(fraudDetectionIdentifier)) {
          return false;
        }
        fraudDetectionCollectionIdentifiers.push(fraudDetectionIdentifier);
        return true;
      });
      return [...fraudDetectionsToAdd, ...fraudDetectionCollection];
    }
    return fraudDetectionCollection;
  }

  protected convertDateFromClient<T extends IFraudDetection | NewFraudDetection | PartialUpdateFraudDetection>(
    fraudDetection: T,
  ): RestOf<T> {
    return {
      ...fraudDetection,
      detectionDate: fraudDetection.detectionDate?.toJSON() ?? null,
    };
  }

  protected convertDateFromServer(restFraudDetection: RestFraudDetection): IFraudDetection {
    return {
      ...restFraudDetection,
      detectionDate: restFraudDetection.detectionDate ? dayjs(restFraudDetection.detectionDate) : undefined,
    };
  }

  protected convertResponseFromServer(res: HttpResponse<RestFraudDetection>): HttpResponse<IFraudDetection> {
    return res.clone({
      body: res.body ? this.convertDateFromServer(res.body) : null,
    });
  }

  protected convertResponseArrayFromServer(res: HttpResponse<RestFraudDetection[]>): HttpResponse<IFraudDetection[]> {
    return res.clone({
      body: res.body ? res.body.map(item => this.convertDateFromServer(item)) : null,
    });
  }
}
