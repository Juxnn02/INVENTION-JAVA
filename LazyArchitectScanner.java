//LazyArchitectScanner --- Projects name---//

//You know that perfect room you've built in your head? The one that's impossible to describe with words or clumsy hand gestures?
//
//You say "open-concept," and the architect hears "giant, empty box." You sketch your idea on a napkin, and it looks like a diagram from a true crime documentary. The whole process is a nightmare of trying to translate pure genius from your brain into someone else's.
// Yeah, we got tired of that. This is the LazyArchitect Scanner.
//Here's the deal: You think it. The scanner does the boring part and turns it into an actual, legit house. No talking. No awkward drawings.

public class LazyArchitectScanner {
    private double houseLen;
    private double houseWid;
    private int numberFloors;
    private int numberOfRooms;
    private int numberOfRestrooms;

    private String houseStyle;
    private String houseVibe;
    private String houseColor;
    private String exteriorMaterial;
    private String specialFeature;

    public LazyArchitectScanner(double houseLen, double houseWid, int numberFloors, int numberOfRooms, int numberOfRestrooms, String houseStyle, String houseVibe, String houseColor, String exteriorMaterial, String specialFeature) {
        this.houseLen = houseLen;
        this.houseWid = houseWid;
        this.numberFloors = numberFloors;
        this.numberOfRooms = numberOfRooms;
        this.numberOfRestrooms = numberOfRestrooms;
        this.houseStyle = houseStyle;
        this.houseVibe = houseVibe;
        this.houseColor = houseColor;
        this.exteriorMaterial = exteriorMaterial;
        this.specialFeature = specialFeature;
    }

    public String toString() {
        String houseAttributes =
                "Style: " + houseStyle + "\n" +
                        "Vibe: " + houseVibe + "\n" +
                        "Color: " + houseColor + "\n" +
                        "Exterior Material chosen: " + exteriorMaterial + "\n" +
                        "Dimensions: " + houseLen + " x " + houseWid + " Ft\n" +
                        "Floors: " + numberFloors + "\n" +
                        "Rooms: " + numberOfRooms + "\n" +
                        "Restrooms: " + numberOfRestrooms + "\n" +
                        "Special Feature: " + specialFeature + "\n";
        return houseAttributes;
    }


    public static void main(String[] args) {
        LazyArchitectScanner myHome = new LazyArchitectScanner
                (400.0, 200.0, 2, 6, 4,
                        "Castle", "Modern and Quiet", "Grey",
                        "Cement and Bricks", "Flying pool");


        System.out.println(myHome);

    }
}