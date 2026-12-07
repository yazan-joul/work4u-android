# Work4U

An Android job-search app. It was my high school final project in 2023 (grade: 100).

It is built in Java and XML. I learned Firebase on my own for it, using Authentication, Firestore and Storage.

| Welcome | Jobs | New job | Posts |
|---|---|---|---|
| <img src="docs/screenshots/welcome.jpg" width="200" alt="Welcome screen with sign in and sign up buttons"> | <img src="docs/screenshots/jobs.jpg" width="200" alt="List of jobs, one of them saved"> | <img src="docs/screenshots/create.jpg" width="200" alt="Form for creating a job"> | <img src="docs/screenshots/posts.jpg" width="200" alt="Feed of posts, one with a photo"> |

*Screenshots are from a 2023 recording of the app. Faces and other people's names are blurred.*

## Features

- Sign up with a profile photo, sign in and sign out
- Create and edit job listings
- Browse jobs, save them and apply
- See who applied to your job
- Share posts with photos

## How it works

| Part | Used for |
|---|---|
| Firebase Authentication | Email and password accounts |
| Cloud Firestore | The `Users`, `Jobs` and `Posts` collections |
| Cloud Storage | Uploaded photos |
| RecyclerView | The job, post and applicant lists |
| Picasso | Loading images |

The code is in [`app/src/main/java/com/example/myapplication`](app/src/main/java/com/example/myapplication).

## Running it

The Firebase configuration is not included, so you need your own Firebase project.

1. In the [Firebase console](https://console.firebase.google.com), create a project and add an Android app with the package name `com.example.myapplication`.
2. Download `google-services.json` and put it in the `app/` folder.
3. Enable email and password sign-in, Firestore and Storage. Storage requires the pay-as-you-go (Blaze) plan.
4. Write security rules for Firestore and Storage before using real data.
5. Open the project in Android Studio and run it on Android 9 or newer.

## Known limitations

- The profile can show "null" if you open it before your data has loaded.
- Some empty or missing values are not checked and can crash the app.
- The app relies on Firebase security rules to control access, and none are included here.
