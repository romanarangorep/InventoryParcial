import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

class InventoryItemTest {

    private InventoryItem item;

    @BeforeEach
    void setUp() {
        
        item = new InventoryItem("Mouse", 10, 500.0);
    }

    @Test
    void testConstructor() {
        assertEquals("Mouse", item.getName());
        assertEquals(10, item.getQuantity());
        assertEquals(500.0, item.getPrice());
    }

    @Test
    void testAddStock() {
        item.addStock(3);
        assertEquals(13, item.getQuantity());
    }

    @Test
    void testSell(){
        item.sell(3);
        assertEquals(7, item.getQuantity());
    }

    @Test
    void testTotalValue(){
        assertEquals(5000.0, item.totalValue());
    }

    @Test
    void testConstructorNegativePrice() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new InventoryItem("Mouse",10, -10.0);
        });
        assertEquals("Price cannot be negative", exception.getMessage());
    }

    @Test
    void testConstructorNegativeQuantity() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new InventoryItem("Mouse",-10, 10.0);
        });
        assertEquals("Quantity cannot be negative", exception.getMessage());
    }
    
    @Test
    void addStockNegative() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            item.addStock(-1);
        });
        assertEquals("Amount must be positive", exception.getMessage());
    }

    @Test
    void SellNegative() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            item.sell(-1);
        });
        assertEquals("Amount must be positive", exception.getMessage());
    }

    @Test
    void SellUpper() {
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            item.sell(12);
        });
        assertEquals("Not enough stock", exception.getMessage());
    }



    
}