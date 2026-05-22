import java.util.Scanner;

public class Draw {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Menu: ");
        System.out.println("1. Print the rectangle. ");
        System.out.println("2. Print the square. ");
        System.out.println("3. Print triangle. ");
        System.out.println("4. Exit. ");

        System.out.print("Please choose a number (1-4): ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.print("Enter length: ");
                int length = new Scanner(System.in).nextInt();
                System.out.print("Enter width: ");
                int width = new Scanner(System.in).nextInt();

                for (int i = 0; i < width; i++) {
                    for (int j = 0; j < length; j++) {
                        System.out.print("@ ");
                    }
                    System.out.println();
                }
                break;
            case 2:
                System.out.print("Enter side's length: ");
                int a = new Scanner(System.in).nextInt();

                for (int i = 0; i < a; i++) {
                    for (int j = 0; j < a; j++) {
                        System.out.print("# ");
                    }
                    System.out.println();
                }
                break;

            case 3:
                System.out.println("Choose the triangle's type: ");
                System.out.println("1. Right triangle (top-left). ");
                System.out.println("2. Right triangle (top-right). ");
                System.out.println("3. Right triangle (bottom-left). ");
                System.out.println("4. Right triangle (bottom-right). ");
                System.out.println("5. Isosceles triangle. ");
                System.out.print("Please choose (1-5): ");

                int tri = new Scanner(System.in).nextInt();

                switch (tri) {
                    case 1:
                        for (int i = 1; i <= 5; i++) {
                            for (int j = 5; j >= i; j--) {
                                System.out.print("- ");
                            }
                            System.out.println();
                        }
                        break;
                    case 4:
                        for (int i = 0; i <= 5; i++) {
                            for (int j = 0; j <= 5; j++) {
                                if (i + j < 5) {
                                    System.out.print("  ");
                                } else {
                                    System.out.print("- ");
                                }
                            }
                            System.out.println();
                        }
                        break;
                    case 3:
                        for (int i = 1; i <= 5; i++) {
                            for (int j = 1; j <= i; j++) {
                                System.out.print("- ");
                            }
                            System.out.println();
                        }
                        break;
                    case 2:
                        for (int i = 0; i <= 5; i++) {
                            for (int j = 0; j <= 5; j++) {
                                if (j >= i) {
                                    System.out.print("- ");
                                } else {
                                    System.out.print("  ");
                                }
                            }
                            System.out.println();
                        }
                        break;
                    case 5:
                        for (int i = 1; i <= 5; i++) {
                            for (int j = 1; j <= 5 - i; j++) {
                                System.out.print("  ");
                            }
                            for (int k = 1; k <= (2 * i - 1); k++) {
                                System.out.print("- ");
                            }
                            System.out.println();
                        }
                        break;
                    default:
                        System.out.println("Invalid choice!");
                }
                break;
            default:
                System.out.println("Invalid choice!");
        }

    }
}