import { Component } from '@angular/core';
import { HttpserviceService } from '../httpservice.service';

@Component({
  selector: 'app-course',
  templateUrl: './course.component.html',
  styleUrls: ['./course.component.css']
})
export class CourseComponent {
  form:any = {
    data: {},
    message: ''
  }
  constructor(private httpservice: HttpserviceService) { }

  save() {
    console.log('Save button clicked');
    this.httpservice.post('http://localhost:8080/Course/save', this.form.data, (response: any) => {
      console.log('Response from server:', response);
      this.form.message = response.result.message;
    });
  } 

}
