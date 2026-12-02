package Loops;

public class forEach_2 {
    public static void main(String[] args) {
    int[] sales = {500,1200,800,2000,450,1500,300};
    int avg = 0;
    int totalSales = 0;
    int highestSales =sales[0];
    int lowestSales =sales[0];
    int above1000Days = 0;
    for(int sale : sales){
        totalSales += sale;
        if(sale>highestSales){
            highestSales = sale;
        }
         if (sale<lowestSales){
            lowestSales = sale;
        }
        if(sale>1000){
            above1000Days++;
        }
    }
        System.out.println("The total sales is :"+totalSales);
    avg = totalSales/7;
        System.out.println("the avg is :"+totalSales);
    }
}
