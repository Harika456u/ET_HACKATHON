# Project Synopsis: SafeShield

**Project Title:** SafeShield – AI Powered Citizen Fraud Shield
**Hackathon Problem Statement:** PS 6 – AI for Digital Public Safety
**Focus Area:** Citizen Fraud Shield (Multi-channel)

## 1. Introduction
SafeShield is a mobile application prototype developed to combat the escalating threat of digital fraud, specifically targeting sophisticated social engineering attacks like "Digital Arrests," KYC phishing, and fraudulent payment requests. By providing a conversational, real-time risk assessment tool, SafeShield empowers citizens to make informed decisions before executing financial transactions or complying with coercive demands.

## 2. Core Problem Addressed
Cybercriminals constantly evolve their tactics to bypass traditional security filters (like static SMS blocklists). When a citizen receives a threatening message from an unknown number claiming to be law enforcement, panic often overrides logic. Existing solutions do not offer contextual, real-time advice tailored to the specific scam narrative.

## 3. Proposed Solution
SafeShield leverages the reasoning capabilities of Large Language Models (Gemini 2.5 Flash) and On-Device Optical Character Recognition (Google ML Kit). It allows users to:
1.  **Chat** with an AI assistant about suspicious calls or scenarios.
2.  **Upload** screenshots of fake invoices or UPI requests for automated text extraction and risk scoring.
3.  **Analyze** pasted text messages or URLs for malicious intent.
4.  **Report** scammers directly to a centralized cloud database.

## 4. Methodology & Architecture
The prototype is built natively for Android using Kotlin and the MVVM architecture to ensure performance and a premium user experience (Material Design 3). It employs Firebase Authentication and Cloud Firestore for robust, scalable backend operations. The AI analysis pipeline is optimized for speed, delivering scam probability scores and actionable advice within seconds.

## 5. Social Impact
By democratizing access to enterprise-grade cyber threat intelligence via a simple chat interface, SafeShield protects the most vulnerable demographics (e.g., the elderly, rural populations) from devastating financial losses. It transitions digital security from a reactive process to a proactive, educational, and protective shield.
