# HalfKey: One-Handed Android Keyboard (IME)

HalfKey is a production-ready, custom Android Input Method Editor (IME) built with Kotlin and Jetpack Compose. It is designed for one-handed use, featuring a split layout aligned to the right side of the screen with a transparent background on the left.

## Features
- **One-Handed Layout**: Stays on the right side (55-65% width).
- **Split Design**: Top and Bottom halves stacked vertically.
- **Numbers Included**: Integrated digits (0-9) on the left side of rows.
- **Gboard Style**: Modern UI with ripples, shadows, and rounded keys.
- **Transparent Left Side**: Allows you to see the underlying app while typing.

---

## Developer Guide: How to Modify

### 1. Changing the Keyboard Layout (Letters/Numbers)
All keys and their arrangements are defined in `app/src/main/java/com/example/halfkey/model/KeyboardLayoutProvider.kt`.
- To add a new key, add a string to the `listOf(...)` in `getTopHalf()` or `getBottomHalf()`.
- To change the Delete icon, modify the `KeyModel("⌫", KeyAction.Backspace)` entry.

### 2. Adjusting Keyboard Size
The dimensions are controlled in `app/src/main/java/com/example/halfkey/ui/KeyboardView.kt`:
- **Width**: Look for `.fillMaxWidth(0.65f)`. Change `0.65f` to a smaller value (e.g., `0.5f`) to make it narrower.
- **Height**: Look for `.height(340.dp)` in the `Surface` and `Column`.
- **Key Height**: Change `.height(44.dp)` in the `KeyButton` composable.

### 3. Shifting Rows (Staggering)
The row shifting logic is inside `app/src/main/java/com/example/halfkey/ui/KeyboardView.kt` in the `KeyboardSection` composable:
- We use `Spacer(modifier = Modifier.weight(1f))` to push keys to the right.
- You can detect specific rows (e.g., `labelString.contains("A")`) and change the number of spacers to adjust the stagger.

### 4. Changing Alignment (Left vs Right)
Currently, the keyboard is forced to the right via `.align(Alignment.BottomEnd)`.
- To make it configurable, use the `isLeftAligned` state passed from the service.
- Change `Alignment.BottomEnd` to `if (isLeftAligned) Alignment.BottomStart else Alignment.BottomEnd`.

---

## How to Install on Mobile (Get APK)
1. In Android Studio, go to the top menu: **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
2. Once finished, a notification will appear at the bottom right. Click **locate**.
3. Copy the `app-debug.apk` (or `app-release.apk`) to your phone.
4. On your phone, open the file and tap **Install**. (You may need to "Allow from this source" in Android settings).

---

## How to Upload to GitHub
1. **Initialize Git**: Open the terminal in Android Studio and type:
   ```bash
   git init
   git add .
   git commit -m "Initial commit of HalfKey Keyboard"
   ```
2. **Create Repo**: Go to GitHub and create a new repository named `halfkey`.
3. **Link & Push**:
   ```bash
   git remote add origin https://github.com/YOUR_USERNAME/halfkey.git
   git branch -M main
   git push -u origin main
   ```
