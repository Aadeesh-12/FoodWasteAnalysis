import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.Reducer;
import java.io.IOException;

public class FoodWasteReducer extends Reducer<Text, Text, Text, Text> {
    public void reduce(Text key, Iterable<Text> values, Context context) throws IOException, InterruptedException {
        double totalWaste = 0;
        double totalLoss = 0;

        for (Text val : values) {
            String[] parts = val.toString().split(",");
            if (parts.length == 2) {
                totalWaste += Double.parseDouble(parts[0]);
                totalLoss += Double.parseDouble(parts[1]);
            }
        }

        context.write(key, new Text("Waste: " + totalWaste + " tons, Loss: $" + totalLoss + "M"));
    }
}

