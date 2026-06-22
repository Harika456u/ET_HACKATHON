# SafeShield 3-Minute Demo Narration Script

**[0:00 - 0:30] Introduction & Problem Statement**
*(Visual: Screen showing the SafeShield Splash Screen transitioning to the clean Dashboard.)*
"Hello Judges, we are excited to present SafeShield. Our problem statement focuses on AI for Digital Public Safety. Over the past year, millions of citizens have lost their savings to highly organized digital scams—like fake CBI arrests, deceptive payment requests, and sophisticated phishing. Currently, people have no real-time way to verify these threats. We built SafeShield to solve this. SafeShield puts a conversational, AI-powered security guard directly in the pockets of everyday citizens."

**[0:30 - 1:15] Screenshot Analysis (OCR + Gemini)**
*(Visual: Presenter taps 'Screenshot Analysis' and uploads an image of a fake UPI request.)*
"Let's look at a live scenario. Scammers often send fake UPI payment screenshots or invoices. Using our Screenshot Analysis feature, a user simply uploads an image. Watch what happens: Our app uses Google ML Kit to extract the text entirely on-device, protecting user privacy. It then sends this text to our Gemini AI engine. *[Points to screen]* Within two seconds, it flags this as a 'High Probability Payment Request Scam' and advises the user to halt the transaction immediately."

**[1:15 - 2:00] Conversational AI Fraud Assistant**
*(Visual: Presenter opens the 'AI Assistant' tab and types a message.)*
"But what if a citizen is currently on a live phone call with someone claiming to be the police, threatening a digital arrest? They can open our AI Fraud Assistant. It's a simple, ChatGPT-style interface. I'll type: *'Someone called saying my Aadhaar is blocked by customs and I need to pay a penalty.'* The Gemini AI instantly analyzes the psychological coercion in this query and responds: *'This is a known Digital Arrest scam. Real law enforcement will never ask for money over the phone. Hang up and do not transfer funds.'* It provides immediate, calming, and actionable advice."

**[2:00 - 2:30] Message & Link Checking**
*(Visual: Presenter quickly shows the Message Analysis and Link Checker screens.)*
"Users can also paste suspicious SMS messages or URLs directly into the app. For example, pasting an electricity bill phishing link instantly triggers a 'Danger' alert, using our AI backend to detect malicious URL patterns."

**[2:30 - 3:00] Fraud Reporting & Conclusion**
*(Visual: Presenter opens the 'Report Fraud' screen, fills out a quick form, and submits.)*
"Finally, once a user avoids a scam, they can seamlessly report the scammer's number and details. This data is pushed in real-time to our Firebase Cloud Firestore, creating a crowdsourced database that can be integrated directly with national cyber-police portals. 

SafeShield is fast, native, and uses state-of-the-art AI to protect the vulnerable. Thank you, and we are ready for your questions."
