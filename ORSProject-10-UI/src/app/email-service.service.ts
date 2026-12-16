
import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';

@Injectable({
  providedIn: 'root'
})
export class EmailService {

  private baseUrl = 'http://localhost:8080/Email';

  constructor(private http: HttpClient) { }

  sendEmail(to: string) {

    const params = new HttpParams().set('to', to);

    return this.http.post(
      this.baseUrl + '/send',
      null,
      { params: params, responseType: 'text' }
    );
  }
}
