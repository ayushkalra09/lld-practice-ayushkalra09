package CreationalPatterns.BuilderPattern.Solution;

public class WithBuilderPattern {
    public static void main(String[] args) {
        House house = new House.HouseBuilder("Concrete", "Wood", "Tile")
                                .setGarden(true)
                                .setGarage(false)
                                .build();

        System.out.println(house);
    }
}
