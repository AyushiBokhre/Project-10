import { Component } from '@angular/core';
import { HttpserviceService } from '../httpservice.service';

@Component({
  selector: 'app-role',
  templateUrl: './role.component.html',
  styleUrls: ['./role.component.css']
})
export class RoleComponent {
  form: any = {
    data: {},
    message: "",
  }
  constructor(private httpservice: HttpserviceService) { }
  save() {
    console.log('Save button clicked');
    this.httpservice.post('http://localhost:8080/Role/save', this.form.data, (response: any) => {
      console.log('Response from server:', response);
      this.form.message = response.result.message;
  
    });
    
  }

}
