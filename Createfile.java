import java.io.File;
import java.io.IOException;

public class CreateFile
{
    public static void main(String[] args)
    {
        File Obj = new File("myfile.txt");
        System.out.println("File created : " + Obj.getName());
    }
}