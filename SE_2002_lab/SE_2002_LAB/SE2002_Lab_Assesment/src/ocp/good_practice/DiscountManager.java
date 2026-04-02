public class DiscountManager(){
    public setDiscount(DiscountStrategy x){
        return x.apply(price);
    }
}