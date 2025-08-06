public class BehavToIntCharSum implements BehaviorStrInt {
    public int toInteger(String s) { return s.chars().reduce(0, Integer::sum); }
}
