public class Main {  // change Task3 to Main

    public static void main(String[] args) {

        int amountOfBricks = 91;
        System.out.println("Total number of Lego bricks: " + amountOfBricks);

        int containerCapacity = 6;
        System.out.println("Each container holds: " + containerCapacity + " bricks");

        int fullContainers = amountOfBricks / containerCapacity;
        System.out.println("Number of FULL containers: " + fullContainers);

        int leftoverBricks = amountOfBricks % containerCapacity;
        System.out.println("Leftover bricks in the non-full container: " + leftoverBricks);

        int totalContainers;
        if (leftoverBricks > 0) {
            totalContainers = fullContainers + 1;
        } else {
            totalContainers = fullContainers;
        }
        System.out.println("Total containers needed (full + not full): " + totalContainers);
    }
}