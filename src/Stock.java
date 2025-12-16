public class Stock {
    String name;
    int numberOfShares, sharePrice;

    public Stock(String name, int numberOfShares, int sharePrice){
        this.name = name;
        this.numberOfShares = numberOfShares;
        this.sharePrice = sharePrice;
    }

    public int stockPrice(){
        return numberOfShares*sharePrice;
    }
}
