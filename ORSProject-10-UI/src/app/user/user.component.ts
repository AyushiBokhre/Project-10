import { Component } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { ServiceLocatorService } from '../service-locator.service';
import { BaseCtl } from '../base.component';

@Component({
  selector: 'app-user',
  templateUrl: './user.component.html',
  styleUrls: ['./user.component.css']
})
export class UserComponent extends BaseCtl {

  constructor(public locator: ServiceLocatorService, route:ActivatedRoute) {
    super(locator.endpoints.USER, locator, route);
  }
  

// export class UserComponent {
//   form:any = {
//     data: {},
//     message: ''
//   }
//   constructor(private httpservice: HttpserviceService) { }

//   save() {
//     console.log('Save button clicked');
//     this.httpservice.post('http://localhost:8080/User/save', this.form.data, (response: any) => {
//       console.log('Response from server:', response);
//       this.form.message = response.result.message;
//     });
//   }

}
