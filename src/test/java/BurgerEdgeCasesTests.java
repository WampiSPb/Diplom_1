import org.junit.Before;
import org.junit.Test;
import praktikum.Bun;
import praktikum.Burger;
import praktikum.Ingredient;
import praktikum.IngredientType;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

public class BurgerEdgeCasesTests {

    private Burger burger;
    private Bun bun;

    @Before
    public void setUp() {
        burger = new Burger();
        bun = new Bun("Тестовая булка", 50.0f);
    }

    // Тест: цена бургера без булки (null)
    @Test(expected = NullPointerException.class)
    public void testGetPriceWithoutBunThrowsException() {
        // Не устанавливаем булку
        burger.getPrice(); // Должен выбросить NullPointerException
    }

    // Тест: получение рецепта без булки
    @Test(expected = NullPointerException.class)
    public void testGetReceiptWithoutBunThrowsException() {
        // Не устанавливаем булку
        burger.getReceipt(); // Должен выбросить NullPointerException
    }

    // Тест: removeIngredient с несуществующим индексом
    @Test(expected = IndexOutOfBoundsException.class)
    public void testRemoveIngredientInvalidIndex() {
        burger.removeIngredient(999); // Несуществующий индекс
    }

    // Тест: moveIngredient с несуществующим индексом
    @Test(expected = IndexOutOfBoundsException.class)
    public void testMoveIngredientInvalidIndex() {
        burger.moveIngredient(999, 0); // Несуществующий индекс
    }

    // Тест: цена бургера с одной булкой и без ингредиентов
    @Test
    public void testGetPriceOnlyBun() {
        burger.setBuns(bun);
        float expectedPrice = bun.getPrice() * 2; // 50 * 2 = 100
        assertEquals(expectedPrice, burger.getPrice(), 0.001);
    }

    // Тест: рецепт с одной булкой и без ингредиентов
    @Test
    public void testGetReceiptOnlyBun() {
        burger.setBuns(bun);
        String expectedReceipt = "(==== Тестовая булка ====)\n" +
                "(==== Тестовая булка ====)\n" +
                "\nPrice: 100,000000\n";
        assertEquals(expectedReceipt, burger.getReceipt());
    }

    // Тест: добавление null ингредиента
    @Test
    public void testAddNullIngredient() {
        burger.addIngredient(null);
        assertEquals(1, burger.ingredients.size());
        assertNull(burger.ingredients.get(0));
    }

    // Тест: перемещение ингредиента на ту же позицию
    @Test
    public void testMoveIngredientToSamePosition() {
        Ingredient ingredient = new Ingredient(IngredientType.FILLING, "Котлета", 100);
        burger.addIngredient(ingredient);
        burger.moveIngredient(0, 0);
        assertEquals(ingredient, burger.ingredients.get(0));
    }
}
