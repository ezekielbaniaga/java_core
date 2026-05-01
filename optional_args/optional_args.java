public static void main(String... args) {
	argTest(1);
	argTest(1,2,3,4,5);
	argTest2();
}

public static void argTest(int x, int... more) {
	IO.println("X = " + x);
	for (int m: more) {
		IO.println("more = " + m);
	}
}

public static void argTest2(int... more) {
	for (int m: more) {
		IO.println("2nd more = " + m);
	}
}
