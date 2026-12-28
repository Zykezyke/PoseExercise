# FormFix

FormFix is an Android fitness app that watches you exercise through the camera, counts your repetitions, and tells you on screen and out loud how your form is doing.

It was a four-person capstone project at the University of Santo Tomas in 2024, titled *FormFix: A Web and Mobile-Based Exercise Monitoring and Form Corrector Application Using Image Detection*.

## What it does

- Recognizes push-ups, squats, lunges, sit-ups and jumping jacks, and counts each repetition.
- Shows a color and a percentage as a guide to your form on each repetition.
- Shows a summary after the workout, with short feedback that is also read aloud.
- Has a weekly planner, workout reminders, a timer, a journal of past workouts and a BMI calculator.

## How the form check works

1. ML Kit finds the position of your joints in each camera frame. Its pose detection is built on BlazePose, the same model MediaPipe uses.
2. A classifier compares that pose with labeled samples of each exercise, stored in [`app/src/main/assets/pose`](app/src/main/assets/pose).
3. The results are smoothed over several frames, so one bad frame doesn't change the count.
4. A repetition counts once you move into the pose and back out of it.

The code for steps 2 to 4 is in [`posedetector/classification`](app/src/main/java/com/formfix/poseexercise/posedetector/classification).

## Built on RepDetect

FormFix started from [RepDetect](https://github.com/giaongo/RepDetect), an open-source workout app by Chi Nguyen, Giao Ngo, Suraj Rana Bhat and Shilpa Singh Yadav. The base of the camera workout screen, the pose matching and repetition counting method, and most of the pose samples come from there. RepDetect's pose matching is in turn based on Google's ML Kit sample.

Our team changed and added:

- Reworked pose recognition. It compares you only with the exercises in your plan and a neutral standing pose, where RepDetect also always checks squats, lunges and yoga poses.
- Jumping jacks, with their own pose samples.
- A form percentage on every repetition. RepDetect shows one only for yoga poses.
- Written and spoken feedback after a workout.
- Accounts, and workouts saved online with Firebase instead of only on the phone.
- The weekly planner, reminders, timer, journal and BMI calculator.

RepDetect and Google's sample use the Apache License 2.0, and so does this repository. See [LICENSE.txt](LICENSE.txt).

## My part

I'm [Zyke Victoria](https://zrvictoria.com), the project manager and one of the developers. I reworked the pose recognition for our exercises and added the form percentage to every repetition. I also refined features, prepared the documentation, and deployed the app and its promotional website. My teammates are credited on the app's About screen.

## Built with

Kotlin, Java, CameraX, ML Kit pose detection, Firebase Authentication, Firebase Realtime Database and the Gemini API. We also used OpenCV during development to gather movement data. It isn't part of the app's code.

## Configuration

Passwords and keys are not stored in this repository. Add these to `local.properties`, which git ignores:

```properties
GEMINI_API_KEY=your Gemini API key
SMTP_EMAIL=Gmail address the app sends one-time codes from
SMTP_PASSWORD=app password for that Gmail address
```

These values are compiled into the app, so anyone with the APK can extract them. Don't publish a build that contains a real email password.
