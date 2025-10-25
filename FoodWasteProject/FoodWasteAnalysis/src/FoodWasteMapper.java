import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.Mapper;
import java.io.IOException;

public class FoodWasteMapper extends Mapper<LongWritable, Text, Text, Text> {
    public void map(LongWritable key, Text value, Context context) throws IOException, InterruptedException {
        String line = value.toString();
        String[] fields = line.split(",");

        if (fields[0].equalsIgnoreCase("Country") || fields.length < 5) return;

        String country = fields[0].trim();
        String waste = fields[3].trim();  // Total Waste (Tons)
        String loss = fields[4].trim();   // Economic Loss (Million $)

        context.write(new Text(country), new Text(waste + "," + loss));
    }
}

