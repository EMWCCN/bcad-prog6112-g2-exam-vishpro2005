
package za.edu.emeris.st10529977.za.com.vishmatressstore;

public class PrintProduct {
    //  every report line is printed from here

    public void printHeading() {
        System.out.println();
        System.out.println("PRODUCT SALES REPORT - 2026");
        System.out.println();
        System.out.println("*****************************************");
    }

    public void printTotal(Product product) {
        System.out.println("TOTAL PRODUCT SALES: " + product.GetTotalProductsSold());
    }
// (int) drops the .0 so it prints 17 like the sample

    public void printAverage(Product product) {
        System.out.println("AVERAGE PRODUCT SALES: " + (int) product.GetAverageProductSold());
    }

    public void printMostPopular(Product product) {
        System.out.println("MOST POPULAR PRODUCT: " + product.GetMostPopularProduct()
                + "(" + product.getTopTotal() + ")");
    }
}
