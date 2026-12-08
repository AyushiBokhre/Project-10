import { Component } from '@angular/core';
import { HttpserviceService } from '../httpservice.service';

@Component({
  selector: 'app-subject',
  templateUrl: './subject.component.html',
  styleUrls: ['./subject.component.css']
})
export class SubjectComponent {
  form:any = {
    data: {},
    message: ''
  }
  constructor(private httpservice: HttpserviceService) { }

  save() {
    console.log('Save button clicked');
    this.httpservice.post('http://localhost:8080/Subject/save', this.form.data, (response: any) => {
      console.log('Response from server:', response);
      this.form.message = response.result.message;
    }); 

  } 

}
