# Last updated: 12/22/2026, 2:27:36 PM
class Solution:
    def minPrice(self, prices , discounts):
        prices.sort(reverse=True)
        discounts.sort(reverse=True)

        total_price = 0.0
        num_discounts = len(discounts)

        for i, price in enumerate(prices):
            if i < num_discounts:
                total_price += price * (100 - discounts[i]) / 100.0
            else:
                total_price += price
        return total_price

        