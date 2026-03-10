public class LegoContainers {

    public static void main(String[] args) {

        int amountOfBricks = 73;
        int containerCapacity = 8;

        int fullContainers = amountOfBricks / containerCapacity;
        int remainingBricks = amountOfBricks % containerCapacity;
        int totalContainers;

        if (remainingBricks > 0) {
            totalContainers = fullContainers + 1;
        } else {
            totalContainers = fullContainers;
        }

        System.out.println("Total bricks: " + amountOfBricks);
        System.out.println("Container capacity: " + containerCapacity);
        System.out.println("Full containers: " + fullContainers);
        System.out.println("Total containers needed: " + totalContainers);
        System.out.println("Bricks in not-full container: " + remainingBricks);
    }
}