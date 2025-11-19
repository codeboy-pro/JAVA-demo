// Interface Readable
interface Readable {
    void read();
}

// Interface Writable
interface Writable {
    void write();
}

// Interface Editable extends Readable and Writable
interface Editable extends Readable, Writable {
    void edit();
}

// Another interface Sharable
interface Sharable {
    void share();
}

// Class Document implements Editable
class Document implements Editable {
    public void read() {
        System.out.println("Reading document...");
    }

    public void write() {
        System.out.println("Writing document...");
    }

    public void edit() {
        System.out.println("Editing document...");
    }
}

// Class TextFile extends Document and implements Sharable
class TextFile extends Document implements Sharable {
    public void share() {
        System.out.println("Sharing text file...");
    }
}

// Main class
public class InterfaceDemo_5 {
    public static void main(String[] args) {

        TextFile tf = new TextFile();

        // Testing with instanceof
        System.out.println("Is tf Readable? " + (tf instanceof Readable));
        System.out.println("Is tf Writable? " + (tf instanceof Writable));
        System.out.println("Is tf Editable? " + (tf instanceof Editable));
        System.out.println("Is tf Sharable? " + (tf instanceof Sharable));
        System.out.println("Is tf a Document? " + (tf instanceof Document));
        System.out.println("Is tf a TextFile? " + (tf instanceof TextFile));
    }
}
