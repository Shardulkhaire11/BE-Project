# BE-Project

## Required environment variables

Set these before running the application:

```powershell
$env:GOOGLE_APPLICATION_CREDENTIALS="C:\path\to\firebase-service-account.json"
$env:FIREBASE_WEB_API_KEY="your-firebase-web-api-key"
$env:CLOUDINARY_CLOUD_NAME="your-cloud-name"
$env:CLOUDINARY_API_KEY="your-cloudinary-api-key"
$env:CLOUDINARY_API_SECRET="your-cloudinary-api-secret"
$env:RAZORPAY_KEY_ID="your-razorpay-key-id"
$env:RAZORPAY_KEY_SECRET="your-razorpay-key-secret"
$env:GROQ_API_KEY="your-groq-api-key"
```

Never add service-account JSON or API secrets to this repository.