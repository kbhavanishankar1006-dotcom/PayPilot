# PayPilot (Angular 8)

This project was migrated from Angular 22 (standalone components) down to
**Angular 8** (NgModule-based, View Engine) and hardened with Google
reCAPTCHA v2 on Login and Register.

## What changed in this migration

- All components converted from `standalone: true` to classic
  `NgModule` declarations (`src/app/app.module.ts`).
- `provideRouter` / `provideHttpClient` (functional providers, Angular 14+)
  replaced with `RouterModule.forRoot()` and `HttpClientModule`.
- The functional `CanActivateFn` guard was rewritten as a class-based
  `AuthGuard implements CanActivate` (Angular 8 has no functional guards)
  and is now actually wired onto every protected route.
- Angular Universal / SSR (`server.ts`, `main.server.ts`) was removed —
  Angular 8 SSR uses a completely different `@nguniversal/express-engine`
  setup. Re-add that separately if you need SSR on v8.
- `TestBed.inject()` (Angular 9+) replaced with `TestBed.get()` in specs.
- `package.json`, `angular.json`, and `tsconfig*.json` rewritten to the
  Angular CLI 8 / TypeScript 3.5 / RxJS 6 / View Engine format.
- Added a global `AuthInterceptor` that attaches the JWT to outgoing
  requests and logs the user out on `401`.

## reCAPTCHA v2 integration

Uses [`ng-recaptcha`](https://github.com/DethAriel/ng-recaptcha) v6, which
supports Angular 6–8.

- Site key is read from `src/environments/environment(.prod).ts` →
  `recaptchaSiteKey`, registered globally via `RECAPTCHA_SETTINGS` in
  `app.module.ts`.
- `<re-captcha formControlName="recaptcha">` is added to both the Login
  and Register forms via `RecaptchaFormsModule`, so the widget behaves
  like any other reactive form control (required, resettable).
- On a failed login/registration, the widget is reset
  (`recaptchaRef.reset()`) so the user must re-verify before retrying —
  this prevents a stale/replayed token from being reused.
- The resolved token is sent to the backend as `recaptchaToken` alongside
  credentials.

### Required setup

1. Get a **v2 "I'm not a robot" checkbox** site key + secret key at
   https://www.google.com/recaptcha/admin
2. Put the site key in `src/environments/environment.ts` (dev) and inject
   the production key at build/deploy time — never commit the real
   production key to source control.
3. **Backend verification is mandatory.** The client-side widget only
   proves a human solved a challenge in the browser; it is not
   enforcement. Your Spring Boot `/api/auth/login` and `/api/auth/register`
   endpoints must independently POST the received `recaptchaToken` to
   `https://www.googleapis.com/recaptcha/api/siteverify` with your secret
   key and reject the request if `success` is `false` or the score/host
   don't match expectations. Without that server-side check, reCAPTCHA
   provides no real protection.

## Development server

```bash
npm install
ng serve
```

Open `http://localhost:4200/`.

## Build

```bash
ng build --prod
```

Artifacts are written to `dist/paypilot`.

## Tests

```bash
ng test
```
