// Create a class Box with multiple constructors.
// No-argument
// One-argument
// Parameterized constructor
// Calculate & print the volume.

class Box{
    int length,breadth,height;
    Box(){
        length=breadth=height=1;
    }
    Box(int side){
        length=breadth=height=side;
    }
    Box(int l, int b, int h){
        length=l;
        breadth=b;
        height=h;
    }
    int volume(){
        return length*breadth*height;
    }

    void displayVolume(){
        System.out.println("Volume: " + volume());
    }

    public static void main(String[] args) {
        Box b1 = new Box();
        Box b2 = new Box(5);
        Box b3 = new Box(2, 3, 4);

        System.out.println("No-argument constructor:");
        b1.displayVolume();

        System.out.println("One-argument constructor:");
        b2.displayVolume();

        System.out.println("Parameterized constructor:");
        b3.displayVolume();
    }
}