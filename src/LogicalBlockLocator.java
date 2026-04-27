import java.util.Scanner;

public class LogicalBlockLocator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a logical block number: ");
        int lbn = scanner.nextInt();

        System.out.print("Enter HD number of cylinders: ");
        int cylinders = scanner.nextInt();

        System.out.print("Enter HD number of tracks: ");
        int tracks = scanner.nextInt();

        System.out.print("Enter HD number of sectors: ");
        int sectors = scanner.nextInt();

        scanner.close();

        int sectorsPerCylinder = tracks * sectors;

        int cylinder = lbn / sectorsPerCylinder;
        int plate    = (lbn % sectorsPerCylinder) / sectors;
        int sector   = lbn % sectors;

        System.out.printf("The logical block number %d is located at < %d , %d , %d>%n",
                lbn, cylinder, plate, sector);
    }
}
