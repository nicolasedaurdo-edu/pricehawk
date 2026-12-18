package ehb.be.pricehawk.model;

public record PriceStats(
        String product,
        int checks,
        double lowest,
        double highest,
        double average,
        double latest,
        boolean priceDropped
) {

}
