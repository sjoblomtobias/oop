package ou1;

import java.util.*;

public class Maze {

    public enum Type {
        START('S'), GOAL('G'), WALL('*'), AIR(' '), UNKNOWN('?');

        private final char character;
        Type(char character) {
            this.character = character;
        }

        public char getCharacter() {
            return this.character;
        }
    }

    private final int rows, cols;
    public Map<Position, Type> map = new HashMap<>();

    public Maze(Scanner scanner) throws Exception {
        List<String> lines = new ArrayList<>();
        while (scanner.hasNextLine()) {
            lines.add(scanner.nextLine());
        }

        this.rows = lines.size();
        this.cols = lines.stream().mapToInt(String::length).max().orElse(-1);

        if (this.getNumColumns() < 0) {
            throw new Exception("Invalid maze, max columns: " + this.getNumColumns() + " should be greater than 0");
        }

        for (int y = 0; y < this.getNumRows(); y++) {
            for (int x = 0; x < this.getNumColumns(); x++) {
                char character = lines.get(y).charAt(x);
                Type type = Arrays.stream(Type.values()).filter(target -> target.getCharacter() == character).findFirst().orElse(Type.UNKNOWN);

                if (type == Type.UNKNOWN) {
                    throw new Exception("Unknown Type of value in maze could not be found. (char=" + character + ")");
                }

                this.map.put(new Position(x, y), type);
            }
        }

        if (!this.map.containsValue(Type.START)) {
            throw new Exception("Start position was not found in maze.");
        }

        if (!this.map.containsValue(Type.GOAL)) {
            throw new Exception("Goal position was not found in maze.");
        }
    }

    public boolean isMoveable(Position pos) {
        return this.map.get(pos) != Type.WALL && (pos.getX() >= 0 && pos.getX() < this.getNumColumns() && pos.getY() >= 0 && pos.getY() < this.getNumRows());
    }

    public boolean isGoal(Position pos) {
        return this.map.get(pos) == Type.GOAL;
    }

    public Position getStart() {
        return this.map.keySet().stream().filter(target -> this.map.get(target) == Type.START).findFirst().orElse(null);
    }

    public int getNumColumns() {
        return this.cols;
    }

    public int getNumRows() {
        return this.rows;
    }

}
