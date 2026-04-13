import java.util.Scanner;

//- At least one repeated value
//- At least one negative or zero value

public class Activity1 {
    public static void main(String [] args) {
        Scanner input = new Scanner(System.in);

        int InputAmmount = 0, DataSum = 0, Average = 0, Highest, Lowest, SearchQuery, SearchOccurances = 0;

        while (InputAmmount < 3 || InputAmmount > 10) {
            System.out.print("How many numbers you want to enter? (3-10 only)\n>>");

            InputAmmount = input.nextInt();
        }

        int[] dataset = new int[InputAmmount];

        // Koishi's first init solution
        System.out.print("Enter Index: " + 0 + " number \n>>");
        dataset[0] = input.nextInt();
        Highest = dataset[0];
        Lowest = dataset[0];


        for (int i = 1; i < dataset.length; i++) {
            System.out.print("Enter Index: " + i + " number \n>>");
            dataset[i] = input.nextInt();
        }

        System.err.println("Indexes:");

        // Koishi's Highest lowest and index print
        for (int i = 0; i < dataset.length; i++) {
            System.out.println("Dataset Index: " + i + " is: " + dataset[i]);
            DataSum += dataset[i];

            if (Highest < dataset[i]) {
                Highest = dataset[i];
            }

            if (Lowest > dataset[i]) {
                Lowest = dataset[i];
            }
        }

        // Koishi's average calculator (\mu = \frac{\sum x}{n})
        Average = DataSum / dataset.length;

        System.out.println("\nSimple Data science output:");

        System.out.println("Sum of dataset is: " + DataSum);
        System.out.println("Average of dataset is: " + Average);
        System.out.println("Highest value of dataset is: " + Highest);
        System.out.println("Lowest value of dataset is: " + Lowest);

        // Search
        System.out.print("Enter a number to search\n>>");

        SearchQuery = input.nextInt();

        for (int i = 0; i < dataset.length; i++) {
            if (dataset[i] == SearchQuery) {
                SearchOccurances =+1;
                System.out.println("Search " + SearchQuery + " found in dataset index: " + i);
            }
        }

        if (SearchOccurances == 0){
            System.out.println("No such thing as " + SearchQuery + " in dataset.");
        } else {
            System.out.println("Search Occurances: " + SearchOccurances);
        }
        input.close();
    }
}