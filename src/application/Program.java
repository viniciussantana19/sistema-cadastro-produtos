package application;

import model.entities.ImportedProduct;
import model.entities.Product;
import model.entities.UsedProduct;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.print("Enter the number of products:");
        int n = sc.nextInt();

        List<Product> produtos = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            sc.nextLine();
            System.out.println("Product #" + (i + 1) + " data:");
            System.out.print("Common, used or imported (c / u / i)?:");
            char option = sc.next().charAt(0);
            sc.nextLine();
            System.out.println("Name:");
            String name = sc.nextLine();
            System.out.println("Price:");
            Double price = sc.nextDouble();
            if (option == 'i') {
                System.out.println("Customs fee:");
                Double customsFee = sc.nextDouble();

                produtos.add(new ImportedProduct(name, price, customsFee));

            } else if (option == 'u') {
                System.out.println("Manufacture date (DD/MM/YYYY):");
                LocalDate date = LocalDate.parse(sc.next(), fmt);

                produtos.add(new UsedProduct(name, price, date));

            } else if (option == 'c') {
                produtos.add(new Product(name, price));
            }
        }

        System.out.println("PRICE TAGS:");

        for (Product allProdutos : produtos) {

            System.out.println(allProdutos.priceTag());

        }


    }
}
