// Interface
interface PlayableObjects {
    void playSound();
}

// Superclass Instrument
class Instrument {
    void show() {
        System.out.println("This is a musical instrument.");
    }
}

// Guitar extending Instrument and implementing interface
class Guitar extends Instrument implements PlayableObjects {
    public void playSound() {
        System.out.println("Guitar sound: Strum Strum");
    }
}

// ElectricGuitar extending Guitar and implementing interface
class ElectricGuitar extends Guitar implements PlayableObjects {
    public void playSound() {
        System.out.println("Electric Guitar sound: Heavy Metal Riff!");
    }
}

// Piano extending Instrument
class Piano extends Instrument {
    void playKeys() {
        System.out.println("Piano keys played.");
    }
}

// ElectricPiano extending Piano and implementing interface
class ElectricPiano extends Piano implements PlayableObjects {
    public void playSound() {
        System.out.println("Electric Piano sound: Soft Synth Melody.");
    }
}

// Main class
public class PlayDemo_4 {
    public static void main(String[] args) {

        // Interface references
        PlayableObjects obj1 = new ElectricGuitar();
        PlayableObjects obj2 = new ElectricPiano();

        // Calling interface method
        obj1.playSound();
        obj2.playSound();
    }
}
