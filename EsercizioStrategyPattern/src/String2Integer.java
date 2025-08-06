/**public class String2Integer {
    private String s;

    public String2Integer(String s) { this.s = s; }

    public int toParsedInteger() { return Integer.parseInt(s); }
    public int toIntegerSize() { return s.length(); }
    public int toIntegerCharSum() { return s.chars().reduce(0, (x, y) -> x+y);
}

 ESERCIZIO: modificare la classe in maniera che da rendere dinamico il
 comportamento di trasformazione di una stringa in intero (Strategy Pattern)

 */

public class String2Integer {
    private String s;

    BehaviorStrInt behavior;

    public String2Integer(String s, BehaviorStrInt behavior) {
        this.s = s;
        this.behavior = behavior;
    }

    public int toInteger() { return behavior.toInteger(s); }
}
