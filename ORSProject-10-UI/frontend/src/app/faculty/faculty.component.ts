import { Component } from '@angular/core';
import { HttpserviceService } from '../httpservice.service';
import { ActivatedRoute } from '@angular/router';
import { ServiceLocatorService } from '../service-locator.service';
import { BaseCtl } from '../base.component';

@Component({
  selector: 'app-faculty',
  templateUrl: './faculty.component.html',
  styleUrls: ['./faculty.component.css']
})
export class FacultyComponent extends BaseCtl {
   constructor(public locator: ServiceLocatorService, route:ActivatedRoute) {
     super(locator.endpoints.FACULTY , locator, route);
   }
  // form:any = {
  //   data: {},
  //   message: ''
  // }
  // constructor(private httpservice: HttpserviceService) { }

  // save() {
  //   console.log('Save button clicked');
  //   this.httpservice.post('http://localhost:8080/Faculty/save', this.form.data, (response: any) => {
  //     console.log('Response from server:', response);
  //     this.form.message = response.result.message;
  //   });
  // }

}
