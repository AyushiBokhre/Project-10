import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';

@Injectable({
  providedIn: 'root'
})
export class HttpserviceService {

  constructor(private http: HttpClient) { }

  post(endpoint: string, data: any ,callback:any) {
    return this.http.post(endpoint, data).subscribe((response: any) => {
      callback(response);
    });
  } 
}



