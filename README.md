# Smart Inventory System 📦

Ένα σύγχρονο σύστημα διαχείρισης αποθεμάτων χτισμένο με την αρχιτεκτονική Full-Stack (Spring Boot & React).

## 🚀 Τεχνολογίες
* **Backend:** Java Spring Boot
* **Database:** MongoDB (NoSQL)
* **Frontend:** React.js με Axios
* **Data Layer:** Spring Data MongoDB (Repositories)
* **API:** RESTful Web Services

## 🛠️ Δομή του Project

### 1. Data Layer (MongoDB)
Χρησιμοποιούμε τη **MongoDB** για ευέλικτη αποθήκευση δεδομένων. Τα προϊόντα αποθηκεύονται ως JSON-like documents.
- **Model:** `Product.java` με annotations `@Document` και `@Id`.
- **Repository:** `ProductRepository` interface που επεκτείνει το `MongoRepository`.

### 2. REST API (Spring Boot)
Ο `ProductController` λειτουργεί ως η γέφυρα μεταξύ Backend και Frontend.
- **GET `/api/products`**: Επιστρέφει τη λίστα όλων των προϊόντων.
- **POST `/api/products`**: Δημιουργεί ένα νέο προϊόν (χρήση `@RequestBody`).
- **CORS:** Ενεργοποιημένο για επικοινωνία με τη React (`localhost:3000`).

### 3. Front-End (React)
Η διεπαφή χρήστη είναι χτισμένη με **Components**.
- Χρήση `useState` για τη διαχείριση της κατάστασης των προϊόντων.
- Χρήση `useEffect` για την αυτόματη ανάκτηση δεδομένων κατά τη φόρτωση.
- **Axios:** Για την κατανάλωση (consuming) των REST endpoints.

## ⚙️ Πώς να το τρέξετε

1. **Backend:**
   - Βεβαιωθείτε ότι η MongoDB τρέχει τοπικά ή στο Atlas.
   - Ρυθμίστε το `src/main/resources/application.properties`.
   - Τρέξτε την εφαρμογή: `./mvnw spring-boot:run`

2. **Frontend:**
   - Μεταβείτε στο φάκελο του frontend.
   - Εγκαταστήστε τα πακέτα: `npm install`
   - Ξεκινήστε τη React: `npm start`
