package exceptionHandling;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

class DataSource {
	void readFile() throws IOException {
		File f=new File("D://Sample.txt") ;
		FileReader fr=new FileReader (f);
		fr.read();
        fr.close ();
     }
}

public class throwsExample {

	public static void main(String[] args) {
		DataSource obj=new DataSource();
		try {
			obj.readFile();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("rest of code...");
	}
}
