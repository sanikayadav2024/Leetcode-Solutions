class Cashier {
    int n;
    int m;
    int discount;
    Map<Integer, Integer> map = new HashMap<>();

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.m = n;
        this.discount = discount;
        for(int i = 0; i < products.length; i++){
            map.put(products[i], prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        double subTotal = 0;
        for(int i = 0 ; i < product.length; i++){
            subTotal += (double)(map.get(product[i])*amount[i]);
        }
        double total = subTotal;
        if(n == 1){
            total = total * ((double)(100 - discount) / 100);
            n = m;
        }else{
            n--;
        }
        return total;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */