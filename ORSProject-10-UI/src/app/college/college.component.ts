import { Component } from '@angular/core';
import { HttpserviceService } from '../httpservice.service';

@Component({
  selector: 'app-college',
  templateUrl: './college.component.html',
  styleUrls: ['./college.component.css']
})
export class CollegeComponent {
  form:any={
    data:{},
    message:"",
  }
  constructor(private httpservice:HttpserviceService){}
  save() {
    console.log('Save button clicked');
    this.httpservice.post('http://localhost:8080/College/save', this.form.data, (response: any) => {
      console.log('Response from server:', response);
      this.form.message = response.result.message;
    });
  }

}
