package ge.edu.ug.patterns.behavioral.strategy.omlet;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KitchenTest {

    @Test
    void testCookOmlet() {

        CuisineStyle japaneseCuisine = new JapaneseCuisine();
        CuisineStyle frenchCuisine = new FrenchCuisine();

        Kitchen kitchen = new Kitchen(japaneseCuisine);

        kitchen.cookOmlet();
        System.out.println("\n---\n");
        kitchen.cookDumplings();
    }

}
