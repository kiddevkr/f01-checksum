// F01 (FSK 200/500) checksums. Copyright (c) 2026 KidDev, MIT License.
// https://github.com/kiddevkr/f01-checksum
//
//     java F01Checksum.java   # self-test

public class F01Checksum {

	/** ASCII values, position counted from 1. */
	public static int checksum(String chars) {
		int total = 0;
		for (int position = 1; position <= chars.length(); position++) {
			char current = chars.charAt(position - 1);
			total = (total + (current ^ position)) ^ position;
			if (total > 990) total -= 990;
		}
		return total;
	}

	/** 25-character block: type, checksum 1, index (3, space padded), payload (15), checksum 2 (3, space padded). */
	public static boolean blockOk(String block) {
		return block.length() == 25
			&& matches(block.substring(1, 4), checksum(block.substring(7, 22)))
			&& matches(block.substring(22, 25), checksum(block.substring(0, 22)));
	}

	/** 29-character header block: "(", checksum, payload (25). */
	public static boolean headerOk(String block) {
		return block.length() == 29 && matches(block.substring(1, 4), checksum(block.substring(4, 29)));
	}

	private static boolean matches(String field, int expected) {
		try {
			return Integer.parseInt(field.trim()) == expected;
		} catch (NumberFormatException e) {
			return false;
		}
	}

	public static void main(String[] args) {
		// Examples from https://priyom.org/number-stations/digital/f01/protocol
		if (!blockOk("=81439 973441830128062148")) throw new AssertionError("block");
		if (!headerOk("(2161117700116593161201901599")) throw new AssertionError("header");
		if (blockOk("=81439 973441830128062149")) throw new AssertionError("bad block accepted");
		System.out.println("published examples match");
	}
}
