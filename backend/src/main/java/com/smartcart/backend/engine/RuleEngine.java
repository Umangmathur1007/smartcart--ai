package com.smartcart.backend.engine;

import com.smartcart.backend.dto.ClassificationResponse;
import com.smartcart.backend.dto.SessionStatistics;
import com.smartcart.backend.model.UserEvent;

import java.util.ArrayList;
import java.util.List;

public class RuleEngine {

    public static ClassificationResponse classify(List<UserEvent> events) {

        int views = 0;
        int compares = 0;
        int carts = 0;
        int purchases = 0;
        int coupons = 0;

        List<String> history = new ArrayList<>();

        for (UserEvent event : events) {

            history.add(event.getEventType());

            switch (event.getEventType()) {

                case "VIEW_PRODUCT":
                    views++;
                    break;

                case "COMPARE_PRODUCT":
                    compares++;
                    break;

                case "ADD_TO_CART":
                    carts++;
                    break;

                case "PURCHASE":
                    purchases++;
                    break;

                case "USE_COUPON":
                    coupons++;
                    break;
            }
        }

        SessionStatistics statistics =
                new SessionStatistics(
                        views,
                        compares,
                        carts,
                        coupons,
                        purchases,
                        events.size()
                );

        int browserScore = views * 10;

        int comparerScore =
                compares * 25 +
                        views * 5;

        int discountScore =
                coupons * 30 +
                        carts * 10;

        int cartScore =
                carts * 40 +
                        compares * 10 -
                        purchases * 20;

        int loyalScore =
                purchases * 50 +
                        views * 5;

        List<String> evidence = new ArrayList<>();

        if (views > 0)
            evidence.add("Viewed " + views + " product(s)");

        if (compares > 0)
            evidence.add("Compared " + compares + " product(s)");

        if (carts > 0)
            evidence.add("Added " + carts + " product(s) to cart");

        if (coupons > 0)
            evidence.add("Used " + coupons + " coupon(s)");

        if (purchases > 0)
            evidence.add("Purchased " + purchases + " product(s)");

        String state;
        int confidence;
        String recommendation;

        confidence = Math.max(
                Math.max(browserScore, comparerScore),
                Math.max(discountScore,
                        Math.max(cartScore, loyalScore)));

        if (loyalScore == confidence) {

            state = "Loyal Customer";

            recommendation =
                    "Recommend premium products and reward points.";

        }

        else if (cartScore == confidence && purchases == 0) {

            state = "Cart Abandoner";

            recommendation =
                    "Offer a 10% discount coupon and send cart reminder.";

        }

        else if (discountScore == confidence) {

            state = "Discount Seeker";

            recommendation =
                    "Highlight ongoing offers and limited-time discounts.";

        }

        else if (comparerScore == confidence) {

            state = "Comparer";

            recommendation =
                    "Show product comparison tables and customer reviews.";

        }

        else {

            state = "Browser";

            recommendation =
                    "Recommend trending products.";

        }

        confidence = Math.min(confidence,100);

        return new ClassificationResponse(
                state,
                confidence,
                evidence,
                recommendation,
                history,
                statistics
        );

    }

}