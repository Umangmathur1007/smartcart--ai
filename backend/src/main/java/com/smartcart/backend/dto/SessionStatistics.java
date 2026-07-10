package com.smartcart.backend.dto;
public class SessionStatistics {

    private int views;
    private int comparisons;
    private int cartAdds;
    private int coupons;
    private int purchases;
    private int totalEvents;

    public SessionStatistics() {
    }

    public SessionStatistics(int views,
                             int comparisons,
                             int cartAdds,
                             int coupons,
                             int purchases,
                             int totalEvents) {

        this.views = views;
        this.comparisons = comparisons;
        this.cartAdds = cartAdds;
        this.coupons = coupons;
        this.purchases = purchases;
        this.totalEvents = totalEvents;
    }

    public int getViews() {
        return views;
    }

    public void setViews(int views) {
        this.views = views;
    }

    public int getComparisons() {
        return comparisons;
    }

    public void setComparisons(int comparisons) {
        this.comparisons = comparisons;
    }

    public int getCartAdds() {
        return cartAdds;
    }

    public void setCartAdds(int cartAdds) {
        this.cartAdds = cartAdds;
    }

    public int getCoupons() {
        return coupons;
    }

    public void setCoupons(int coupons) {
        this.coupons = coupons;
    }

    public int getPurchases() {
        return purchases;
    }

    public void setPurchases(int purchases) {
        this.purchases = purchases;
    }

    public int getTotalEvents() {
        return totalEvents;
    }

    public void setTotalEvents(int totalEvents) {
        this.totalEvents = totalEvents;
    }
}