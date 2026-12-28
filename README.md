# FormFix

FormFix is an Android fitness app that watches you exercise through the camera, counts your repetitions, and tells you on screen and out loud how your form is doing.

It was a four-person capstone project at the University of Santo Tomas in 2024, titled *FormFix: A Web and Mobile-Based Exercise Monitoring and Form Corrector Application Using Image Detection*.

## What it does

- Recognizes push-ups, squats, lunges, sit-ups and jumping jacks, and counts each repetition.
- Shows a color and a percentage for how closely each repetition matches the reference poses.
- Shows a summary after the workout, with short feedback that is also read aloud.
- Has a weekly planner, workout reminders, a timer, a journal of past workouts and a BMI calculator.

## How the form check works

1. ML Kit finds the position of your joints in each camera frame. Its pose detection is built on BlazePose, the same model MediaPipe uses.
2. A classifier compares that pose with labeled samples of each exercise, stored in [`app/src/main/assets/pose`](app/src/main/assets/pose).
3. The results are smoothed over several frames, so one bad frame doesn't change the count.
4. A repetition counts once you move into the pose and back out of it.

The code for steps 2 to 4 is in [`posedetector/classification`](app/src/main/java/com/formfix/poseexercise/posedetector/classification).

## My part

I'm [Zyke Victoria](https://zrvictoria.com), the project manager and one of the developers. I worked on adapting the pose recognition, repetition counting and form estimation to our app, refined features, prepared the documentation, and deployed the app and its promotional website. My teammates are credited on the app's About screen.

## Built with

Kotlin, Java, CameraX, ML Kit pose detection, Firebase Authentication, Firebase Realtime Database and the Gemini API. We also used OpenCV during development to gather movement data. It isn't part of the app's code.

FormFix is built on [RepDetect](https://github.com/giaongo/RepDetect), an open-source workout app, and its pose classification code comes from Google's ML Kit sample. Both use the Apache License 2.0, and so does this repository. See [LICENSE.txt](LICENSE.txt).

## Configuration

Passwords and keys are not stored in this repository. Add these to `local.properties`, which git ignores:

```properties
GEMINI_API_KEY=your Gemini API key
SMTP_EMAIL=Gmail address the app sends one-time codes from
SMTP_PASSWORD=app password for that Gmail address
```

These values are compiled into the app, so anyone with the APK can extract them. Don't publish a build that contains a real email password.
