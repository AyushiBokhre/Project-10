import { Component } from '@angular/core';

@Component({
  selector: 'app-marksheet',
  templateUrl: './marksheet.component.html',
  styleUrls: ['./marksheet.component.css']
})
export class MarksheetComponent {
  form:any = {
    data: {},
    message: ''
  }     

  save() {
    console.log('Save button clicked');
    console.log('Form data:', this.form.data);
    this.form.message = "Marksheet saved successfully!";
  }
}
