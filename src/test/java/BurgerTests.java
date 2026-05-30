import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import praktikum.Bun;
import praktikum.Burger;
import praktikum.Ingredient;

import java.util.List;

import static org.junit.Assert.assertSame;
import static org.mockito.Mockito.*;

@RunWith(MockitoJUnitRunner.class)
public class BurgerTests {

    @Mock
    private Bun mockBun;

    @Mock
    private Ingredient mockIngredient;

    @Mock
    private List<Ingredient> mockIngredients;

    @InjectMocks
    private Burger burger;

    @Test
    public void testSetBunsAssignsBunToField() {
        burger.setBuns(mockBun);

        assertSame(mockBun, burger.bun);
    }

    @Test
    public void testAddIngredientCallsAddOnIngredientsList() {
        burger.addIngredient(mockIngredient);

        verify(mockIngredients, times(1)).add(mockIngredient);
    }

    @Test
    public void testRemoveIngredientCallsRemoveOnIngredientsList() {
        burger.removeIngredient(1);

        verify(mockIngredients, times(1)).remove(1);
    }

    @Test
    public void testMoveIngredientCallsRemoveOnSourceIndex() {
        burger.moveIngredient(2, 8);

        verify(mockIngredients, times(1)).remove(2);
    }

    @Test
    public void testMoveIngredientCallsAddOnDestinationIndex() {
        when(mockIngredients.remove(2)).thenReturn(mockIngredient);

        burger.moveIngredient(2, 8);

        verify(mockIngredients, times(1)).add(8, mockIngredient);
    }
}