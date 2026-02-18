import javax.swing.*;// This is a package to open up the GUI
import java.util.ArrayList;// This is a package for the array

public class Main {
    public static void main(String[] args) {
        ArrayList<String> votedIDs = new ArrayList<>(); // List to store voted IDs
        int votesSwakopmund = 0;
        int votesWalvisBay = 0;
        int votesRundu = 0;
        int votesOshakati = 0;

        while (true) {
            String input = JOptionPane.showInputDialog(null, "Please enter your ID to start voting:");

            if (input == null || input.equalsIgnoreCase("exit")) {
                break; // We enter a sentinel key word "exit" to terminate the loop
            }

            // Check if the ID is numeric and less than or equal to 15 digits
            if (!input.matches("\\d{1,15}")) {
                JOptionPane.showMessageDialog(null, "Invalid input. Please enter a valid ID (up to 15 digits).");
                continue; // Ask for ID again
            }

            // Pad the ID with leading zeros to make it 15 digits
            String paddedID = String.format("%015d", Long.parseLong(input));

            // Check if this ID has already voted
            if (votedIDs.contains(paddedID)) {// If padded ID is entered
                JOptionPane.showMessageDialog(null, "ID " + paddedID + " has already voted. Please try again.");
                continue; // Ask for a different ID
            } else {
                votedIDs.add(paddedID); // Store the ID in the list

                // Prompt for name
                String name;
                while (true) {
                    name = JOptionPane.showInputDialog(null, "Please enter your name:");
                    if (name != null && name.matches("[a-zA-Z]+")) {
                        break; // Exit loop if valid
                    } else {
                        JOptionPane.showMessageDialog(null, "Invalid name. Please enter letters only.");
                    }
                }

                // Prompt for age
                int age = 0;
                while (true) {  //Infinite loop, so will only break out if a valid input in entered
                    String ageInput = JOptionPane.showInputDialog(null, "Please enter your age:");
                    try { //Basically converts the string data into an integer
                        age = Integer.parseInt(ageInput);
                        if (age < 18) {
                            JOptionPane.showMessageDialog(null, "You must be older than 18 to vote. Please try again.");
                            votedIDs.remove(paddedID); // Remove the ID
                            break; // Exit the age prompt loop to re-enter ID
                        } else {
                            break; // Exit loop if valid
                        }
                    } catch (NumberFormatException e) {  //Handles the error the exception
                        JOptionPane.showMessageDialog(null, "Invalid age. Please enter a numeric value.");
                    }
                }

                // If age was valid, store the ID
                if (age >= 18) {
                    JOptionPane.showMessageDialog(null, "You are eligible to vote!");

                    while (true) { // Loop for voting options until a valid choice is made
                        String message = "Here is some insight about each town:\n\n" +
                                "1: Swakopmund is situated at the edge of the Namib Desert and is the fourth largest population centre in Namibia.\nSwakopmund is a popular beach resort and characterized by 19th century German colonial architecture.\nThe city was founded in 1892 as the main harbour for German South West Africa.\n\n" +
                                "2: Walvis Bay is the third largest town of Namibia and its only deep-sea harbour.\nBetween 55,000 and 65,000 people live in Walvis Bay depending on seasonal workers for the dominant fishing industry.\nAs the water of the coastal area is very clean Walvis Bay is known for its high quality fish, oysters, rock lobsters, etc.\n\n" +
                                "3: Rundu is the capital and largest city of the Kavango-East Region in northern Namibia.\nIt lies on the border with Angola on the banks of the Kavango River about 1,000 metres (3,300 feet) above sea level.\nRundu's population is growing rapidly. The 2001 census counted 36,964 inhabitants and for the 2011 census it has climbed to 63,430.\n\n" +
                                "4: Oshakati is a town in northern Namibia.\nIt is the regional capital of the Oshana Region and one of Namibia's largest cities both by population and as an economic center.\nOshakati was founded in July 1966 and proclaimed a town in 1992.\n\n" +
                                "Where would you like NUST to build their next campus?";

                        String choiceInput = JOptionPane.showInputDialog(null, message);
                        int voteChoice;
                        try {
                            voteChoice = Integer.parseInt(choiceInput);
                        } catch (NumberFormatException e) {
                            JOptionPane.showMessageDialog(null, "Invalid choice. Please choose a number between 1 and 4.");
                            continue; // Ask for choice again
                        }

                        switch (voteChoice) {
                            case 1:
                                votesSwakopmund++;
                                break;
                            case 2:
                                votesWalvisBay++;
                                break;
                            case 3:
                                votesRundu++;
                                break;
                            case 4:
                                votesOshakati++;
                                break;
                            default:
                                JOptionPane.showMessageDialog(null, "Invalid choice. Please choose a number between 1 and 4.");
                                continue; // Ask for choice again
                        }

                        JOptionPane.showMessageDialog(null, "Thank you for voting, " + name + ", you have voted for " + (voteChoice == 1 ? "Swakopmund" : voteChoice == 2 ? "Walvis Bay" : voteChoice == 3 ? "Rundu" : "Oshakati") + ".");
                        JOptionPane.showMessageDialog(null, "You have reached the end of your vote.");
                        break; // Exit the voting options loop
                    }
                }
            }
        }

        // Display total votes after exiting
        String resultMessage = "Total Votes:\n" +
                "Swakopmund: " + votesSwakopmund + "\n" +
                "Walvis Bay: " + votesWalvisBay + "\n" +
                "Rundu: " + votesRundu + "\n" +
                "Oshakati: " + votesOshakati;
        JOptionPane.showMessageDialog(null, resultMessage);
    }
}
