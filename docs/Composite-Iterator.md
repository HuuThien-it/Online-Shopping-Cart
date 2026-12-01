# Composite + Iterator (Trần Ngọc Thắng)

- `CartComponent`: Component; `Product`: Leaf; `Combo`: Composite.
- `ShoppingCart`: Client of Composite, ConcreteAggregate of Iterator.
- `CartIterator`: ConcreteIterator, preorder traversal using a stack of frames.
- `CartLine`: value object with item and depth.
- `Iterable<CartLine>` and `Iterator<CartLine>` are Java standard-library interfaces.
- `Combo.price()` recursively totals children. `ShoppingCart.total()` sums roots only.
- `childIterator()` exposes traversal, not a mutable list; snapshots of each list are made as accessed. Do not modify the tree during traversal if a consistent invoice is needed.
- `Combo.remove()` removes the first matching reference; adding a combo into itself or its descendants is rejected for the supplied tree classes.

Run `cart.CartCoreDemo` and `cart.CartCoreTests` in IntelliJ or `bash scripts/test.sh` in Git Bash.
