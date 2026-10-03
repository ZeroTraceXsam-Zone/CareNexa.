export type Role='ADMIN'|'DOCTOR'|'PATIENT'; export interface User{ id:string; name:string; email:string; role:Role; active:boolean; phone?:string; address?:string; }
export interface Doctor{id:string;name:string;email:string;specialization?:string;department?:string;experienceYears?:number;consultationFee?:number;biography?:string;qualifications?:string;profilePicture?:string;active:boolean}
export interface Appointment{id:string;patient:string;patientId:string;doctor:string;doctorId:string;date:string;startTime:string;endTime:string;status:string;reason:string;notes?:string}
