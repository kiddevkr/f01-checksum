//Original code by: KidDev (Java/Python)
// C Implementation by: Newbie

#include "f01_checksum.h"

#include <string.h>

static bool parse_checksum(const char *str, int *checksum)
{
    if (str == nullptr || checksum == nullptr)
    {
        return false;
    }

    int value = 0;

    for (size_t i = 0; i < 3; i++)
    {
        if (str[i] < '0' || str[i] > '9' )
        {
            return false;
        }

        value = value * 10 + (str[i] - '0');
    }

    *checksum = value;
    return true;
}

static bool has_length(const char *str, size_t expected_length)
{
    if (str == nullptr)
    {
        return false;
    }

    size_t length = strlen(str);
    return length == expected_length;
}

int f01_checksum(const char *chars)
{
    if ( chars == nullptr)
    {
        return -1;
    }

    int total = 0;

    for (size_t i = 1; chars[i - 1] != '\0'; i++)
{
    const unsigned char character = (unsigned char)chars[i - 1];

    total = (total + (character ^ i)) ^ i;

    if (total > 990)
    {
        total -= 990;
    }
}

    return total;
}

bool f01_block_ok(const char *block)
{
    if (!has_length(block, 25))
    {
        return false;
    }

    int first_checksum;
    int second_checksum;

    if (!parse_checksum(block + 1, &first_checksum) || !parse_checksum(block + 22, &second_checksum))
    {
        return false;
    }

    char payload[16];
    char first22[23];

    memcpy(payload, block + 7, 15);
    payload[15] = '\0';

    memcpy(first22, block, 22);
    first22[22] = '\0';

    return f01_checksum(payload) == first_checksum && f01_checksum(first22) == second_checksum;
}

bool f01_header_ok(const char *block)
{
    if (!has_length(block, 29))
    {
        return false;
    }

    int expected_checksum;

    if (!parse_checksum(block + 1, &expected_checksum))
    {
        return false;
    }

    return f01_checksum(block + 4) == expected_checksum;
}