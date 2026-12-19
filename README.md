# Android Versions App - RecyclerView & CardView Showcase

**Course:** Mobile App Development 1 (ITNM3315)  
**Instructor:** Eng. Ibrahim O. I. Kaware  
**Student Name:** Deema Al-Maqadma  
**Institution:** Al-Aqsa University  
**Repository:** `AndroidVersions`

---

## 📌 Project Overview
**AndroidVersions** is a Native Android application developed in **Java** demonstrating advanced list rendering using **RecyclerView**, custom **CardView** containers, and dynamic data manipulation. The app showcases 12 major Android dessert releases with interactive click listeners and sorting algorithms.

---

## 📱 App Showcase (Device Mockup)

<p align="center">
  <img src="mockup_android_versions.jpeg" width="450" alt="Android Versions Showcase Mockup" />
</p>

---

## 🚀 Key Implemented Features

### 1. Robust RecyclerView Architecture
- Implemented with a vertical `LinearLayoutManager`.
- Modular **Adapter & ViewHolder** pattern ensuring maximum memory recycling efficiency.
- Responsive item layouts engineered with a `CardView` root enclosing an internal `ConstraintLayout`.

### 2. Full Android Release Dataset
- Powered by an `AndroidVersion` OOP model.
- Contains 12 canonical releases: *Donut (1.6)* up to *Oreo (8.0 – 8.1)* with dedicated local asset logos.

### 3. Interactive Selection Handling
- Embedded click listeners trigger dynamic Toast notifications displaying selected version details (e.g., `"You selected: Lollipop (5.0 - 5.1.1)"`).

### 4. Advanced Tasks Accomplished
- **Alternating Row Palettes:** Dynamic modulus checks (`position % 2 == 0`) apply alternating background tints for enhanced visual readability.
- **Dynamic Collection Sorting:** Interactive sort controller toggling between alphabetical ordering (`A - Z`) and default chronological release sequence via `Collections.sort()`.
- **Dual Theme Support:** Fully adaptive color resources across Day and Night palettes.

---

## 🔗 Official Submission Links
* **🎥 Demonstration Video (Google Drive):**  
  [Click here to watch the Video Demo](https://drive.google.com/drive/folders/1yZx2kmST7v6avZRV8k6Jd45ESCmRaKbK?usp=drive_link)

---

## 🛠️ Environment & Tools
- **Language:** Java (JDK 17)
- **UI Toolkit:** RecyclerView, CardView, ConstraintLayout, MaterialComponents
- **Target Device:** Xiaomi Redmi Note 12 (Android 14/15)
