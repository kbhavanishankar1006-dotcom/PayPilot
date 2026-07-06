import { Component } from '@angular/core';

import { FormBuilder, FormGroup, Validators } from '@angular/forms';

import { NavbarComponent } from '../navbar/navbar.component';
 
@Component({

  selector: 'app-schedule-payment',
  templateUrl: './schedule-payment.component.html',

  styleUrls: ['./schedule-payment.component.css']

})

export class SchedulePaymentComponent {
 
  scheduleForm: FormGroup;
 
  bills = [

    'Electricity Bill',

    'Water Bill',

    'Internet Bill',

    'Gas Bill',

    'Mobile Bill'

  ];
 
  constructor(private fb: FormBuilder) {
 
    this.scheduleForm = this.fb.group({
 
      billName: ['', Validators.required],
 
      paymentDate: ['', Validators.required],
 
      paymentMethod: ['', Validators.required]
 
    });
 
  }
 
  schedulePayment() {
 
    if (this.scheduleForm.invalid) {
 
      this.scheduleForm.markAllAsTouched();
 
      return;
 
    }
 
    console.log(this.scheduleForm.value);
 
    alert("Payment Scheduled Successfully");
 
    this.scheduleForm.reset();
 
  }
 
}
 