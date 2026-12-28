# FormFix

## Configuration

Passwords and keys are not stored in this repository. Add these to `local.properties`, which git ignores:

```properties
GEMINI_API_KEY=your Gemini API key
SMTP_EMAIL=Gmail address the app sends one-time codes from
SMTP_PASSWORD=app password for that Gmail address
```

These values are compiled into the app, so anyone with the APK can extract them. Don't publish a build that contains a real email password.
