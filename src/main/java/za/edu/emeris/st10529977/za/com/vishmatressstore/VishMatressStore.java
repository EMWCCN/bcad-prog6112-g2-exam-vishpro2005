
package za.edu.emeris.st10529977.za.com.vishmatressstore;
 import java.util.Scanner;


public class VishMatressStore {
    // reads the monthly figures and prints the report

public static void main(String[] args) {
Scanner input = new Scanner(System.in);
//  the three mattress names
String[] mattressNames = {"Cozy Nights Monarch", "Restonic Barbados", "Sealy Phuket"};
// one row per mattress, one column per month
int[][] monthlySales = new int[3][3];
// ask for each month's figure
for (int i = 0; i < mattressNames.length; i++) {
for (int j = 0; j < monthlySales[i].length; j++) {
System.out.print("Enter number of sales for month " + (j + 1)
+ " for " + mattressNames[i] + " mattress: ");
monthlySales[i][j] = input.nextInt();
}
System.out.println();
}
// hand the data to Product
Product product = new Product(mattressNames, monthlySales);
PrintProduct printer = new PrintProduct();
printer.printHeading();
printer.printTotal(product);
printer.printAverage(product);
printer.printMostPopular(product);
input.close();

}
}
