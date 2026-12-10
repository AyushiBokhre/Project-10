import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';

import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { WelcomeComponent } from './welcome/welcome.component';
import { RoleComponent } from './role/role.component';
import { UserComponent } from './user/user.component';
import { CollegeComponent } from './college/college.component';
import { CourseComponent } from './course/course.component';
import { StudentComponent } from './student/student.component';
import { SubjectComponent } from './subject/subject.component';
import { MarksheetComponent } from './marksheet/marksheet.component';
import { TimetableComponent } from './timetable/timetable.component';
import { FacultyComponent } from './faculty/faculty.component';
import { FormsModule } from '@angular/forms';
import { HttpClientModule } from '@angular/common/http';
import { UserlistComponent } from './user/userlist.component';
import { RolelistComponent } from './role/rolelist.component';
import { StudentlistComponent } from './student/studentlist.component';
import { SubjectlistComponent } from './subject/subjectlist.component';
import { FacultylistComponent } from './faculty/facultylist.component';
import { CollegelistComponent } from './college/collegelist.component';
import { CourselistComponent } from './course/courselist.component';
import { MarksheetlistComponent } from './marksheet/marksheetlist.component';
import { TimetablelistComponent } from './timetable/timetalelist.component';
import { NavbarComponent } from './navbar/navbar.component';
import { FooterComponent } from './footer/footer.component';


@NgModule({
  declarations: [
    AppComponent,
    WelcomeComponent,
    RoleComponent,
    UserComponent,
    CollegeComponent,
    CourseComponent,
    StudentComponent,
    SubjectComponent,
    MarksheetComponent,
    TimetableComponent,
    FacultyComponent,
    UserlistComponent,
    RolelistComponent,
    StudentlistComponent,
    SubjectlistComponent,
    FacultylistComponent,
    CollegelistComponent,
    CourselistComponent,
    MarksheetlistComponent,
    TimetablelistComponent,
    NavbarComponent,
    FooterComponent
  ],
  imports: [
    BrowserModule,
    AppRoutingModule,
    FormsModule,
    HttpClientModule
  ],
  providers: [],
  bootstrap: [AppComponent]
})
export class AppModule { }
