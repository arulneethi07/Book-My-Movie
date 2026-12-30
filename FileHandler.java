import java.io.*;

public class FileHandler {
    private static final String FILE_NAME="movie-data.dat";

    public static DataFile loadData()
    {
        File file=new File(FILE_NAME);
        if(!file.exists()) return new DataFile();

        try{
ObjectInputStream in=new ObjectInputStream(new 
    FileInputStream(file));
    return (DataFile) in.readObject();
        }
        catch(Exception e)
        {
            System.out.println("Could Not Save data");
            return new DataFile();
        }
        
    }
     public static void saveData(DataFile data)
    {
        try{
ObjectOutputStream output=new ObjectOutputStream(new 
    FileOutputStream(FILE_NAME));
      output.writeObject(data);
       output.close(); 
        }
        catch(Exception e)
        {
            System.out.println("Could Not Save data"); 
                      
        }
       
    }
}