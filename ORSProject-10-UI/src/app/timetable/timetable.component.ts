import { Component } from '@angular/core';
import { HttpserviceService } from '../httpservice.service';
@Component({
  selector: 'app-timetable',
  templateUrl: './timetable.component.html',
  styleUrls: ['./timetable.component.css']
})
export class TimetableComponent {
  form:any = {
    data: {},
    message: ''
  }
  constructor(private httpservice: HttpserviceService) { }

  save() {
    console.log('Save button clicked');
    this.httpservice.post('http://localhost:8080/TimeTable/save', this.form.data, (response: any) => {
      console.log('Response from server:', response);
      this.form.message = response.result.message;
    });
  }

}
