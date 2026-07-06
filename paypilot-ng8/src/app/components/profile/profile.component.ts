import { Component } from '@angular/core';

import { FormBuilder, FormGroup, Validators } from '@angular/forms';

import { NavbarComponent } from '../navbar/navbar.component';
 
@Component({

  selector: 'app-profile',
  templateUrl: './profile.component.html',

  styleUrls: ['./profile.component.css']

})

export class ProfileComponent {
 
  profileForm: FormGroup;
 
  constructor(private fb: FormBuilder) {
 
    this.profileForm = this.fb.group({
 
      fullName: ['Srikanth', Validators.required],
 
      email: ['srikanth@gmail.com', [Validators.required, Validators.email]],
 
      mobile: ['9876543210', Validators.required],
 
      address: ['Vijayawada', Validators.required]
 
    });
 
  }
 
  updateProfile() {
 
    if (this.profileForm.invalid) {
 
      this.profileForm.markAllAsTouched();
 
      return;
 
    }
 
    console.log(this.profileForm.value);
 
    alert("Profile Updated Successfully");
 
  }
 
}
 