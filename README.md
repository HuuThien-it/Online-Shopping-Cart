# Online Shopping Cart

![Java](https://img.shields.io/badge/Java-17%2B-orange)
![Design Patterns](https://img.shields.io/badge/Design%20Patterns-4-blue)
![Java CI](https://github.com/HuuThien-it/Online-Shopping-Cart/actions/workflows/java-ci.yml/badge.svg)

## 1. Introduction

A Java-based shopping cart and checkout system implementing
four Gang of Four (GoF) design patterns.

Course: Software Design - Quy Nhon University.

## 2. Team Members

| Member | Student ID | Responsibilities |
|---|---|---|
| Nguyễn Hữu Thiện | 4651050250 | Decorator, Strategy, Integration |
| Trần Ngọc Thắng | 4651050242 | Composite, Iterator |

## 3. Design Patterns

| Pattern | Responsibility | Main Components |
|---|---|---|
| Composite | Products and nested combos | CartComponent, Product, Combo |
| Iterator | Depth-first cart traversal | ShoppingCart, CartIterator, CartLine |
| Decorator | Optional order services | OrderPrice, BaseOrder, OrderDecorator |
| Strategy | Runtime discount policies | DiscountStrategy, CheckoutService |

## 4. System Architecture

```mermaid
flowchart LR
    A[Composite] --> B[Iterator]
    A --> C[Decorator]
    C --> D[Strategy]
    D --> E[Final Amount]
```

## 5. UML Class Diagrams

- [Composite](docs/uml/SC_01_Composite.puml)
- [Iterator](docs/uml/SC_02_Iterator.puml)
- [Decorator](docs/uml/SC_03_Decorator.puml)
- [Strategy](docs/uml/SC_04_Strategy.puml)
- [Overall Class Diagram](docs/uml/ShoppingCart_ClassDiagram_TongThe.puml)
- [VIP and Extended Warranty](docs/uml/ShoppingCart_MoRong_VIP_BaoHanh_PlantText.puml)

## 6. Business Scenario

| Operation | Amount |
|---|---:|
| Design Patterns Book | 300,000 VND |
| Pen | 50,000 VND |
| Student Combo | 600,000 VND |
| Original Total | 950,000 VND |
| Gift Wrapping | 20,000 VND |
| Express Delivery | 30,000 VND |
| Decorated Total | 1,000,000 VND |
| After 10% Discount | 900,000 VND |
| After Fixed Discount | 850,000 VND |

## 7. Getting Started

Requirements: JDK 17 or later.

### Windows PowerShell

```powershell
New-Item -ItemType Directory -Force out
$files = Get-ChildItem src -Recurse -Filter *.java |
    Select-Object -ExpandProperty FullName

javac --release 17 -encoding UTF-8 -d out $files
java -cp out app.Main
```

### Git Bash / Linux

```bash
bash scripts/run.sh
```

### IntelliJ IDEA

Open the repository, configure the JDK,
mark src as Sources Root and run app.Main.

## 8. Testing

```powershell
java -cp out cart.CartCoreTests
java -cp out app.CartTests
```

| Test Suite | Passed | Failed |
|---|---:|---:|
| Core Tests | 10 | 0 |
| Integration Tests | 17 | 0 |
| Total | 27 | 0 |

Continuous integration is configured using GitHub Actions.

## 9. Extensibility

The system supports new decorators and discount strategies
without modifying the ShoppingCart class.

Examples:
- ExtendedWarrantyDecorator
- VipDiscountStrategy

The design demonstrates SRP, OCP and DIP.

## 10. Git Workflow

- main: Stable submission
- dev: Integration branch
- feature/thang-composite-iterator
- feature/thien-decorator-strategy

### Pull Requests

- [PR #1 - Decorator and Strategy](https://github.com/HuuThien-it/Online-Shopping-Cart/pull/1)
- [PR #2 - Composite and Iterator](https://github.com/HuuThien-it/Online-Shopping-Cart/pull/2)
- [PR #3 - Release](https://github.com/HuuThien-it/Online-Shopping-Cart/pull/3)

Developed for the Software Design course.
