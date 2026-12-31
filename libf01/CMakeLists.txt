cmake_minimum_required(VERSION 3.21)

project(f01 VERSION 1.0.0 LANGUAGES C)

add_library(f01 STATIC
    source/f01_checksum.c
)

target_include_directories(f01 PUBLIC
    ${CMAKE_CURRENT_SOURCE_DIR}/include
)

target_compile_features(f01 PUBLIC c_std_23)

set_target_properties(f01 PROPERTIES
    C_STANDARD_REQUIRED ON
    C_EXTENSIONS OFF
)

add_executable(f01_test
    examples/main.c
)

target_link_libraries(f01_test PRIVATE f01)