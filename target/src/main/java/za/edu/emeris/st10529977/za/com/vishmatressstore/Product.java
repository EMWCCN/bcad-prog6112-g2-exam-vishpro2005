package za.edu.emeris.st10529977.za.com.vishmatressstore;

// keeps the mattress names and their monthly units, and answers the report questions
public class Product implements IProduct {

    private String[] mattressNames;   // one name per mattress
    private int[][] monthlySales;     // [mattress][month]

    public Product(String[] mattressNames, int[][] monthlySales) {
        this.mattressNames = mattressNames;
        this.monthlySales = monthlySales;
    }

    // add up every number in the 2D array
    @Override
    public int GetTotalProductsSold() {
        int total = 0;
        for (int i = 0; i < monthlySales.length; i++) {
            for (int j = 0; j < monthlySales[i].length; j++) {
                total = total + monthlySales[i][j];
            }
        }
        return total;
    }

    // total divided by 9 (3 mattresses x 3 months)
    @Override
    public double GetAverageProductSold() {
        int count = monthlySales.length * monthlySales[0].length;
        return (double) GetTotalProductsSold() / count;
    }

    // the mattress with the highest 3 month total
    @Override
    public String GetMostPopularProduct() {
        return mattressNames[getTopIndex()];
    }

    // the highest 3 month total itself
    public int getTopTotal() {
        int[] mattressTotals = getMattressTotals();
        return mattressTotals[getTopIndex()];
    }

    // adds up each mattress row and stores the totals in a single array
    private int[] getMattressTotals() {
        int[] mattressTotals = new int[monthlySales.length];
        for (int i = 0; i < monthlySales.length; i++) {
            for (int j = 0; j < monthlySales[i].length; j++) {
                mattressTotals[i] = mattressTotals[i] + monthlySales[i][j];
            }
        }
        return mattressTotals;
    }

    // position of the biggest total
    private int getTopIndex() {
        int[] mattressTotals = getMattressTotals();
        int topIndex = 0;
        for (int i = 1; i < mattressTotals.length; i++) {
            if (mattressTotals[i] > mattressTotals[topIndex]) {
                topIndex = i;
            }
        }
        return topIndex;
    }
}