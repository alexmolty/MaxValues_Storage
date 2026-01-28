package MaxValue;

public class VarargUtils {
    public static int max(int... values){
        if(values == null || values.length == 0) {
            throw new IllegalArgumentException("No values provided");
        }
        int maxValue = values[0];
        for(int v : values) {
            if(v > maxValue) {
                maxValue = v;
            }
        }
        return maxValue;
    }
}
