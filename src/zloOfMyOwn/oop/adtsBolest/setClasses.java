package zloOfMyOwn.oop.adtsBolest;

import java.util.Objects;

public class setClasses
{
    Coords coord1 = new Coords(1,1);
    Coords coord2 = new Coords(5,2);
    Coords coord3 = new Coords(6,5);
    Coords coord4 = new Coords(1,1);

}
class Coords
{
    int x,y;

    public Coords(int x,int y) {
        this.x = x;
        this.y = y;

    }

    @Override
    public String toString() {
        return "Coords{" +
                "x=" + x +
                ", y=" + y +
                '}';
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    @Override
    public boolean equals(Object obj)
    {
        if (this == obj)
        {
            return true;
        }
        if (!(obj instanceof Coords))
        {
            return false;
        }

        Coords compareTs = (Coords) obj;

        return this.x == compareTs.x && this.y == compareTs.y;


    }
}
