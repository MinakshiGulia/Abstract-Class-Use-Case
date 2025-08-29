package PackageAbs;

public class Sample {
    Sample display() {
        return this; // Returning current instance
    }

    void show() {
        System.out.println("Current object returned");
    }

    public static void main(String[] args) {
        new Sample().display().show();
    }
}