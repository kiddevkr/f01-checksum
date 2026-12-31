#ifndef F01_CHECKSUM_H

#define F01_CHECKSUM_H

/**
 * Calculate the F01 checksum.
 * 
 * @param str Null-terminated string to calculate the checksum for.
 * @return The calculated checksum as an integer.
 */
[[nodiscard]]
int f01_checksum(const char *str);


/**
 * Validate a 25-character F01 block;
 * 
 * @param block Null-terminated string representing the F01 block.
 * @return 1 if the block is valid, 0 otherwise.
 */
[[nodiscard]]
bool f01_block_ok(const char *block);

/**
 * Validate a 29-character F01 header block;
 * 
 * @param block Null-terminated string representing the F01 header block.
 * @return 1 if the header block is valid, 0 otherwise.
 */
[[nodiscard]]
bool f01_header_ok(const char *block);

#endif // F01_CHECKSUM_H