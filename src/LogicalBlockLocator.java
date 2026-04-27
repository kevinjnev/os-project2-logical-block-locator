import java.util.Scanner;

public class LogicalBlockLocator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a logical block number: ");
        int blockNumber = scanner.nextInt();

        System.out.print("Enter HD number of cylinders: ");
        int numHDCylinders = scanner.nextInt();

        System.out.print("Enter HD number of tracks per cylinder: ");
        int tracksPerCylinder = scanner.nextInt();

        System.out.print("Enter HD number of sectors per track: ");
        int sectorsPerTrack = scanner.nextInt();

        scanner.close();
        int sectorsPerCylinder = tracksPerCylinder * sectorsPerTrack;

        //The cylinder number is calculated by dividing the block
        //number (which sort of is in sectors) by the number of sectors per cylinder
        int cylinder = blockNumber / sectorsPerCylinder;

        //The plate number is found by taking the leftover and dividing it by the
        //number of sectors per track (track = plate)
        int plate = (blockNumber % sectorsPerCylinder) / sectorsPerTrack;

        //The sector number is the remainder of that last one, which is also just
        //the block number modulo sectorsPerTrack if you want to simplify it. you could also
        //just do "int sector = blockNumber % sectorsPerCylinder % sectorsPerTrack;" if you wanted
        int sector = blockNumber % sectorsPerTrack;

        //I put this check here since the assignment wanted us to get the number of cylinders and
        //we dont really need them to calculate the block number. So it just checks if
        //the cylinder number is valid for however many cylinders the hard disk has.
        if (cylinder >= numHDCylinders) {
            System.out.println("The logical block number given is out of range for the given hard disk.");
            return;
        }

        else {
            //This just gives the output in the format wanted.
            System.out.printf("The logical block number %d is located at < %d , %d , %d>%n",
                blockNumber, cylinder, plate, sector);
            return;
        }

        
        
    }
}
