# F01 checksums, solved

![Both checksums of an F01 block being recomputed](docs/checksum.svg)

<p align="center">
  <a href="https://github.com/kiddevkr/f01-checksum/actions/workflows/tests.yml"><img src="https://github.com/kiddevkr/f01-checksum/actions/workflows/tests.yml/badge.svg" alt="tests"></a>
  <img src="https://img.shields.io/badge/python-3-3776ab?logo=python&logoColor=white" alt="Python 3">
  <img src="https://img.shields.io/badge/java-11%2B-e76f00" alt="Java 11 or newer">
  <a href="LICENSE"><img src="https://img.shields.io/badge/license-MIT-8250df" alt="MIT license"></a>
</p>

<p align="center">
  <b>KidDev</b> ·
  <a href="https://kiddev.kr">kiddev.kr</a> ·
  <a href="https://github.com/kiddevkr">GitHub</a> ·
  <a href="https://www.youtube.com/@kiddevkr">YouTube</a>
</p>

F01 is a digital shortwave mode for encrypted messages (FSK, 200 baud, 500 Hz shift). Every block carries two checksums. The [protocol page](https://priyom.org/number-stations/digital/f01/protocol) on priyom.org says what they depend on, but gives no formula (read on 31 December 2026).

Both are the same function:

```python
total = 0
for position, char in enumerate(chars, 1):   # position counts from 1
    total = (total + (ord(char) ^ position)) ^ position
    if total > 990:
        total -= 990
```

| Checksum | Runs over |
|---|---|
| First, standard and final blocks | the 15 payload characters |
| Second, standard and final blocks | the first 22 characters of the block, padding spaces included |
| Header block (it has only one) | its 25 payload characters |

With this, one clean copy of a block is enough. You no longer have to compare repeats to know that it is right. It does not decrypt anything.

[한국어 설명](README.ko.md)

## Use it

No dependencies. Take the file you need:

- Java: [`F01Checksum.java`](F01Checksum.java), with `checksum`, `blockOk` and `headerOk`
- Python: [`f01_checksum.py`](f01_checksum.py), with `checksum`, `block_ok` and `header_ok`

Both run a self-test on the example blocks from priyom.org:

```
java F01Checksum.java
python f01_checksum.py
```

## How it was checked

- Both example blocks on priyom.org match.
- All 790 distinct blocks that I received at least twice between 22 and 31 December 2026 match, with no exception.
- The Java and Python versions give the same result on 20,000 random strings.

One difference from the protocol page: it says the first checksum depends on the type and the payload. In every block I have, the payload alone gives it.

## Credits

The block layout and the example blocks come from the [Priyom.org](https://priyom.org) team. No other broadcast data is included here.

Found by **KidDev** together with AI, December 2026. See also [f06-ecc](https://github.com/kiddevkr/f06-ecc), the F06 error correction.

MIT License: use it anywhere, just keep the name.
