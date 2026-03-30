package ou1;

import java.util.Objects;

public class Position {

    private final int x, y;

    public Position(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }

    public Position getPosToSouth() {
        return new Position(this.getX(), this.getY() + 1);
    }

    public Position getPosToNorth() {
        return new Position(this.getX(), this.getY() - 1);
    }

    public Position getPosToWest() {
        return new Position(this.getX() - 1, this.getY());
    }

    public Position getPosToEast() {
        return new Position(this.getX() + 1, this.getY());
    }

    @Override
    public boolean equals(Object obj) {
        if  (obj instanceof Position) {
            return obj.hashCode() == this.hashCode();
        }
        return false;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.getX(), this.getY());
    }
}
