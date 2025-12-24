## Android CountdownView
[![Kotlin](https://img.shields.io/badge/Kotlin-1.9-blue?logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![License: MIT](https://img.shields.io/badge/License-MIT-green)](LICENSE)
[![API](https://img.shields.io/badge/API-24%2B-orange)](#)
---

A fully customizable Countdown View for Android (Kotlin) with pause/resume, HH:MM:SS format, optional circular progress, and XML-driven configuration.

Designed to be lightweight, easy to use, and production-ready.

### Features

- Countdown timer with seconds or HH:MM:SS
- Start / Pause / Resume / Reset
- Optional circular progress indicator
- Fully customizable via XML
- Auto start option
- Custom text formatter
- onFinish callback
- Works as a standalone Android Library
- Easily testable using demo app module

## Preview

<p align="center">
<table>
  <tr>
    <td align="center">
      <img src="assets/image1.jpg" width="360" />
    </td>
    <td align="center">
      <img src="assets/image2.jpg" width="360" />
    </td>
  </tr>
</table>
</p>

<img src="assets/demo.gif" width="320"/>

---

## Installation (JitPack)

### 1️⃣ Add JitPack to your **root `settings.gradle` or `build.gradle`**

```gradle
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        maven { url 'https://jitpack.io' }
    }
}
```
### Add Dependency
```
dependencies {
	        implementation 'com.github.Excelsior-Technologies-Community:Android_CountdownView:1.0.0'
	}
```

---

## Usage

### XML Usage
```xml
<com.ext.countdownview.CountdownView
    android:id="@+id/countdownView"
    android:layout_width="200dp"
    android:layout_height="200dp"
    android:gravity="center"

    app:cv_duration="3661"
    app:cv_autoStart="true"
    app:cv_showHours="true"

    app:cv_showCircle="true"
    app:cv_circleColor="#33000000"
    app:cv_progressColor="#FF6200EE"
    app:cv_strokeWidth="10dp"

    app:cv_textSize="18sp"
    app:cv_textColor="@android:color/black" />
```

### Kotlin Controls
```kotlin
val countdownView = findViewById<CountdownView>(R.id.countdownView)
        countdownView.onFinishListener = {
            Toast.makeText(this, "Finished!", Toast.LENGTH_SHORT).show()
        }
countdownView.start()
countdownView.pause()
countdownView.resume()
countdownView.reset()
```

### Custom Text Formatter
```kotlin
countdownView.textFormatter = { millis ->
    "Remaining: ${millis / 1000}s"
}
```

### Text-Only Mode (No Circle)
```xml
<com.ext.countdownview.CountdownView
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    app:cv_duration="120"
    app:cv_showCircle="false"
    app:cv_autoStart="true" />
```

---

## XML Attributes

| Attribute | Type | Description | Default |
|----------|------|------------|---------|
| `cv_duration` | integer | Countdown duration in **seconds** | `0` |
| `cv_autoStart` | boolean | Automatically start countdown | `false` |
| `cv_showHours` | boolean | Display time in **HH:MM:SS** format | `false` |
| `cv_showCircle` | boolean | Show / hide circular progress | `true` |
| `cv_circleColor` | color | Background circle color | Light gray |
| `cv_progressColor` | color | Progress arc color | Text color |
| `cv_strokeWidth` | dimension | Stroke width of circle | `12dp` |
| `cv_textSize` | dimension | Countdown text size | Default TextView |
| `cv_textColor` | color | Countdown text color | Default TextView |

---

## License

```
MIT License

Copyright (c) 2025 Excelsior Technologies 

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
```



