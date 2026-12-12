import { Component } from '@angular/core';
import { HttpserviceService } from '../httpservice.service';
import { BaseCtl } from '../base.component';
import { ActivatedRoute } from '@angular/router';
import { ServiceLocatorService } from '../service-locator.service';

@Component({
  selector: 'app-student',
  templateUrl: './student.component.html',
  styleUrls: ['./student.component.css']
})
export class StudentComponent extends BaseCtl {
   constructor(public locator: ServiceLocatorService, route:ActivatedRoute) {
        super(locator.endpoints.STUDENT, locator, route);
      }
  // form:any={
  //   data:{},
  //   message:"",
  // }
  // constructor(private httpservice: HttpserviceService) { }

  // save() {
  //   console.log('Save button clicked');
  //   this.httpservice.post('http://localhost:8080/Student/save', this.form.data, (response: any) => {
  //     console.log('Response from server:', response);
  //     this.form.message = response.result.message;
  //   });
  // }


}
