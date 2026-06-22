# SafeShield – AI Powered Citizen Fraud Shield

![SafeShield Logo](https://via.placeholder.com/150/1565C0/FFFFFF?text=SafeShield)

SafeShield is an AI-powered, multi-channel Android application designed to protect citizens from sophisticated digital fraud, including Digital Arrest scams, fake UPI requests, and phishing links. Built for the ET Hackathon (PS 6: AI for Digital Public Safety).

## 🌟 Overview
Citizens are losing millions to organized cybercriminals employing psychological manipulation. SafeShield puts an AI cybersecurity expert in your pocket. By utilizing **Google ML Kit (OCR)** and **Gemini 2.5 Flash AI**, SafeShield can perform real-time risk assessments on suspicious texts, URLs, and screenshots of payment requests.

## ✨ Features
* 💬 **AI Fraud Assistant Chatbot:** A conversational interface providing 24/7 advisory on scam tactics.
* 📩 **Message & Link Analysis:** Paste suspicious SMS/WhatsApp messages or URLs to instantly receive a Scam Probability score and risk assessment.
* 📸 **Screenshot Analysis (OCR):** Upload screenshots of fake invoices or UPI requests. SafeShield extracts the text locally and analyzes it for fraud patterns.
* 🚨 **Fraud Reporting:** A streamlined module to report scammer details directly to a secure Cloud Firestore database.
* 🎨 **Material Design 3:** A premium, accessible, and trust-inspiring user interface built with modern Android standards.

## 🏗️ Architecture
SafeShield follows the **MVVM (Model-View-ViewModel)** architectural pattern.
1. **View:** Android XML Layouts bound using ViewBinding.
2. **ViewModel:** Manages UI state and handles Kotlin Coroutines for asynchronous operations.
3. **Repository/Data:** Integrates with Retrofit for the Gemini API and Firebase for data storage.

## 💻 Technologies Used
* **Frontend:** Kotlin, Android SDK, XML, Jetpack Navigation, Material Components.
* **AI & Machine Learning:** Gemini 2.5 Flash API (NLP), Google ML Kit Vision (On-device OCR).
* **Backend:** Firebase Authentication, Cloud Firestore.
* **Networking:** Retrofit2, OkHttp.

## 🚀 Installation & Setup
1. Clone the repository: `git clone https://github.com/yourusername/safeshield.git`
2. Open the project in **Android Studio Iguana** or later.
3. Sync Gradle files.
4. Add your `google-services.json` file to the `app/` directory for Firebase integration.
5. Add your Gemini API Key in `local.properties`: `GEMINI_API_KEY=your_key_here`
6. Build and run on an Android Emulator or physical device (API Level 24+).

## 📱 Screenshots
*(Add paths to your local screenshots here)*
- Dashboard View
- AI Assistant Chat View
- Screenshot Analysis Result
- Report Fraud Screen

## 🔮 Future Scope
* **Live Call Monitoring:** Real-time speech-to-text to detect coercive language during live phone calls.
* **Automated SMS Parsing:** Background scanning of incoming messages (with explicit user permission).
* **Vernacular Voice Support:** Expanding the AI assistant to support rural citizens via voice input in multiple Indian languages.
* **Law Enforcement Integration:** Automated routing of high-confidence fraud reports to national cyber-police portals.

---
**Developed for the ET Hackathon**
