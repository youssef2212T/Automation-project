# BUG-001: Cart is emptied when a guest user logs in

| Field | Value |
|---|---|
| Bug ID | BUG-001 |
| Related test case | TC20 - Search Products and Verify Cart After Login |
| Reported by / Date | <your name> / 2026-10-30 |
| Severity / Priority | Medium / Medium |
| Status | Open |
| Environment | Firefox <version>, Windows, https://automationexercise.com |

> **Before submitting:** reproduce this by hand once, add your screenshots, and fix anything below that does not match what you see.

## Test conditions
A guest (not logged in) user adds a product to the cart, then logs in with an existing account. The site's own Test Case 20 expects the cart contents to be kept after login.

## Prerequisites
- A registered account (email + password).
- Browser with a cleared session (logged out, empty cart).

## Test steps
1. Open https://automationexercise.com and verify the home page is visible.
2. Click **Products** and verify "All Products" is shown.
3. Enter the product name in the search box and click the search button.
4. Verify "Searched Products" is shown and the product is listed.
5. Click **Add to cart** on the product, then **View Cart**.
6. Verify the product is in the cart.
7. Click **Signup / Login** and log in with the registered account.
8. Click **Cart**.

## Test inputs
- Search term: `Blue Top`
- Account: any registered user (email + password)

## Expected output
After login, the cart still contains "Blue Top" (cart contents are preserved).

## Actual output
After login the cart no longer contains "Blue Top".
Automated result: `AssertionError: Blue Top is not in the cart after login - Expected: true, Actual: false`

## Screenshots
- Cart before login (product present): `<attach>`
- Cart after login (product missing): `<attach>`
- Also: Allure report > TC20 > Attachments > "Screenshot on failure - TC20_..."

## Technique used
Use-case (scenario-based) black-box testing, automated with Selenium + TestNG.

## Additional information
Fails consistently in the automated run (TC20_searchProductsAndVerifyCartAfterLogin, CartTests.java). The other 25 test cases pass.
