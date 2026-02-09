# CreativeStoreReceipt

## How It Works
This program simulates a store receipt using user input and randomized data.
Users enter their name, budget, and a coupon code. The program generates a
random visit ID, three item prices, and a tax rate. Discounts may apply based
on coupon codes, lucky visits, or VIP eligibility. A random receipt tagline
and store rating are also displayed for creativity.

Each run produces different results.

## Sample Output
Enter your name: michael  
Enter your budget: 50  
Enter coupon code: SAVE10

==============================  
SUPER JAVA MART  
==============================  
Customer: Michael  
Visit ID: 5730  
Receipt Code: JOR-5730  
Item 1: $14.22  
Item 2: $8.11  
Item 3: $6.48  
Subtotal: $28.81  
Discount: -$7.88  
Tax: $1.66  
TOTAL: $22.59  
Budget remaining: $27.41  
Store Rating: 4 ★  
Tagline: Come back soon!  
==============================

## Java Concepts Used
- Scanner for user input
- Random for visit ID, item prices, tax rate, ratings, and taglines
- Math methods: round, min, abs
- String methods: trim, equalsIgnoreCase, substring, toUpperCase, length
- Arrays
- Methods with parameters and return values
- Conditional logic
