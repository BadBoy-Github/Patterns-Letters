import java.util.Scanner;

public class MainClass {

	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		while (true) {
			System.out.print("\nEnter any letter: ");
			char ch = scn.next().charAt(0);
			switch (ch) {
			case 'a':
				Patterns.a();
				System.out.println();
				break;

			case 'b':
				Patterns.b();
				System.out.println();
				break;

			case 'c':
				Patterns.c();
				System.out.println();
				break;

			case 'd':
				Patterns.d();
				System.out.println();
				break;

			case 'e':
				Patterns.e();
				System.out.println();
				break;

			case 'f':
				Patterns.f();
				System.out.println();
				break;

			case 'g':
				Patterns.g();
				System.out.println();
				break;

			case 'h':
				Patterns.h();
				System.out.println();
				break;

			case 'i':
				Patterns.i();
				System.out.println();
				break;

			case 'j':
				Patterns.j();
				System.out.println();
				break;

			case 'k':
				Patterns.k();
				System.out.println();
				break;

			case 'l':
				Patterns.l();
				System.out.println();
				break;

			case 'm':
				Patterns.m();
				System.out.println();
				break;

			case 'n':
				Patterns.n();
				System.out.println();
				break;

			case 'o':
				Patterns.o();
				System.out.println();
				break;

			case 'p':
				Patterns.p();
				System.out.println();
				break;

			case 'q':
				Patterns.q();
				System.out.println();
				break;

			case 'r':
				Patterns.r();
				System.out.println();
				break;

			case 's':
				Patterns.s();
				System.out.println();
				break;

			case 't':
				Patterns.t();
				System.out.println();
				break;

			case 'u':
				Patterns.u();
				System.out.println();
				break;

			case 'v':
				Patterns.v();
				System.out.println();
				break;

			case 'w':
				Patterns.w();
				System.out.println();
				break;

			case 'x':
				Patterns.x();
				System.out.println();
				break;

			case 'y':
				Patterns.y();
				System.out.println();
				break;

			case 'z':
				Patterns.z();
				System.out.println();
				break;

			case ' ':
				System.out.print("");
				break;

			default:
				System.out.println("Invalid character!");
				System.out.println("Please enter only letters and spaces!\n");
			}
		}

	}

}
