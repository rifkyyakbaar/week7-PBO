package week7.abstrak.Latihan;

abstract class Employe {
    String name;
    double salary;

    Employe(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    abstract double calculateBonus();

    class Manager extends Employe {
        Manager(String name, double salary) {
            super(name, salary);
        }

        double calculateBonus() {
            return salary * 0.20;
        }
    }

    class Staff extends Employe {
        Staff(String name, double salary) {
            super(name, salary);
        }

        double calculateBonus() {
            return salary * 0.10;
        }
    }
}