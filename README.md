# Android Versions App - Advanced RecyclerView Showcase

**Course:** Mobile App Development 1 (ITNM3315)  
**Instructor:** Eng. Ibrahim O. I. Kaware  
**Student Name:** Deema Al-Maqadma  
**Institution:** Al-Aqsa University  
**Repository Name:** `AndroidVersions`

---

## 📌 Project Overview
**AndroidVersions** is a modern, high-performance Native Android application developed in **Java**. It showcases the 12 canonical dessert releases of the Android Operating System (from *Donut 1.6* to *Oreo 8.1*) using an optimized **RecyclerView** architecture, responsive **CardView** containers, dynamic collection sorting algorithms, and full **Day/Night** adaptive theming.

---

## 📱 Visual Showcase & Previews

### ☀️ Light Mode vs 🌙 Dark Mode
| Light Theme (Alternating Rows) | Dark Theme (Alternating Rows) |
| :---: | :---: |
| <img src="Deema_AlMaqadma_Screenshot_Light.jpeg" width="320" alt="Light Mode" /> | <img src="Deema_AlMaqadma_Screenshot_Dark.png" width="320" alt="Dark Mode" /> |

### 🔄 Responsive Orientation & Dynamic Sorting
| Landscape Orientation (Auto-Adapted) | Alphabetical Sorting (A - Z) + Toast Feedback |
| :---: | :---: |
| <img src="Deema_AlMaqadma_Screenshot_Landscape.png" width="480" alt="Landscape Orientation" /> | <img src="Deema_AlMaqadma_Screenshot_Sorted.jpeg" width="320" alt="Sorted List" /> |

---

## 🌟 Implemented Features & Advanced Tasks (All Criteria Met)

### 1. Robust RecyclerView Architecture (Core)
- Built with a vertical `LinearLayoutManager` ensuring smooth 60fps scrolling and optimal view recycling.
- Custom **Adapter & ViewHolder Pattern** implementation strictly decoupling view creation (`onCreateViewHolder`) from data binding (`onBindViewHolder`).

### 2. Responsive CardView Item Layout (Core)
- Each item is enclosed within an elevated `CardView` (`cardCornerRadius="12dp"`, `cardElevation="3dp"`).
- Internal layout is structured using **`ConstraintLayout`** to ensure full responsiveness across multiple screen densities and orientations without clipping text or logos.

### 3. Canonical 12 Android Releases Dataset (Core)
- Encapsulated via an OOP `AndroidVersion` data model.
- Contains all 12 specified version releases with high-quality local vector/raster assets:
  * *Donut (1.6)*, *Éclair (2.0–2.1)*, *Froyo (2.2–2.2.3)*, *Gingerbread (2.3–2.3.7)*, *Honeycomb (3.0–3.2.6)*, *Ice Cream Sandwich (4.0–4.0.4)*, *Jelly Bean (4.1–4.3.1)*, *KitKat (4.4–4.4.4)*, *Lollipop (5.0–5.1.1)*, *Marshmallow (6.0–6.0.1)*, *Nougat (7.0–7.1.2)*, *Oreo (8.0–8.1)*.

### 4. Interactive Click Listener & Toast Feedback (Core)
- Tapping any card item triggers an instant, informative Toast message displaying the specific code name and version range:  
  *Example:* `You selected: Lollipop (5.0 - 5.1.1)`

### 5. 🎯 Advanced Task 1: Alternating Row Colors
- Enhanced visual ergonomics and readability by dynamically computing card background tints using modulus indexing (`position % 2 == 0`):
  - **Light Mode:** Alternates between crisp white (`#FFFFFF`) and gentle mint-green (`#E8F5E9`).
  - **Dark Mode:** Alternates between deep slate (`#1E1E1E`) and dark emerald tint (`#1B2E24`).

### 6. 🎯 Advanced Task 2: Two-Way Toggle Sorting Engine
- Interactive header button enabling dynamic dataset rearrangement via `Collections.sort()`:
  - **State A (Alphabetical):** Sorts releases by code name ascending (`A - Z`).
  - **State B (Chronological):** Reverts the list back to the historical release order (`1.6 -> 8.1`).
  - Seamlessly updates the viewport using `adapter.updateData()`.

### 7. 🎯 Advanced Task 3: Full Orientation & Dual Theming
- **Orientation:** Automatically adapts between portrait and landscape modes with zero distortion.
- **Dark Mode:** Full Day/Night system compliance powered by semantic resources (`res/values/colors.xml` and `res/values-night/colors.xml`).

---

## 🔗 Official Submission Deliverables

* **🎥 Demonstration Video (Google Drive):**  
  [Click Here to Watch the 3-Minute Demonstration Video](https://drive.google.com/drive/folders/1yZx2kmST7v6avZRV8k6Jd45ESCmRaKbK?usp=drive_link)

---

## 🛠️ Environment & Tools
- **Language:** Java (JDK 17)
- **UI Architecture:** Declarative XML (RecyclerView, CardView, ConstraintLayout, MaterialComponents)
- **Target Device:** Xiaomi Redmi Note 12 (Android 14/15)
- **Build System:** Gradle (Module-level dependency configuration)
