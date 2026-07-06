import { Component, ViewChild } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { RecaptchaComponent } from 'ng-recaptcha';
import { AuthService } from '../../services/auth.service';

@Component({
  selector: 'app-register',
  templateUrl: './register.component.html',
  styleUrls: ['./register.component.css']
})
export class RegisterComponent {

  @ViewChild(RecaptchaComponent, { static: false })
  recaptchaRef?: RecaptchaComponent;

  registerForm: FormGroup;
  isSubmitting = false;

  constructor(
    private fb: FormBuilder,
    private authService: AuthService,
    private router: Router
  ) {
    this.registerForm = this.fb.group({
      fullName: ['', Validators.required],
      username: ['', Validators.required],
      email: ['', [Validators.required, Validators.email]],
      mobile: ['', [
        Validators.required,
        Validators.pattern('^[6-9][0-9]{9}$')
      ]],
      address: [''],
      password: ['', [
        Validators.required,
        Validators.minLength(6)
      ]],
      confirmPassword: ['', Validators.required],
      recaptcha: [null, Validators.required]
    });
  }

  onRecaptchaResolved(token: string | null): void {
    this.registerForm.patchValue({ recaptcha: token });
  }

  onRecaptchaExpired(): void {
    this.registerForm.patchValue({ recaptcha: null });
  }

  private resetRecaptcha(): void {
    this.registerForm.patchValue({ recaptcha: null });
    if (this.recaptchaRef) {
      this.recaptchaRef.reset();
    }
  }

  register() {
    if (this.registerForm.invalid) {
      this.registerForm.markAllAsTouched();
      if (!this.registerForm.value.recaptcha) {
        alert('Please verify that you are not a robot.');
      }
      return;
    }

    if (this.registerForm.value.password !== this.registerForm.value.confirmPassword) {
      alert('Passwords do not match');
      return;
    }

    this.isSubmitting = true;
    const { confirmPassword, recaptcha, ...userData } = this.registerForm.value;

    // Server must independently verify recaptchaToken via Google's
    // siteverify API before persisting the new account.
    this.authService.register({ ...userData, recaptchaToken: recaptcha }).subscribe({
      next: () => {
        this.isSubmitting = false;
        alert('Registration Successful');
        this.router.navigate(['/login']);
      },
      error: (err) => {
        this.isSubmitting = false;
        console.error('Registration error:', err);
        this.resetRecaptcha();
        alert('Registration Failed');
      }
    });
  }
}
