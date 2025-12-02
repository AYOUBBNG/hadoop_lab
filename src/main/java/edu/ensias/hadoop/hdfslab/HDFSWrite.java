package edu.ensias.hadoop.hdfslab;

import java.io.IOException;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;

public class HDFSWrite {
    public static void main(String[] args) throws IOException {
        if (args.length < 1) {
            System.err.println("Usage: <hdfs_path_to_create> [text]");
            System.exit(1);
        }

        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);

        Path p = new Path(args[0]);

        if (!fs.exists(p)) {
            FSDataOutputStream out = fs.create(p);
            out.writeBytes("Bonjour tout le monde !\n");

            if (args.length > 1) {
                out.writeBytes(args[1] + "\n");
            }

            out.close();
        } else {
            System.out.println("File already exists: " + args[0]);
        }

        fs.close();
    }
}
