// F01 (FSK 200/500) checksums. Copyright (c) 2026 KidDev, MIT License.
// https://github.com/kiddevkr/f01-checksum
//
//     java F01Checksum.java   # self-test

public class F01Checksum {

	/** ASCII values, position counted from 1. */
	public static int checksum(String chars) {
		int s = 0;
		for (int i = 1; i <= chars.length(); i++) {
			s = (s + (chars.charAt(i - 1) ^ i)) ^ i;
			if (s > 990) s -= 990;
		}
		return s;
	}

	/** 25-character block: type, checksum 1, index (3, space padded), payload (15), checksum 2 (3, space padded). */
	public static boolean blockOk(String b) {
		return b.length() == 25
			&& matches(b.substring(1, 4), checksum(b.substring(7, 22)))
			&& matches(b.substring(22, 25), checksum(b.substring(0, 22)));
	}

	/** 29-character header block: "(", checksum, payload (25). */
	public static boolean headerOk(String b) {
		return b.length() == 29 && matches(b.substring(1, 4), checksum(b.substring(4, 29)));
	}

	private static boolean matches(String field, int want) {
		try {
			return Integer.parseInt(field.trim()) == want;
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
