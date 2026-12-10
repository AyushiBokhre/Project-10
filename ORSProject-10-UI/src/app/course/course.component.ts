import { Component } from '@angular/core';
import { HttpserviceService } from '../httpservice.service';
import { ActivatedRoute } from '@angular/router';
import { ServiceLocatorService } from '../service-locator.service';
import { BaseCtl } from '../base.component';

@Component({
  selector: 'app-course',
  templateUrl: './course.component.html',
  styleUrls: ['./course.component.css']
})
export class CourseComponent extends BaseCtl {
   constructor(public locator: ServiceLocatorService, route: ActivatedRoute) {
     super(locator.endpoints.COURSE, locator, route);
   }
  // form:any = {
  //   data: {},
  //   message: ''
  // }
  // constructor(private httpservice: HttpserviceService) { }

  // save() {
  //   console.log('Save button clicked');
  //   this.httpservice.post('http://localhost:8080/Course/save', this.form.data, (response: any) => {
  //     console.log('Response from server:', response);
  //     this.form.message = response.result.message;
  //   });
  // } 

}
