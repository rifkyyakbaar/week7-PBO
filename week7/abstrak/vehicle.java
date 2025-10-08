package week7.abstrak;

abstract class vehicle {
    abstract void move();
}

class car extends vehicle{
    void move(){
        System.out.println("Mobil sedang berjalan");
    };
}

class boat extends vehicle{
    void move(){
        System.out.println("Kapal sedang berjalan");
    };
}
