import java.util.*;

public class Pass1MacroProcessor {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Data Structures
        Map<String, Integer> MNT = new HashMap<>();
        List<String> MDT = new ArrayList<>();
        List<String> ALA = new ArrayList<>();

        boolean inMacro = false;
        String macroName = "";
        int mdtIndex = 0;

        System.out.println("Enter program lines (type END to finish):");

        while (true) {
            String line = sc.nextLine().trim();

            if (line.equals("END"))
                break;

          
            if (line.equals("MACRO")) {
                inMacro = true;

                
                line = sc.nextLine().trim();
                String header[] = line.split(" ");

                macroName = header[0];          
                MNT.put(macroName, mdtIndex);    

                
                if (header.length > 1) {
                    String params[] = header[1].split(",");
                    for (String p : params)
                        ALA.add(p);
                }
                continue;
            }

            
            if (line.equals("MEND")) {
                MDT.add("MEND");
                mdtIndex++;
                inMacro = false;
                continue;
            }

            
            if (inMacro) {
                MDT.add(line);
                mdtIndex++;
            }
        }

        sc.close();

        System.out.println("\nMNT (Macro Name Table)");
        System.out.println("----------------------");
        for (String name : MNT.keySet())
            System.out.println(name + "\t" + MNT.get(name));

        System.out.println("\nMDT (Macro Definition Table)");
        System.out.println("---------------------------");
        for (int i = 0; i < MDT.size(); i++)
            System.out.println(i + "\t" + MDT.get(i));

        System.out.println("\nALA (Argument List Array)");
        System.out.println("------------------------");
        for (int i = 0; i < ALA.size(); i++)
            System.out.println(i + "\t" + ALA.get(i));
    }
}


/*
MACRO
INCR A,B
LOAD A
ADD B
STORE A
MEND

MACRO
MULT X,Y
LOAD X
MUL Y
STORE X
MEND

START
INCR 5,10
MULT 2,3
END
*/
