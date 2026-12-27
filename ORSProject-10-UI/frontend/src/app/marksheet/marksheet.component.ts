import { Component } from '@angular/core';
import { ServiceLocatorService } from '../service-locator.service';
import { ActivatedRoute } from '@angular/router';
import { BaseCtl } from '../base.component';

@Component({
  selector: 'app-marksheet',
  templateUrl: './marksheet.component.html',
  styleUrls: ['./marksheet.component.css']
})
export class MarksheetComponent extends BaseCtl {
   constructor(public locator: ServiceLocatorService, route:ActivatedRoute) {
     super(locator.endpoints.MARKSHEET , locator, route);
   }

   
  // form:any = {
  //   data: {},
  //   message: ''
  // }     

  // save() {
  //   console.log('Save button clicked');
  //   console.log('Form data:', this.form.data);
  //   this.form.message = "Marksheet saved successfully!";
  // }
}
