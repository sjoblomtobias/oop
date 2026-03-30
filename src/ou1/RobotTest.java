package ou1;

import java.io.File;
import java.util.Scanner;

public class RobotTest {

    public static void main(String[] args) {
        if (args.length != 1) {
            System.err.println("Usage: java RobotTest <maze file>");
            System.exit(1);
        }

        String fileName = args[0];
        System.out.println("Loading Maze from " + fileName);
        File file = new File(fileName);
        if (!file.exists()) {
            System.out.println("File " + fileName + " does not exist");
            System.exit(1);
        }

        Scanner scanner;
        Maze maze;
        try {
            scanner = new Scanner(file);
            maze = new Maze(scanner);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        RandomRobot robot = new RandomRobot(maze);

        int steps = 0;
        System.out.println("Steps: " + steps);
        System.out.println(robot);

        while (!robot.hasReachedGoal()) {
            System.out.println("Position: X: " + robot.getPosition().getX() + ", Y: " + robot.getPosition().getY());
            robot.move();
            steps++;
        }

        System.out.println("Steps: " + steps);
        System.out.println(robot);
    }

}
