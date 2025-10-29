import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        System.out.print("Sayi Giriniz: ");
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();
        int total=0;

        for (int i = 1; i < number; i++) {

            if (number % i == 0) {
                total+=i;
            }

            }

        if(total==number){
            System.out.println(number+" Mükemmel Sayidir");
        }else {

            System.out.println(number+" Mükemmel Sayi Değildir");
        }
        }

    }


