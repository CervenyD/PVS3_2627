package zloOfMyOwn.oop.adtsBolest;
import oop.adts.QueueRacing;

import java.util.LinkedList;
import java.util.Queue;
public class CarsQueue
{
    static final int LAP_COUNT = 10;
    public static void main(String[] args)
    {
        //final int LAP_COUNT = 10;
        Queue<ElectroCar> cars = new LinkedList<>();
        cars.add(new ElectroCar("Tesla", 100, 25, 30));
        cars.add(new ElectroCar("Porsche", 120, 35, 45));
        cars.add(new ElectroCar("BMW", 80, 15, 20));
        cars.add(new ElectroCar("Audi", 90, 20, 35));
        cars.add(new ElectroCar("Hyundai", 60, 10, 15));
        cars.add(new ElectroCar("Mercedes", 110, 30, 50));

        //for (int i = 0;i< LAP_COUNT; i++)
        while(!cars.isEmpty());
        {
            ElectroCar firstt = cars.poll();
            if (firstt.getBattCapacity() >= firstt.getConsumption()) {
                firstt.setBattCapacity(firstt.getBattCapacity() - firstt.getConsumption());
                firstt.setLapCount(firstt.getLapCount() + 1);
            }

            else
            {
                firstt.charge();
            }
            cars.offer(firstt);

        }









    }
}
class ElectroCar
{
    private String name;
    private int battCapacity;
    private int consumption;
    private int chargingSpeed;

    private int lapCount;

    private final int MAX_BATT_CAPACITY;
    public ElectroCar(String name, int battCapacity, int consumption, int chargingSpeed)
    {
        this.name = name;
        this.battCapacity = battCapacity;
        this.consumption = consumption;
        this.chargingSpeed = chargingSpeed;

        MAX_BATT_CAPACITY = battCapacity;
    }
    public void setBattCapAgain(int batCap)
    {
        if (batCap > MAX_BATT_CAPACITY)
        {
            this.battCapacity = MAX_BATT_CAPACITY;
        } else if (batCap < MAX_BATT_CAPACITY)
        {

        }
    }

    public int getLapCount() {
        return lapCount;
    }

    public void setLapCount(int lapCount) {
        this.lapCount = lapCount;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getBattCapacity() {
        return battCapacity;
    }

    public void setBattCapacity(int battCapacity) {
        this.battCapacity = battCapacity;
    }

    public int getConsumption() {
        return consumption;
    }

    public void setConsumption(int consumption) {
        this.consumption = consumption;
    }

    public int getChargingSpeed() {
        return chargingSpeed;
    }

    public void setChargingSpeed(int chargingSpeed) {
        this.chargingSpeed = chargingSpeed;
    }

    public int get_max_batt_capacity()
    {
        return MAX_BATT_CAPACITY;
    }

    @Override
    public String toString()
    {
        return "ElectroCar{" +
                "name='" + name + '\'' +
                ", battCapacity=" + battCapacity +
                ", consumption=" + consumption +
                ", chargingSpeed=" + chargingSpeed +
                '}';
    }

    public void charge()
    {
        int remaininLapz = CarsQueue.LAP_COUNT - lapCount;
        battCapacity = Math.min(remaininLapz * chargingSpeed, MAX_BATT_CAPACITY);

    }
    public void drive()
    {
        this.battCapacity = Math.max(0,this.battCapacity-this.consumption);
        this.lapCount++;
    }
    /*public boolean canDrive()
    {
        return this.getBattCapacity()  - this.;
    }*/
}