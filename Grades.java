/**
 * Grade Processing with File 
 *
 * reads sets of integer grades from an input text file. Each set ends with -1.
 * For each set it writes:
 *   - count of A/B/C/D/F
 *   - the high score
 *   - the low score
 *   - the average score (one decimal)
 * If a set contains no grades (only -1), it will write "No grades to average".
 *
 * Methods:
 *   getInFile()  : returns a valid input file path (validated with while pit)
 *   getOutFile() : returns an output file path (no validation)
 *   processFile(in, out): processes the file one line/set at a time
 *
 * Uses only Scanner and PrintWriter (chapter style). All file methods and main
 * declare throws IOException as shown in class slides.
 *
 * @author Omar Asif
 * @version 1.0
 * @since 2025-10-05
 */
import java.util.Scanner;
import java.io.File;
import java.io.PrintWriter;
import java.io.IOException;

public class Grades {

    public static void main(String[] args) throws IOException {
        String inFile = getInFile();
        String outFile = getOutFile();

        processFile(inFile, outFile);

        System.out.println();
        System.out.println("Grade processing completed");
        System.out.println("You can retrieve the output file at, " + outFile);
    }

    /**
     * Asks for an input file name and validates that it exists.
     * Keeps asking until a real file is provided (while pit).
     *
     * @return a path to an existing input file
     * @throws IOException to match course convention for file I/O methods
     */
    public static String getInFile() throws IOException {
        Scanner kb = new Scanner(System.in);
        String path;
        File f;

        System.out.print("Enter the name of the input file (ie input.txt): ");
        path = kb.nextLine();
        f = new File(path);

        while (!f.exists()) {
            System.out.println("Input file not found. Try again.");
            System.out.print("Enter the name of the input file (ie input.txt): ");
            path = kb.nextLine();
            f = new File(path);
        }

        return path;
    }

    /**
     * Asks for an output file name. The file will be created/overwritten.
     *
     * @return a path for the output file
     * @throws IOException to match course convention for file I/O methods
     */
    public static String getOutFile() throws IOException {
        Scanner kb = new Scanner(System.in);
        System.out.print("Enter the name of the output file (ie output.txt): ");
        return kb.nextLine();
    }

    /**
     * Processes the input file one single line at a time. Each line contains zero or
     * more integer grades followed by a -1 sentinell. It will write one report per line.
     *
     * @param inFile  input file path
     * @param outFile output file path
     * @throws IOException for file I/O
     */
    public static void processFile(String inFile, String outFile) throws IOException {
        Scanner in = new Scanner(new File(inFile));
        PrintWriter out = new PrintWriter(outFile);

        int setNum = 1;

        while (in.hasNextLine()) {
            String line = in.nextLine().trim();

            Scanner lineScan = new Scanner(line);

            int total = 0;
            int count = 0;
            int numA = 0, numB = 0, numC = 0, numD = 0, numF = 0;
            int min = 0, max = 0;
            boolean first = true;

            int value = -1;
            if (lineScan.hasNextInt()) {
                value = lineScan.nextInt();
            }

            while (value != -1) {
                if (first) {
                    min = value;
                    max = value;
                    first = false;
                } else {
                    if (value > max) max = value;
                    if (value < min) min = value;
                }

                total += value;
                count++;

                if (value >= 90)      numA++;
                else if (value >= 80) numB++;
                else if (value >= 70) numC++;
                else if (value >= 60) numD++;
                else                  numF++;

                if (lineScan.hasNextInt()) {
                    value = lineScan.nextInt();
                } else {
                    value = -1; // defensive: no sentinel found
                }
            }

            out.println("Set " + setNum + " of grades calculated");
            out.println();

            if (count == 0) {
                out.println("No grades to average");
            } else {
                out.println("Number of As: " + numA);
                out.println();
                out.println("Number of Bs: " + numB);
                out.println();
                out.println("Number of Cs: " + numC);
                out.println();
                out.println("Number of Ds: " + numD);
                out.println();
                out.println("Number of Fs: " + numF);
                out.println();
                out.println("The high score was: " + max);
                out.println();
                out.println("The low score was: " + min);
                out.println();
                double avg = (double) total / count;
                out.printf("The avg score is: %.1f%n", avg);
            }

            out.println();
            setNum++;

            lineScan.close();
        }

        out.close();
        in.close();
    }
}
