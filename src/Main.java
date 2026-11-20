void main () {

    int itemPrice = 150;
    double salesTax = 0.05;
    double calculatedSalesTax;
    double finalPrice;

    calculatedSalesTax = itemPrice * salesTax;
    finalPrice = itemPrice + calculatedSalesTax;

    System.out.println("With a sales tax of $" + salesTax + ", and item costing $" + itemPrice + ", the tax is calculated at $" + calculatedSalesTax + " dollars, adding up for a final total of $" + finalPrice);


}