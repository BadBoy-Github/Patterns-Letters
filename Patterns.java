
public class Patterns {

	public static void a() {
		for (int i = 1; i <= 5; i++) {
			for (int j = 1; j <= 5; j++) {
				if (j == 1 && i > 2 || j == 5 && i > 2 || i == 3 || i == 2 && j % 2 == 0 || i == 1 && j == 3) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.print("\n");
		}

	}

	public static void b() {
		for (int i = 1; i <= 5; i++) {
			for (int j = 1; j <= 5; j++) {
				if (j == 1 || i == 3 && j < 5 || i == 1 && j < 5 || i == 5 && j < 5 || j == 5 && i % 2 == 0) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.print("\n");
		}

	}

	public static void c() {
		for (int i = 1; i <= 5; i++) {
			for (int j = 1; j <= 5; j++) {
				if (j == 1 || i == 1 || i == 5) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.print("\n");
		}

	}

	public static void d() {
		for (int i = 1; i <= 5; i++) {
			for (int j = 1; j <= 5; j++) {
				if (j == 1 || i == 1 && j < 5 || i == 5 && j < 5 || j == 5 && i % 2 == 0 || j == 5 && i == 3) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.print("\n");
		}

	}

	public static void e() {
		for (int x = 0; x < 5; x++) {
			if (x % 2 == 0) {
				for (int i = 0; i < 5; i++) {
					System.out.print("* ");
				}
			} else {
				System.out.print("*");
			}
			System.out.print("\n");
		}

	}

	public static void f() {
		for (int x = 0; x < 5; x++) {
			if (x == 0 || x == 2) {
				for (int i = 0; i < 5; i++) {
					System.out.print("* ");
				}
			} else {
				System.out.print("*");
			}
			System.out.print("\n");
		}

	}

	public static void g() {
		for (int i = 1; i <= 5; i++) {
			for (int j = 1; j <= 5; j++) {
				if (j == 1 || j == 5 && i > 2 || i == 1 || i == 5 || i == 3 && j > 2) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.print("\n");
		}

	}

	public static void h() {
		for (int i = 1; i <= 5; i++) {
			for (int j = 1; j <= 5; j++) {
				if (j == 1 || j == 4 || i == 3) {
					System.out.print("* ");
				} else {
					System.out.print("   ");
				}
			}
			System.out.print("\n");
		}

	}

	public static void i() {
		for (int i = 1; i <= 5; i++) {
			for (int j = 1; j <= 5; j++) {
				if (i == 1 || i == 5 || j == 3) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.print("\n");
		}

	}

	public static void j() {
		for (int i = 1; i <= 5; i++) {
			for (int j = 1; j <= 5; j++) {
				if (i == 1 || j == 3 || i == 5 && j < 4 || i == 4 && j < 2) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.print("\n");
		}

	}

	public static void k() {

		for (int i = 1; i <= 5; i++) {
			for (int j = 1; j <= 5; j++) {
				if (j == 1 || j == i && i > 2 || i + j == 6 && j > 2 || i == 3 && j == 2) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.print("\n");
		}

	}

	public static void l() {
		for (int i = 1; i <= 5; i++) {
			for (int j = 1; j <= 5; j++) {
				if (j == 1 || i == 5) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.print("\n");
		}

	}

	public static void m() {
		for (int i = 1; i <= 5; i++) {
			for (int j = 1; j <= 5; j++) {
				if (j == 1 || j == 5 || i == 2 && j != 3 || i == 3 && j % 2 != 0) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.print("\n");
		}

	}

	public static void n() {
		for (int i = 1; i <= 5; i++) {
			for (int j = 1; j <= 5; j++) {
				if (j == 1 || j == 5 || i == j) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.print("\n");
		}

	}

	public static void o() {
		for (int i = 1; i <= 5; i++) {
			for (int j = 1; j <= 5; j++) {
				if (j == 1 || i == 1 || j == 5 || i == 5) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.print("\n");
		}

	}

	public static void p() {
		for (int i = 1; i <= 5; i++) {
			for (int j = 1; j <= 5; j++) {
				if (j == 1 || i % 2 != 0 && i < 5 || j == 5 && i < 4) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.print("\n");
		}

	}

	public static void q() {
		for (int i = 1; i <= 5; i++) {
			for (int j = 1; j <= 5; j++) {
				if (j == 1 && i < 5 || i == 1 && j < 5 || j == 4 && i < 4 || i == 4 && j < 4 || i == j && j > 2) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.print("\n");
		}

	}

	public static void r() {
		for (int i = 1; i <= 5; i++) {
			for (int j = 1; j <= 5; j++) {
				if (j == 1 || j == i && i > 2 || i == 3 && j < 5 || i == 1 && j < 5 || j == 5 && i == 2) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.print("\n");
		}

	}

	public static void s() {
		for (int i = 1; i <= 5; i++) {
			for (int j = 1; j <= 5; j++) {
				if (i % 2 != 0 || j == 1 && i == 2 || j == 5 && i == 4) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.print("\n");
		}

	}

	public static void t() {
		for (int i = 1; i <= 5; i++) {
			for (int j = 1; j <= 5; j++) {
				if (i == 1 || j == 3) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.print("\n");
		}

	}

	public static void u() {
		for (int i = 1; i <= 5; i++) {
			for (int j = 1; j <= 5; j++) {
				if (j == 1 && i < 5 || j == 5 && i < 5 || i == 5 && j == 2 || i == 5 && j == 3 || i == 5 && j == 4) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.print("\n");
		}

	}

	public static void v() {
		System.out.println("\n\n");
		for (int i = 1; i <= 5; i++) {
			for (int j = 1; j <= 5; j++) {
				if (j == 1 && i < 4 || j == 5 && i < 4 || i == 5 && j == 3 || j == 2 && i == 4 || j == 4 && i == 4) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.print("\n");
		}

	}

	public static void w() {
		for (int i = 1; i <= 5; i++) {
			for (int j = 1; j <= 5; j++) {
				if (j == 1 || j == 5 || i == 4 && j != 3 || i == 3 && j % 2 != 0) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.print("\n");
		}

	}

	public static void x() {
		for (int i = 1; i <= 5; i++) {
			for (int j = 1; j <= 5; j++) {
				if (i == j || i + j == 6) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.print("\n");
		}

	}

	public static void y() {
		for (int i = 1; i <= 5; i++) {
			for (int j = 1; j <= 5; j++) {
				if (i > 2 && j == 3 || i == j && i < 3 || i + j == 6 && i < 3) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.print("\n");
		}

	}

	public static void z() {
		for (int i = 1; i <= 5; i++) {
			for (int j = 1; j <= 5; j++) {
				if (i == 1 || i == 5 || i + j == 6) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.print("\n");
		}

	}

}
