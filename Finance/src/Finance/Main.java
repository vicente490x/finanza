package Finance;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Main {

	public static void main(String[] args) {
		
		String pasthofurn = args[0]; 
        String line = "";
        String separator = ";";
		
        try (BufferedReader br = new BufferedReader(new FileReader(pasthofurn))) {
            int amountEUR = 0;
            int amountUSD = 0;
            // int amount = 0;
        	while ((line = br.readLine()) != null) {
            	if (line.trim().isEmpty() | line.startsWith("yyyy")) {
                    continue; 
                }
                String[] itemData = line.split(separator);
                if (itemData[3].toLowerCase().equals(args[1].toLowerCase())){
                	System.out.println(line);
                	//amount += Integer.parseInt(itemData[6]);
                	
                	if (itemData[7].equals("EUR")) {
                		amountEUR += Integer.parseInt(itemData[6]);
                	} 
                	else if (itemData[7].equals("USD")) {
                		amountUSD += Integer.parseInt(itemData[6]);
                	}
                	
                }
            }
            // System.out.println("\nPer lo strumento " + args[1] + " l'amount complessivo e' di " + amount + ".");
            System.out.println("\nPer lo strumento " + args[1] + " l'amount complessivo e' di " + amountEUR + "€ e " + amountUSD + "$.");
		} catch (IOException e) {
            System.out.println("Errore nella lettura del file.");
            e.printStackTrace();
		}

	}

}
