package edu.ensias.hadoop.hdfslab;

import java.io.IOException;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;

public class HadoopFileStatus {
    public static void main(String[] args) {
        if (args.length < 3) {
            System.err.println("Usage: <hdfs_dir> <file_name> <new_name>");
            System.exit(1);
        }
        try {
            Configuration conf = new Configuration();
            FileSystem fs = FileSystem.get(conf);

            Path filepath = new Path(args[0] + "/" + args[1]);

            if (!fs.exists(filepath)) {
                System.out.println("File does not exist!");
                System.exit(1);
            }

            FileStatus status = fs.getFileStatus(filepath);

            System.out.println("File Name: " + filepath.getName());
            System.out.println("File Size: " + status.getLen() + " bytes");
            System.out.println("File Owner: " + status.getOwner());
            System.out.println("Permissions: " + status.getPermission());
            System.out.println("Replication: " + status.getReplication());
            System.out.println("Block Size: " + status.getBlockSize());

            BlockLocation[] blocks = fs.getFileBlockLocations(status, 0, status.getLen());
            for (BlockLocation block : blocks) {
                System.out.println("\nBlock offset: " + block.getOffset());
                System.out.println("Block length: " + block.getLength());
                System.out.print("Block hosts: ");
                for (String host : block.getHosts()) {
                    System.out.print(host + " ");
                }
                System.out.println();
            }

            fs.rename(filepath, new Path(args[0] + "/" + args[2]));
            fs.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
