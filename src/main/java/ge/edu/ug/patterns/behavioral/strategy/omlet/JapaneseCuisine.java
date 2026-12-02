package ge.edu.ug.patterns.behavioral.strategy.omlet;

public class JapaneseCuisine implements CuisineStyle {
    @Override
    public void cookOmlet() {
        System.out.println("Cooking Japanese Omlet with rice and seaweed");
    }

    @Override
    public void cookDumplings() {
        System.out.println("Cooking Japanese Dumplings with shrimps and seaweed");
    }
}
