# Decorator + Strategy (Nguyễn Hữu Thiện)

- `OrderPrice`: Component; `BaseOrder`: ConcreteComponent (reads ShoppingCart.total()).
- `OrderDecorator`: abstract Decorator; wraps another OrderPrice; total adds serviceFee and description adds serviceName.
- `GiftWrapDecorator` 20,000 VND, `InsuranceDecorator` 50,000 VND, `ExpressDeliveryDecorator` 30,000 VND.
- `DiscountStrategy`: Strategy; `CheckoutService`: Context; three concrete strategies: none, percentage, fixed amount with minimum.
- Discounts apply after services. Percent discount amount rounded HALF_UP to whole VND; fixed discount is capped at the total.
- Extensions: `ExtendedWarrantyDecorator` (illustrative fixed 80,000 VND) and `VipDiscountStrategy` (configured rate, e.g. GOLD 15%). They do not require edits to ShoppingCart. These example amounts are not specified by the exercise.
- `Money` is a formatting helper, not a pattern participant. `Main` composes all four patterns; `CartTests` checks integration.

This contribution requires the Composite + Iterator branch already merged into dev.
