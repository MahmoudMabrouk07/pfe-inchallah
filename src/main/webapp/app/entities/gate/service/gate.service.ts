import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IGate, NewGate } from '../gate.model';

export type PartialUpdateGate = Partial<IGate> & Pick<IGate, 'id'>;

export type EntityResponseType = HttpResponse<IGate>;
export type EntityArrayResponseType = HttpResponse<IGate[]>;

@Injectable({ providedIn: 'root' })
export class GateService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/gates');

  create(gate: NewGate): Observable<EntityResponseType> {
    return this.http.post<IGate>(this.resourceUrl, gate, { observe: 'response' });
  }

  update(gate: IGate): Observable<EntityResponseType> {
    return this.http.put<IGate>(`${this.resourceUrl}/${this.getGateIdentifier(gate)}`, gate, { observe: 'response' });
  }

  partialUpdate(gate: PartialUpdateGate): Observable<EntityResponseType> {
    return this.http.patch<IGate>(`${this.resourceUrl}/${this.getGateIdentifier(gate)}`, gate, { observe: 'response' });
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<IGate>(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<IGate[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getGateIdentifier(gate: Pick<IGate, 'id'>): number {
    return gate.id;
  }

  compareGate(o1: Pick<IGate, 'id'> | null, o2: Pick<IGate, 'id'> | null): boolean {
    return o1 && o2 ? this.getGateIdentifier(o1) === this.getGateIdentifier(o2) : o1 === o2;
  }

  addGateToCollectionIfMissing<Type extends Pick<IGate, 'id'>>(
    gateCollection: Type[],
    ...gatesToCheck: (Type | null | undefined)[]
  ): Type[] {
    const gates: Type[] = gatesToCheck.filter(isPresent);
    if (gates.length > 0) {
      const gateCollectionIdentifiers = gateCollection.map(gateItem => this.getGateIdentifier(gateItem));
      const gatesToAdd = gates.filter(gateItem => {
        const gateIdentifier = this.getGateIdentifier(gateItem);
        if (gateCollectionIdentifiers.includes(gateIdentifier)) {
          return false;
        }
        gateCollectionIdentifiers.push(gateIdentifier);
        return true;
      });
      return [...gatesToAdd, ...gateCollection];
    }
    return gateCollection;
  }
}
