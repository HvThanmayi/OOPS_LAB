abstract class EnergySource {
    int sourceId;
    String sourceName;
    double energyGenerated;

    EnergySource(int id, String name, double energy) {
        sourceId = id;
        sourceName = name;
        energyGenerated = energy;
    }

    abstract double calculateEfficiency();

    void display() {
        System.out.println("ID: " + sourceId);
        System.out.println("Name: " + sourceName);
        System.out.println("Energy generated: " + energyGenerated + " kWh");
        System.out.println("Efficiency: " + calculateEfficiency() + "%");
        System.out.println();
    }
}

class SolarEnergy extends EnergySource {
    SolarEnergy(int id, String name, double energy) {
        super(id, name, energy);
    }

    double calculateEfficiency() {
        return (energyGenerated / 5000) * 100;
    }
}

class WindEnergy extends EnergySource {
    WindEnergy(int id, String name, double energy) {
        super(id, name, energy);
    }

    double calculateEfficiency() {
        return (energyGenerated / 8000) * 100;
    }
}

public class Main3A {
    public static void main(String[] args) {
        System.out.println("Name: H.V.Thanmayi");
        System.out.println("USN: 1WN25CS085");
        EnergySource source;

        source = new SolarEnergy(1, "Solar Panel", 4000);
        source.display();

        source = new WindEnergy(2, "Wind Turbine", 6000);
        source.display();
    }
}