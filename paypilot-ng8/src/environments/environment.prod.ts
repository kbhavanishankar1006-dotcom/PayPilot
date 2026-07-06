export const environment = {
  production: true,
  apiUrl: 'https://api.paypilot.example.com/api',
  // TODO: set the real production reCAPTCHA site key (from Google admin console)
  // Inject at build/deploy time (e.g. via CI secret + file replacement), never commit the real key.
  // If you see this placeholder at runtime, reCAPTCHA will not work.
  // Replace it with your real production site key (CI/file replacement).
  recaptchaSiteKey: 'REPLACE_WITH_PRODUCTION_RECAPTCHA_SITE_KEY'
};
