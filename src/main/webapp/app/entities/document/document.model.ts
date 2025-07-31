import dayjs from 'dayjs/esm';
import { IClaim } from 'app/entities/claim/claim.model';

export interface IDocument {
  id: number;
  fileName?: string | null;
  type?: string | null;
  link?: string | null;
  dateUpload?: dayjs.Dayjs | null;
  uploadedBy?: string | null;
  claim?: Pick<IClaim, 'id'> | null;
}

export type NewDocument = Omit<IDocument, 'id'> & { id: null };
