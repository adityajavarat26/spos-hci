import java.util.*;
import java.util.regex.*;

public class MacroProcessor2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<String, Integer> MNT = new LinkedHashMap<>();
        List<String> MDT = new ArrayList<>();
        Map<String, List<String>> ALA = new LinkedHashMap<>();
        List<String> intermediate = new ArrayList<>();

        System.out.println("Enter source program (type END to stop):");
        boolean inMacro = false;
        String currentMacro = null;
        int mdtIndex = 0;

        while (true) {
            String line = sc.nextLine().trim();
            if (line.equalsIgnoreCase("END")) break;
            if (line.equalsIgnoreCase("MACRO")) {
                inMacro = true;
                String header = sc.nextLine().trim();
                String[] parts = header.split("\\s+", 2);
                currentMacro = parts[0];
                MNT.put(currentMacro, mdtIndex);
                List<String> formals = new ArrayList<>();
                if (parts.length > 1) {
                    String[] params = parts[1].split(",");
                    for (String p : params) formals.add(p.trim());
                }
                ALA.put(currentMacro, formals);
                continue;
            }
            if (inMacro) {
                if (line.equalsIgnoreCase("MEND")) {
                    MDT.add("MEND");
                    mdtIndex++;
                    inMacro = false;
                    currentMacro = null;
                } else {
                    MDT.add(line);
                    mdtIndex++;
                }
            } else {
                intermediate.add(line);
            }
        }

        System.out.println("\nMNT:");
        for (Map.Entry<String,Integer> e : MNT.entrySet())
            System.out.println(e.getKey() + " -> " + e.getValue());

        System.out.println("\nMDT:");
        for (int i = 0; i < MDT.size(); i++)
            System.out.println(i + " " + MDT.get(i));

        System.out.println("\nALA:");
        for (Map.Entry<String,List<String>> e : ALA.entrySet())
            System.out.println(e.getKey() + " -> " + e.getValue());

        System.out.println("\nIntermediate Code:");
        for (String s : intermediate) System.out.println(s);

        System.out.println("\nExpanded Code:");
        for (String src : intermediate) {
            String[] tokens = src.split("\\s+", 2);
            String first = tokens[0];
            if (MNT.containsKey(first)) {
                String actualPart = tokens.length > 1 ? tokens[1].trim() : "";
                String[] actuals = actualPart.isEmpty() ? new String[0] : actualPart.split("\\s*,\\s*");
                List<String> formals = ALA.get(first);
                int idx = MNT.get(first);
                while (idx < MDT.size() && !MDT.get(idx).equalsIgnoreCase("MEND")) {
                    String body = MDT.get(idx);
                    for (int i = 0; i < formals.size(); i++) {
                        String f = formals.get(i);
                        String a = i < actuals.length ? actuals[i] : "";
                        body = body.replaceAll(Pattern.quote(f), Matcher.quoteReplacement(a));
                    }
                    System.out.println(body);
                    idx++;
                }
            } else System.out.println(src);
        }
        sc.close();
    }
}
 
/*
MACRO
ADDNUM &A,&B
LOAD &A
ADD &B
MEND
START
MOV R1,=5
ADDNUM X,Y
END
 */