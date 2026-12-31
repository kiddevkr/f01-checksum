#include <stdio.h>
#include "f01_checksum.h"

/**
 * Test program for the f01_checksum library.
 */
int main(void)
{
    const char *block = "=81439 973441830128062148";
    const char *header = "(2161117700116593161201901599";

    printf("Block: %s\n",
        f01_block_ok(block) ? "OK" : "FAIL");

    printf("Header: %s\n",
        f01_header_ok(header) ? "OK" : "FAIL");

    return 0;
}