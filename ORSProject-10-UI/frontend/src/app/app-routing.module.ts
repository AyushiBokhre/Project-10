import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { WelcomeComponent } from './welcome/welcome.component';
import { UserComponent } from './user/user.component';
import { RoleComponent } from './role/role.component';
import { CollegeComponent } from './college/college.component';
import { CourseComponent } from './course/course.component';
import { SubjectComponent } from './subject/subject.component';
import { StudentComponent } from './student/student.component';
import { TimetableComponent } from './timetable/timetable.component';
import { FacultyComponent } from './faculty/faculty.component';
import { MarksheetComponent } from './marksheet/marksheet.component';
import { UserlistComponent } from './user/userlist.component';
import { RolelistComponent } from './role/rolelist.component';
import { CollegelistComponent } from './college/collegelist.component';
import { StudentlistComponent } from './student/studentlist.component';
import { SubjectlistComponent } from './subject/subjectlist.component';
import { CourselistComponent } from './course/courselist.component';
import { MarksheetlistComponent } from './marksheet/marksheetlist.component';
import { FacultylistComponent } from './faculty/facultylist.component';
import { TimetablelistComponent } from './timetable/timetalelist.component';
import { LoginComponent } from './login/login.component';
import { SignupComponent } from './login/signup.component';
import { ForgetpasswordComponent } from './login/forgetpassword.component';
import { ChangepasswordComponent } from './user/changepassword.component';
import { MyprofileComponent } from './user/myprofile.component';

const routes: Routes = [
  {
    path: '',
    redirectTo: '/welcome',
    pathMatch: 'full'
  },
  {
    path: 'welcome',
    component: WelcomeComponent
  },
  {
    path: 'login',
    component: LoginComponent
  },
  {
    path: 'signup',
    component: SignupComponent
  },
  {
    path: 'forgetpassword',
    component: ForgetpasswordComponent
  },
  {
    path: 'changePassword',
    component: ChangepasswordComponent
  },
   {
    path: 'myprofile/:id',
    component: MyprofileComponent
  },
  {
    path: 'logout',
    component: LoginComponent
  },
  {
    path: 'role',
    component: RoleComponent
  },
  {
    path: 'user',
    component: UserComponent
  },
  {
    path: 'college',
    component: CollegeComponent
  },
  {
    path: 'student',
    component: StudentComponent
  },
  {
    path: 'marksheet',
    component: MarksheetComponent
  },
  {
    path: 'course',
    component: CourseComponent
  },
  {
    path: 'subject',
    component: SubjectComponent
  },
  {
    path: 'timetable',
    component: TimetableComponent
  },
  {
    path: 'faculty',
    component: FacultyComponent
  },
  {
    path: 'role/:id',
    component: RoleComponent
  },
  {
    path: 'user/:id',
    component: UserComponent
  },
  {
    path: 'college/:id',
    component: CollegeComponent
  },
  {
    path: 'student/:id',
    component: StudentComponent
  },
  {
    path: 'marksheet/:id',
    component: MarksheetComponent
  },
  {
    path: 'course/:id',
    component: CourseComponent
  },
  {
    path: 'subject/:id',
    component: SubjectComponent
  },
  {
    path: 'timetable/:id',
    component: TimetableComponent
  },
  {
    path: 'faculty/:id',
    component: FacultyComponent
  },

  {
    path: 'userList',
    component: UserlistComponent
  },
  {
    path: 'roleList',
    component: RolelistComponent
  },
  {
    path: 'collegeList',
    component: CollegelistComponent
  },
  {
    path: 'studentList',
    component: StudentlistComponent
  },
  {
    path: 'subjectList',
    component: SubjectlistComponent
  },
  {
    path: 'courseList',
    component: CourselistComponent
  },
  {
    path: 'marksheetList',
    component: MarksheetlistComponent
  },
  {
    path: 'facultyList',
    component: FacultylistComponent
  },
  {
    path: 'timetableList',
    component: TimetablelistComponent
  }];

@NgModule({
  imports: [RouterModule.forRoot(routes,{ useHash: true })],
  exports: [RouterModule]
})
export class AppRoutingModule { }
