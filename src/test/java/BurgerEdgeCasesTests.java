import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import praktikum.Bun;
import praktikum.Burger;
import praktikum.Ingredient;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

@RunWith(MockitoJUnitRunner.class)
public class BurgerEdgeCasesTests {

    @Mock
    private Bun mockBun;

    @Mock
    private Ingredient mockIngredient;

    @InjectMocks
    private Burger burger;

    @Test
    public void testGetPriceWithBunReturnsDoublePrice() {
        when(mockBun.getPrice()).thenReturn(50.0f);
        burger.setBuns(mockBun);

        float actual = burger.getPrice();

        assertEquals(100.0f, actual, 0.001);
    }

    @Test
    public void testGetReceiptWithBunContainsBunName() {
        when(mockBun.getName()).thenReturn("Test bun");
        burger.setBuns(mockBun);

        String actual = burger.getReceipt();

        assertTrue(actual.contains("Test bun"));
    }

    @Test(expected = IndexOutOfBoundsException.class)
    public void testRemoveIngredientWithInvalidIndexThrowsException() {
        burger.removeIngredient(999);
    }

    @Test(expected = IndexOutOfBoundsException.class)
    public void testMoveIngredientWithInvalidIndexThrowsException() {
        burger.moveIngredient(999, 0);
    }

    @Test
    public void testAddNullIngredientIncreasesSize() {
        int initialSize = burger.ingredients.size();

        burger.addIngredient(null);

        assertEquals(initialSize + 1, burger.ingredients.size());
    }

    @Test
    public void testAddNullIngredientStoresNull() {
        burger.addIngredient(null);

        assertNull(burger.ingredients.get(0));
    }

    @Test
    public void testMoveIngredientToSamePositionKeepsElement() {
        burger.addIngredient(mockIngredient);

        burger.moveIngredient(0, 0);

        assertEquals(mockIngredient, burger.ingredients.get(0));
    }

    @Test
    public void testGetPriceWithZeroPriceBunReturnsZero() {
        when(mockBun.getPrice()).thenReturn(0.0f);
        burger.setBuns(mockBun);

        float actual = burger.getPrice();

        assertEquals(0.0f, actual, 0.001);
    }

    @Test
    public void testGetReceiptWithEmptyBunNameNotNull() {
        when(mockBun.getName()).thenReturn("");
        burger.setBuns(mockBun);

        String actual = burger.getReceipt();

        assertNotNull(actual);
    }

    @Test
    public void testGetReceiptWithEmptyBunNameContainsDoubleEquals() {
        when(mockBun.getName()).thenReturn("");
        burger.setBuns(mockBun);

        String actual = burger.getReceipt();

        assertTrue(actual.contains("===="));
    }
}