import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // 8.5
        Scanner sc = new Scanner(System.in);
/*        int sum = 0;
        for (int i = 1; i <= 9; i++) {
            for (int j = 1; j <= 9; j++) {
                sum = i + j;
                System.out.print(" " + j + " + " + i + " = " + sum);
            }
            System.out.println(" ");
        }*/
        //8.6
/*        int sum = 0;
        for (int i = 1; i <= 9; i++) {
            for (int j = 1; j <= 9; j++) {
                sum = i + j;
                System.out.print(" " + i + " + " + j + " = " + sum);
            }
            System.out.println(" ");
        }*/
        //8.7
/*        int proz = 1;
        for (int i = 1; i <= 9; i++) {
            for (int j = 1; j <= 9; j++) {
                proz = i * j;
                System.out.print(" " + i + " x " + j + " = " + proz);
            }
            System.out.println(" ");
        }*/
        //8.8
/*        int proz = 1;
        for (int i = 1; i <= 9; i++) {
            for (int j = 1; j <= 9; j++) {
                proz = i * j;
                System.out.print(" " + j + " x " + i + " = " + proz);
            }
            System.out.println(" ");
        }*/
        //8.9 a.
/*        for (int i = 1; i <= 18; i++ ) {
            System.out.print("Ученик" + i);
            for (int j = 1; j <= 1; j++){
                System.out.print(" ");
                int a = sc.nextInt();
                int b = sc.nextInt();
                int c = sc.nextInt();
                System.out.println("Отметки "+ a + " " + b + " " + c);
            }
        }*/
        //б.
/*        for (int i = 1; i <= 3; i++ ) {
            System.out.print("Предмет " + i);
            for (int j = 1; j <= 18; j++){
                System.out.println(" ");
                int a = sc.nextInt();
                System.out.println("Ученик "+ j + " Отметка "  + a);
            }
        }*/
/*        8.14 Известны оценки каждого из 15 студентов, полученные в сессию на экзаменах по трем предметам
        Организовать ввод информации по этой таблице и определить:
        а) количество студентов, сдавших сессию без двоек;
        б) количество предметов, по которым были получены только оценки "5" и "4";
        в) количество двоек по каждому предмету.
        a, б */
/*        int b2 = 0, c2 = 0, a2 = 0, otl = 0;
        for (int i = 1; i <= 15; i++) {
            System.out.print("Ученик" + i);
            for (int j = 1; j <= 1; j++) {
                int a = sc.nextInt();
                if (a == 2) {
                    a2++;
                }
                int b = sc.nextInt();
                if (b == 2) {
                    b2++;
                }
                int c = sc.nextInt();
                if (c == 2) {
                    c2++;
                } else if (a != 2 && b != 2 && c != 2) {
                    otl++;
                }
            }
        }
        System.out.println("Количество двоек по предметам: " + " 1 - " + a2 + ", 2 - " + b2 + ", 3 - " + c2);
        System.out.println("Количество студентов сдавших без двоек: " + otl);*/
/*        int predmet = 0;
        for (int i = 1; i <= 3; i++) {
            System.out.print("Предмет " + i);
            boolean xor = true;
            for (int j = 1; j <= 15; j++) {
                System.out.println(" Ученик " + j);
                int a = sc.nextInt();
                if (a != 4 && a != 5) {
                    xor = false;
                }
            }
            if (xor) {
                predmet++;
            }
        }
        System.out.println("Предметы на 4 и 5 " + predmet);
    }*/
        //8.15 a
/*        int max = Integer.MIN_VALUE;
        for (int i = 1; i <= 5; i++) {
            System.out.println("Вид спорта " + i);
            for (int j = 1; j <= 8; j++) {
                int a = sc.nextInt();
                if (a > max) {
                    max = a;
                }
            }
        }
        System.out.println("Максимальная из оценок в таблице " + max);*/
        //b
/*        int max = Integer.MIN_VALUE;
        int sum = 0;
        for (int i = 1; i <= 8; i++) {
            System.out.println("Спортсмен " + i);
            for (int j = 1; j <= 1; j++) {
                int a = sc.nextInt();
                int b = sc.nextInt();
                int c = sc.nextInt();
                int g = sc.nextInt();
                int r = sc.nextInt();
                sum = a +b + c + g + r;
                if (sum > max) {
                    max = sum;
                }
            }
        }
        System.out.println("Победитель соревнований набрал " + sum);
    }*/
        // Шахматная доска
        int N = sc.nextInt();
        int M = sc.nextInt();
        for (int i = 1; i <= N ; i++) {
            for (int j = 0; j <= M; j++) {
                System.out.print((i + j) % 2 == 0 ? '#' : '.');
            }
            System.out.println(" ");
    }
}
}
