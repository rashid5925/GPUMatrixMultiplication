# GPU Matrix Multiplication (Vulkan Compute)

Written an custom **Vulkan Compute Kernels** for Android application that is used via JNI (Java Native Interface) to execute high performance parallel matrix multiplication on the device GPU and provides real-time benchmarking metrics.

---

## Features

* **Vulkan Compute Accelerated:** Mathematical matrix computations to the device's GPU using optimized C++ kernel.
* **Real-time Performance Benchmarking:** Measures and displays separate execution times for both the native JNI/GPU pipeline and Kotlin string parsing overhead.
* **Asset Loading via JNI:** Pass Android `AssetManager` directly to native code to handle external matrix buffers efficiently.

---

## Screenshots

![UI with Benchmarking](screenshots/compute_screen.jpeg) 

---

## Tech Stack

* **Frontend:** Kotlin, Jetpack Compose, Material Design 3
* **Backend Native Layer:** C++, JNI (Java Native Interface)
* **Graphics/Compute API:** Vulkan (Compute Shaders)
* **Build System:** Gradle, CMake (for compiling native C++ shared libraries)

---
