import java.util.ArrayList;
import java.util.Scanner;

public class StockPortfolio {
    ArrayList<Stock> portfolio = new ArrayList<>();
    Scanner ip = new Scanner(System.in);

    public void addStock(){
        System.out.println("Enter the stock name");
        String name = ip.next();
        System.out.println("Enter the number of shares");
        int numberOfShares = ip.nextInt();
        System.out.println("Enter the price per stock");
        int sharePrice = ip.nextInt();
        Stock s1 = new Stock(name, numberOfShares, sharePrice);
        portfolio.add(s1);
        System.out.println("Stock Added Successfully");
    }

    public void printReport(){
        int totalStockPrice=0;
        for(Stock s:portfolio){
            System.out.println(s.name + ' ' + s.stockPrice());
            totalStockPrice+=s.stockPrice();
        }
        System.out.println("The total portfolio value is " + totalStockPrice);
    }
}
