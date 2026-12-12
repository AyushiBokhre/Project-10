import { Component } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { ServiceLocatorService } from '../service-locator.service';
import { BaseListCtl } from '../base-list.component';

@Component({
  selector: 'app-marksheetlist',
  templateUrl: './marksheetlist.component.html',
  styleUrls: ['./marksheetlist.component.css']
})
export class MarksheetlistComponent extends BaseListCtl { 
  // physicsMarks: number = 0;
  // chemistryMarks: number = 0;
  // mathematicsMarks: number = 0;
  // getTotalMarks(response: any): number {
  //   return response.physics + response.chemistry + response.mathematics;
  // }

  // getPercentage(response: any): number {
  //   const totalMarks = this.getTotalMarks(response );
  //   return (totalMarks / 300) * 100; // Assuming total marks is 300
  // }

  // getResult(response: any): string {
  //   const percentage = this.getPercentage(response);
  //   return percentage >= 40 ? 'Pass' : 'Fail'; // Assuming passing percentage is 40%
  // }
  

  constructor(locator: ServiceLocatorService, route: ActivatedRoute) {
    super(locator.endpoints.MARKSHEET, locator, route);
  }
  

}
