
import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';

import { HTTP_INTERCEPTORS, HttpClient, HttpClientModule } from '@angular/common/http';

import { TranslateLoader, TranslateModule } from '@ngx-translate/core';
import { TranslateHttpLoader } from '@ngx-translate/http-loader';

import { AuthServiceService } from './auth-service.service';

// Components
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
import { LoginComponent } from './login/login.component';
import { SignupComponent } from './login/signup.component';
import { ForgetpasswordComponent } from './login/forgetpassword.component';
import { ChangepasswordComponent } from './user/changepassword.component';
import { MyprofileComponent } from './user/myprofile.component';


export function HttpLoaderFactory(http: HttpClient) {
  return new TranslateHttpLoader(http, './assets/i18n/', '.json');
}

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
    FooterComponent,
    LoginComponent,
    SignupComponent,
    ForgetpasswordComponent,
    ChangepasswordComponent,
    MyprofileComponent
  ],

  imports: [
    BrowserModule,
    CommonModule,
    AppRoutingModule,
    FormsModule,
    HttpClientModule,

    TranslateModule.forRoot({
      loader: {
        provide: TranslateLoader,
        useFactory: HttpLoaderFactory,
        deps: [HttpClient]
      }
    })
  ],

  providers: [
    {
      provide: HTTP_INTERCEPTORS,
      useClass: AuthServiceService,
      multi: true
    }
  ],

  bootstrap: [AppComponent]
})
export class AppModule { }
