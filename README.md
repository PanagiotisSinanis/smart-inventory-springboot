# 🚀 Smart Inventory Management System (Spring Boot)

Ένα σύγχρονο και επεκτάσιμο σύστημα διαχείρισης αποθέματος (Inventory Management System), υλοποιημένο με **Spring Boot**, που αναδεικνύει τόσο θεμελιώδεις όσο και προχωρημένες έννοιες Backend ανάπτυξης με Java.

---

## 🧰 Τεχνολογίες & Εργαλεία

- ☕ **Java 17+**
- 🌱 **Spring Boot 3.x**
  - Spring Core
  - Spring Context
  - Spring Data JPA
  - Spring Actuator
- 🗄️ **H2 Database** (In-Memory για development & testing)
- 📦 **Maven** (Dependency & Build Management)
- 🔗 **Jakarta Persistence (JPA)** & **Hibernate**

---

## ✨ Χαρακτηριστικά & Αρχιτεκτονική

Το project είναι σχεδιασμένο με καθαρές αρχές αρχιτεκτονικής και best practices:

### 🧱 Layered Architecture
Διαχωρισμός ευθυνών σε επίπεδα:

- **Model**
  - Entity classes (π.χ. `Product`)
  - Χρήση JPA annotations

- **Repository**
  - Επέκταση `JpaRepository`
  - Built-in CRUD λειτουργίες

- **Service**
  - Business Logic layer
  - Επεξεργασία και validation δεδομένων

- **Custom DAO**
  - Χρήση `EntityManager`
  - Advanced queries & fine-grained control

---

### 💾 Διαχείριση Δεδομένων (Persistence)

- ⚡ **Spring Data JPA**
  - Αυτόματη δημιουργία queries

- 🧠 **JPQL**
  - Custom queries με `EntityManager`

- 🔄 **Dirty Checking**
  - Αυτόματη ενημέρωση βάσης χωρίς `.save()`
  - Χρήση `@Transactional`

---

### ⚙️ Configuration & Profiles

- 🔀 **Spring Profiles**
  - `default` & `dev` configurations
  - `application.yml` & `application-dev.yml`

- 🧮 **SpEL (Spring Expression Language)**
  - Δυναμική ανάγνωση properties

- 🖥️ **Command-Line Arguments**
  - Runtime filtering δεδομένων  
  - Παράδειγμα:
    ```bash
    mvn spring-boot:run -Dspring-boot.run.arguments=50
    ```

---

### 📊 Monitoring & Development Tools

- ❤️ **Spring Boot Actuator**
  - `/actuator/health`
  - `/actuator/info`

- 🗃️ **H2 Console**
  - Live database access μέσω browser

---

2️⃣ Build το project
mvn clean install
3️⃣ Εκκίνηση εφαρμογής
mvn spring-boot:run
📊 Πρόσβαση στη Βάση Δεδομένων

Μπορείτε να δείτε τα δεδομένα σε πραγματικό χρόνο:

🌐 URL: http://localhost:8080/h2-console
🧾 JDBC URL: jdbc:h2:mem:inventorydb
👤 Username: sa
🔒 Password: (κενό)
