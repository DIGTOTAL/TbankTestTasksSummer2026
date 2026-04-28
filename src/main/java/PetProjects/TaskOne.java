package PetProjects;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextLong()) return;
        long n = sc.nextLong();

        // Если n чётное, Аня может сразу убрать все камни (удалить n, которое чётное).
        // Иначе Маша всегда может поддерживать нечётность, добавляя чётное число, поэтому выигрывает.
        if (n % 2 == 0) {
            System.out.println("Anya");
        } else {
            System.out.println("Masha");
        }
    }
}