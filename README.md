# End-to-End E-Commerce Automation Framework

## 🚀 Project Overview
This project is a robust **Selenium Automation Framework** designed to test the end-to-end functional flow of an E-commerce application (**Rahul Shetty Academy Practice Site**). The framework automates the entire user journey from login to order confirmation.

## 🛠 Tech Stack
* **Language:** Java
* **Automation Tool:** Selenium WebDriver
* **Test Management:** TestNG
* **Build Tool:** Maven
* **Design Pattern:** Page Object Model (POM)

## 📝 Key Features & Scenarios Automated
- **User Authentication:** Automated Login with valid/invalid credentials.
- **Product Management:** Searching for items, filtering, and adding multiple products to the cart.
- **Cart Validation:** Verifying items in the cart and matching prices.
- **Checkout Process:** Entering shipping details and selecting country via dynamic dropdowns.
- **Payment & Confirmation:** Automating the 'Place Order' flow and validating the "Thank You" success message using TestNG Assertions.

## 🏗 Framework Architecture Highlights
- **Page Object Model (POM):** Created separate classes for Login, Catalog, Cart, and Checkout pages to ensure code reusability and maintainability.
- **Synchronization:** Used **Explicit Waits** to handle page loads and dynamic elements (especially during checkout).
- **Maven Integration:** Managed all dependencies like Selenium and TestNG via `pom.xml`.
- **TestNG Integration:** Used `@Test` annotations and assertions for verifying expected outcomes.

## 🏁 How to Run
1. Clone the repository.
2. Ensure you have Maven installed.
3. Run the tests using `mvn test` or via the `testng.xml` file.
