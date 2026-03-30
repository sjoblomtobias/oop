package ou1;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RandomRobot {

    private Position position, previousPosition;
    private final Maze maze;

    public RandomRobot(Maze maze) {
        this.maze = maze;
        this.position = maze.getStart();
    }

    public void move() {
        List<Position> available = new ArrayList<>();

        if (this.maze.isMoveable(getPosition().getPosToEast())) {
            available.add(getPosition().getPosToEast());
        }

        if (this.maze.isMoveable(getPosition().getPosToSouth())) {
            available.add(getPosition().getPosToSouth());
        }

        if (this.maze.isMoveable(getPosition().getPosToWest())) {
            available.add(getPosition().getPosToWest());
        }

        if (this.maze.isMoveable(getPosition().getPosToNorth())) {
            available.add(getPosition().getPosToNorth());
        }

        if (available.size() > 1 && this.previousPosition != null) {
            available.remove(this.previousPosition);
        }

        Random random = new Random();
        Position next = available.get(random.nextInt(available.size()));
        this.setPosition(next);
    }

    public Position getPosition() {
        return this.position;
    }

    public void setPosition(Position position) {
        this.previousPosition = this.position;
        this.position = position;
    }

    public boolean hasReachedGoal() {
        return this.maze.isGoal(this.getPosition());
    }

    // TODO: Remove this
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        for (int y = 0; y < this.maze.getNumRows(); y++) {
            for (int x = 0; x < this.maze.getNumColumns(); x++) {

                Position pos = new Position(x, y);

                if (this.getPosition().equals(pos)) {
                    sb.append('R');
                } else if (this.previousPosition != null && this.previousPosition.equals(pos)) {
                    sb.append('P');
                } else {
                    sb.append(this.maze.map.get(pos).getCharacter());
                }
            }
            sb.append('\n');
        }

        return sb.toString();
    }
}
