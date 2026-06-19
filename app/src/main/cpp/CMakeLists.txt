
# For more information about using CMake with Android Studio, read the
# documentation: https://d.android.com/studio/projects/add-native-code.html.
# For more examples on how to use CMake, see https://github.com/android/ndk-samples.

# Sets the minimum CMake version required for this project.
cmake_minimum_required(VERSION 3.22.1)
project("gpumatrixmultiplication")

set(CMAKE_CXX_STANDARD 17)
set(CMAKE_CXX_STANDARD_REQUIRED ON)

find_program(GLSLC_EXECUTABLE glslc HINTS "${ANDROID_NDK}/shaderc")

set(SHADER_SRC_DIR "${CMAKE_CURRENT_SOURCE_DIR}/../shaders")
set(SHADER_ASSET_DIR "${CMAKE_CURRENT_SOURCE_DIR}/../assets/shaders")

file(MAKE_DIRECTORY "${SHADER_ASSET_DIR}")

add_custom_command(
        OUTPUT "${SHADER_ASSET_DIR}/matrix-mul.spv"
        COMMAND ${GLSLC_EXECUTABLE} "${SHADER_SRC_DIR}/matrix-mul.comp" -o "${SHADER_ASSET_DIR}/matrix-mul.spv"
        DEPENDS "${SHADER_SRC_DIR}/matrix-mul.comp"
        COMMENT "Compiling GLSL Compute Shader to SPIR-V Binary..."
)

add_library(${CMAKE_PROJECT_NAME} SHARED
    # List C/C++ source files with relative paths to this CMakeLists.txt.
    gpumatrixmultiplication.cpp
    "${SHADER_ASSET_DIR}/matrix-mul.spv"
)

find_package(Vulkan REQUIRED)

# Specifies libraries CMake should link to your target library. You
# can link libraries from various origins, such as libraries defined in this
# build script, prebuilt third-party libraries, or Android system libraries.
target_link_libraries(${CMAKE_PROJECT_NAME}
    # List libraries link to the target library
    android
    log
    Vulkan::Vulkan
)
