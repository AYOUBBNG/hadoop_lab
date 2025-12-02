package edu.ensias.hadoop.hdfslab;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;

public class ReadHDFS {
    public static void main(String[] args) throws IOException {
        if (args.length < 1) {
            System.err.println("Usage: <hdfs_path_to_file>");
            System.exit(1);
        }
        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);

        Path p = new Path(args[0]);
        FSDataInputStream inStream = fs.open(p);
        BufferedReader br = new BufferedReader(new InputStreamReader(inStream));

        String line;
        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }

        inStream.close();
        fs.close();
    }
}
