# Miu Miu Pet Hotel Management System

This project is a desktop-based application developed using **Java Swing** to demonstrate the system logic and user flow of a pet hotel reservation process. 
It focuses on handling user inputs and simulating backend calculations without a live database.

---

### Technical Focus

* **Basic System Flow:** Connecting multiple screens to create a complete booking journey.
* **Input Validation:** Simple logic to make sure fields aren't left empty and phone numbers follow the right format before the user can move to the next page.
* **Health Requirements:** Added a specific section for pet health such as vaccination status and neutered to simulate real-world booking requirements.
* **Interactive UI:** Designed a responsive interface where certain fields like emergency contacts only appear based on specific user triggers.

---

### Tech Stack

* **Language:** Java (Object-Oriented Programming).
* **Framework:** Java Swing & AWT for the interface.
* **Environment:** Developed using Visual Studio Code.

---

### Project Structure

* **`owner.java`**: Handles user registration and contact forms.
* **`PetPage.java`**: Captures pet details with input validation.
* **`PetHealthForm.java`**: Handling pet medical and vaccination status.
* **`HotelPackage.java`**: Contains the core logic for room selection and price calculation.
* **`MiuMiuDemo.java`**: The main entry point to launch the application.
