package za.edu.emeris.st10529977.za.com.vishmatressstore;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// unit tests for the Product class using the sample sales data
public class ProductTest {

    private String[] names = {"Cozy Nights Monarch", "Restonic Barbados", "Sealy Phuket"};
    private int[][] sales = {
        {25, 18, 20},
        {15, 10, 12},
        {18, 15, 20}
    };

    // checks that GetTotalProductsSold adds up all 9 sales correctly
    @Test
    public void GetTotalProductSales_WithValidData_ReturnsCorrectValue() {
        Product testProduct = new Product(names, sales);
        assertEquals(153, testProduct.GetTotalProductsSold());
    }

    // checks that GetAverageProductSold returns the right average
    @Test
    public void GetAverageSales_WithValidData_ReturnsCorrectValue() {
        Product testProduct = new Product(names, sales);
        // 153 / 9 = 17
        assertEquals(17.0, testProduct.GetAverageProductSold(), 0.01);
    }
}