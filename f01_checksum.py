"""F01 (FSK 200/500) checksums. Copyright (c) 2026 KidDev, MIT License.
https://github.com/kiddevkr/f01-checksum

ASCII values, position counted from 1. No dependencies.

    python f01_checksum.py   # self-test
"""


def checksum(chars):
    total = 0
    for position, char in enumerate(chars, 1):
        total = (total + (ord(char) ^ position)) ^ position
        if total > 990:
            total -= 990
    return total


def block_ok(block):
    """25-character block: type, checksum 1, index (3, space padded), payload (15), checksum 2 (3, space padded)."""
    return checksum(block[7:22]) == int(block[1:4]) and checksum(block[:22]) == int(block[22:25])


def header_ok(block):
    """29-character header block: "(", checksum, payload (25)."""
    return checksum(block[4:29]) == int(block[1:4])


if __name__ == "__main__":
    # Examples from https://priyom.org/number-stations/digital/f01/protocol
    assert block_ok("=81439 973441830128062148")
    assert header_ok("(2161117700116593161201901599")
    print("published examples match")
