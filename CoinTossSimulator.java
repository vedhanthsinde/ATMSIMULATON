import java.io.*;

// Write current balance to file
try (FileWriter fw = new FileWriter("account_data.txt")) {
    fw.write("balance=" + balance + "\n");
    System.out.println("Saved balance to account_data.txt");
} catch (IOException e) {
    System.out.println("Error saving data: " + e.getMessage());
}

// Read balance back (on program start)
// This snippet is illustrative; parsing required for production
try (BufferedReader br = new BufferedReader(new FileReader("account_data.txt"))) {
    String line = br.readLine();
    if (line != null && line.startsWith("balance=")) {
        String val = line.substring("balance=".length()).trim();
        balance = Double.parseDouble(val);
    }
} catch (FileNotFoundException e) {
    // first run, file not present - ignore
} catch (IOException e) {
    System.out.println("Error reading data: " + e.getMessage());
}
