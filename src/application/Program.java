package application;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;
import java.util.stream.Collectors;

import model.entities.Product;

public class Program {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner scan = new Scanner(System.in);

		System.out.print("Enter full file path: ");
		String path = scan.nextLine();

		try (BufferedReader br = new BufferedReader(new FileReader(path))) {

			List<Product> list = new ArrayList<>();

			String line = br.readLine();

			while (line != null) {

				String[] fields = line.split(",");
				list.add(new Product(fields[0], Double.parseDouble(fields[1])));

				line = br.readLine();
			}

			Double avgPrice = list.stream().map(p -> p.getPrice()).reduce(0.0, (x, y) -> x + y) / list.size();

			System.out.println("Average price: " + String.format("%.2f", avgPrice));

			Comparator<String> comp = (p1, p2) -> p1.toUpperCase().compareTo(p2.toUpperCase());

			List<String> names = list.stream()
					.filter(p -> p.getPrice() < avgPrice) // filtra os produtos com preço abaixo da média
					.map(p -> p.getName()) // transforma o stream de produtos em stream somente dos nomes
					.sorted(comp.reversed()) // ordena os nomes em ordem reversa (usando comparator)
					.collect(Collectors.toList());

			names.forEach(System.out::println);
		} 
		catch (IOException e) {
			System.out.println("Error: " + e.getMessage());
		}

		scan.close();
	}

}
