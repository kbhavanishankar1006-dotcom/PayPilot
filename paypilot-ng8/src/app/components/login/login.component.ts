import { Component, ViewChild } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { RecaptchaComponent } from 'ng-recaptcha';
import { AuthService } from '../../services/auth.service';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css']
})
export class LoginComponent {

  @ViewChild(RecaptchaComponent, { static: false })
  recaptchaRef?: RecaptchaComponent;

  loginForm: FormGroup;
  hidePassword = true;
  isSubmitting = false;

  constructor(
    private fb: FormBuilder,
    private router: Router,
    private authService: AuthService
  ) {
    this.loginForm = this.fb.group({
      username: ['', Validators.required],
      password: ['', Validators.required],
      recaptcha: [null, Validators.required]
    });
  }

  onRecaptchaResolved(token: string | null): void {
    this.loginForm.patchValue({ recaptcha: token });
  }

  onRecaptchaExpired(): void {
    this.loginForm.patchValue({ recaptcha: null });
  }

  private resetRecaptcha(): void {
    this.loginForm.patchValue({ recaptcha: null });
    if (this.recaptchaRef) {
      this.recaptchaRef.reset();
    }
  }

  login() {
    if (this.loginForm.invalid) {
      this.loginForm.markAllAsTouched();
      if (!this.loginForm.value.recaptcha) {
        alert('Please verify that you are not a robot.');
      }
      return;
    }

    this.isSubmitting = true;
    const { recaptcha, ...credentials } = this.loginForm.value;

    // The captcha token is sent alongside credentials so the backend
    // can verify it server-side against Google's siteverify endpoint
    // before allowing the login attempt to proceed.
    this.authService.login({ ...credentials, recaptchaToken: recaptcha }).subscribe({
      next: (response) => {
        this.isSubmitting = false;
        this.authService.saveToken(response.token);
        alert('Login Successful');
        this.router.navigate(['/dashboard']);
      },
      error: () => {
        this.isSubmitting = false;
        this.resetRecaptcha();
        alert('Invalid Username or Password');
      }
    });
  }
}
