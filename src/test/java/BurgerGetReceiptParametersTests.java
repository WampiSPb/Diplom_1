import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.mockito.Mockito;
import praktikum.Bun;
import praktikum.Burger;
import praktikum.Ingredient;
import praktikum.IngredientType;

import java.util.Arrays;
import java.util.Collection;

import static org.junit.Assert.assertEquals;
import static praktikum.IngredientType.*;

@RunWith(Parameterized.class)
public class BurgerGetReceiptParametersTests {

    private final Bun stubBun;
    private final Ingredient[] stubIngredients;
    private final String expectedReceipt;

    public BurgerGetReceiptParametersTests(Bun stubBun, Ingredient[] stubIngredients, String expectedReceipt) {
        this.stubBun = stubBun;
        this.stubIngredients = stubIngredients;
        this.expectedReceipt = expectedReceipt;
    }

    /**
     * Создаёт стаб для булочки с заданным именем и ценой.
     */
    private static Bun createStubBun(String nameBun, float price) {
        Bun bun = Mockito.mock(Bun.class);
        Mockito.when(bun.getPrice()).thenReturn(price);
        Mockito.when(bun.getName()).thenReturn(nameBun);
        return bun;
    }

    /**
     * Создаёт стаб для ингредиента с заданным типом, именем и ценой.
     */
    private static Ingredient createStubIngredient(IngredientType type, String nameIngredient, float price) {
        Ingredient ingredient = Mockito.mock(Ingredient.class);
        Mockito.when(ingredient.getPrice()).thenReturn(price);
        Mockito.when(ingredient.getType()).thenReturn(type);
        Mockito.when(ingredient.getName()).thenReturn(nameIngredient);
        return ingredient;
    }

    /**
     * Нормализует строку чека: убирает лишние пробелы внутри скобок.
     */
    private static String normalizeWhitespace(String s) {
        // Заменяем последовательности пробелов внутри (==== ... ====) на один пробел
        return s.replaceAll("\\(====\\s+====\\)", "(==== ====)");
    }

    @Parameterized.Parameters(name = "Тест {index}")
    public static Collection<Object[]> getData() {
        return Arrays.asList(new Object[][]{
                // 1. Без ингредиентов
                {
                        createStubBun("Пшеничная", 50.0f),
                        new Ingredient[]{},
                        "(==== Пшеничная ====)\n" +
                                "(==== Пшеничная ====)\n" +
                                "\nPrice: 100.000000\n"
                },

                // 2. Один ингредиент (начинка)
                {
                        createStubBun("Пшеничная", 50.0f),
                        new Ingredient[]{createStubIngredient(FILLING, "Котлета", 70)},
                        "(==== Пшеничная ====)\n" +
                                "= filling Котлета =\n" +
                                "(==== Пшеничная ====)\n" +
                                "\nPrice: 170.000000\n"
                },

                // 3. Два ингредиента (начинка + соус)
                {
                        createStubBun("Пшеничная", 50.0f),
                        new Ingredient[]{
                                createStubIngredient(FILLING, "Котлета", 70),
                                createStubIngredient(SAUCE, "Кетчунез", 35)
                        },
                        "(==== Пшеничная ====)\n" +
                                "= filling Котлета =\n" +
                                "= sauce Кетчунез =\n" +
                                "(==== Пшеничная ====)\n" +
                                "\nPrice: 205.000000\n"
                },

                // 4. Три ингредиента (две начинки + соус)
                {
                        createStubBun("Пшеничная", 50.0f),
                        new Ingredient[]{
                                createStubIngredient(FILLING, "Котлета", 70),
                                createStubIngredient(FILLING, "Сыр", 55),
                                createStubIngredient(SAUCE, "Кетчунез", 35)
                        },
                        "(==== Пшеничная ====)\n" +
                                "= filling Котлета =\n" +
                                "= filling Сыр =\n" +
                                "= sauce Кетчунез =\n" +
                                "(==== Пшеничная ====)\n" +
                                "\nPrice: 260.000000\n"
                },

                // 5. Граничный случай: пустое имя булки
                {
                        createStubBun("", 0f),
                        new Ingredient[]{},
                        "(==== ====)\n" +
                                "(==== ====)\n" +
                                "\nPrice: 0.000000\n"
                },

                // 6. Граничный случай: булка с длинным именем
                {
                        createStubBun("Супер-пупер длинное название булочки с отрубями", 100f),
                        new Ingredient[]{},
                        "(==== Супер-пупер длинное название булочки с отрубями ====)\n" +
                                "(==== Супер-пупер длинное название булочки с отрубями ====)\n" +
                                "\nPrice: 200.000000\n"
                },

                // 7. Ингредиенты только типа SAUCE
                {
                        createStubBun("Белая", 30f),
                        new Ingredient[]{
                                createStubIngredient(SAUCE, "Майонез", 25),
                                createStubIngredient(SAUCE, "Горчица", 15)
                        },
                        "(==== Белая ====)\n" +
                                "= sauce Майонез =\n" +
                                "= sauce Горчица =\n" +
                                "(==== Белая ====)\n" +
                                "\nPrice: 100.000000\n"
                },

                // 8. Ингредиенты только типа FILLING
                {
                        createStubBun("Чёрная", 40f),
                        new Ingredient[]{
                                createStubIngredient(FILLING, "Бекон", 80),
                                createStubIngredient(FILLING, "Яйцо", 30)
                        },
                        "(==== Чёрная ====)\n" +
                                "= filling Бекон =\n" +
                                "= filling Яйцо =\n" +
                                "(==== Чёрная ====)\n" +
                                "\nPrice: 190.000000\n"
                },

                // 9. Нулевая цена булки
                {
                        createStubBun("Бесплатная булка", 0f),
                        new Ingredient[]{},
                        "(==== Бесплатная булка ====)\n" +
                                "(==== Бесплатная булка ====)\n" +
                                "\nPrice: 0.000000\n"
                },

                // 10. Очень дорогая булка
                {
                        createStubBun("Золотая булка", 10000f),
                        new Ingredient[]{},
                        "(==== Золотая булка ====)\n" +
                                "(==== Золотая булка ====)\n" +
                                "\nPrice: 20000.000000\n"
                }
        });
    }

    @Test
    public void getReceiptBurgerTest() {
        Burger burger = new Burger();
        burger.setBuns(stubBun);
        for (Ingredient ingredient : stubIngredients) {
            burger.addIngredient(ingredient);
        }
        String actualReceipt = burger.getReceipt();

        // Нормализуем оба результата
        String normalizedActual = actualReceipt
                .replaceAll("\\r\\n|\\r", "\n")
                .replace(',', '.');

        String normalizedExpected = expectedReceipt
                .replaceAll("\\r\\n|\\r", "\n")
                .replace(',', '.');

        // Нормализуем пробелы внутри скобок для теста с пустым именем
        normalizedActual = normalizeWhitespace(normalizedActual);
        normalizedExpected = normalizeWhitespace(normalizedExpected);

        assertEquals("Рецепт бургера не совпадает с ожидаемым",
                normalizedExpected,
                normalizedActual);
    }
}