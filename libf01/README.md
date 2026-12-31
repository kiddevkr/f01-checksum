# libf01

A C23 implementation of the F01 checksum algorithm.

## About

This project is a fork of [f01_checksum](https://github.com/kiddevkr/f01-checksum.git).

It provides a C implementation of the original F01 checksum functionality.

## Credits

- Original Implementation: KidDev (Java/Python)
- C Implementation and Port: GoldenConst/Newbie

## Features

- F01 checksum calculation
- F01 block validation
- F01 header validation
- C23 implementation
- CMake build system

## Requirements

- C23-compatible C compiler
- CMake 3.21 or newer

## Building

```sh
cmake -S . -B build
cmake --build build
```

## Usage

```c
#include "f01_checksum.h"

int f01_checksum(const char *chars);
bool f01_block_ok(const char *block);
bool f01_header_ok(const char *block);
```

## License

This project retains the MIT License of the original project. See [LICENSE](/LICENSE).