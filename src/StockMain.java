import java.util.Scanner;

public class StockMain {
    public static void main(String[] args) {
        Scanner ip = new Scanner(System.in);
        System.out.println("Enter the number of stocks");
        int n = ip.nextInt();

        System.out.println("Creating a stock portfolio");
        StockPortfolio p1 = new StockPortfolio();

        for(int i=0;i<n;i++){
            p1.addStock();
        }

        p1.printReport();
    }
}