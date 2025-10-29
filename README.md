# 🍕 Food Delivery Application

Mini MVC Spring Boot aplikacija za dostavu hrane - Lab Vježba 1

## 👥 Članovi Tima

- **Dino Sinanović**: Kreirao Restaurant model + rute + view lista restorana
- **Hanan Horozović**: Kreirao Order model + rute + view lista narudžbi
- **Zajednički rad**: Akcija naručivanja + stranica potvrde

## 📋 Opis Aplikacije

Food Delivery aplikacija omogućava korisnicima da pregledaju dostupne restorane, vide njihove narudžbe i kreiraju nove narudžbe putem popularnih platformi za dostavu (Glovo i Korpa).

### Modeli

#### Model A - Restaurant (Restoran)
Predstavlja restoran/lanac restorana koji nudi dostavu hrane.

**Atributi:**
- `id` (Long) - Jedinstveni identifikator
- `name` (String) - Naziv restorana
- `cuisineType` (String) - Tip kuhinje (Italijanska, Fast Food, Japanska, itd.)
- `rating` (double) - Ocjena restorana (0.0 - 5.0)
- `deliveryPlatforms` (List<String>) - Dostupne platforme (Glovo, Korpa)
- `address` (String) - Adresa restorana
- `isActive` (boolean) - Status aktivnosti

#### Model B - Order (Narudžba)
Predstavlja narudžbu hrane od strane kupca.

**Atributi:**
- `id` (Long) - Jedinstveni identifikator
- `customerName` (String) - Ime kupca
- `restaurantId` (Long) - ID restorana (veza sa Restaurant)
- `restaurantName` (String) - Naziv restorana
- `items` (String) - Naručene stavke
- `deliveryAddress` (String) - Adresa dostave
- `status` (String) - Status narudžbe (PENDING, CONFIRMED, DELIVERED, CANCELLED)
- `deliveryPlatform` (String) - Platforma za dostavu (Glovo ili Korpa)
- `orderTime` (LocalDateTime) - Vrijeme narudžbe
- `totalPrice` (double) - Ukupna cijena

### Relacija između Modela

**1:N (One-to-Many)** - Jedan restoran može imati više narudžbi
- Restaurant (1) → Order (N)
- Svaka narudžba pripada tačno jednom restoranu
- Jedan restoran može imati 0 ili više narudžbi

## 🚀 Funkcionalnosti

### Rute

1. **GET `/restaurants`** - Lista svih restorana
    - Prikazuje sve dostupne restorane sa detaljima
    - Omogućava navigaciju ka naručivanju

2. **GET `/orders`** - Lista svih narudžbi
    - Prikazuje sve narudžbe u sistemu
    - Pokazuje status svake narudžbe

3. **GET `/orders/place/{restaurantId}`** - Forma za naručivanje
    - Omogućava kreiranje nove narudžbe
    - Interaktivna akcija aplikacije

4. **POST `/orders/confirm`** - Potvrda narudžbe
    - Procesira i čuva novu narudžbu
    - Prikazuje potvrdu uspješne narudžbe

5. **GET `/restaurants/{id}/orders`** - Narudžbe po restoranu
    - Demonstrira 1:N relaciju
    - Prikazuje sve narudžbe za specifičan restoran

## 🛠️ Tehnologije

- **Spring Boot 3.2.0**
- **Spring Web MVC**
- **Thymeleaf** (Template Engine)
- **Java 17**
- **Maven** (Build Tool)

## 📦 Struktura Projekta

\`\`\`
src/main/java/ba/edu/fooddelivery/
├── FoodDeliveryApplication.java
├── model/
│   ├── Restaurant.java
│   └── Order.java
├── data/
│   └── DemoData.java
└── controller/
└── AppController.java

src/main/resources/
├── templates/
│   ├── list-restaurants.html
│   ├── list-orders.html
│   ├── place-order.html
│   ├── order-success.html
│   └── restaurant-orders.html
└── application.properties
\`\`\`

## 🎯 Pokretanje Aplikacije

### Preduvjeti
- Java 17 ili novija verzija
- Maven 3.6+
- IntelliJ IDEA (preporučeno)

### Koraci

1. **Klonirajte repozitorij**
   \`\`\`bash
   git clone <repository-url>
   cd food-delivery-app
   \`\`\`

2. **Otvorite projekat u IntelliJ IDEA**
    - File → Open → Izaberite folder projekta
    - IntelliJ će automatski prepoznati Maven projekat

3. **Pokrenite aplikaciju**
    - Otvorite `FoodDeliveryApplication.java`
    - Kliknite na zelenu play dugme ili pritisnite `Shift + F10`
    - Ili koristite Maven: `mvn spring-boot:run`

4. **Pristupite aplikaciji**
    - Otvorite browser na: `http://localhost:8080`
    - Automatski ćete biti preusmjereni na `/restaurants`

## 📸 Screenshots

### Lista Restorana
![Restorani](screenshots/restaurants.png)
*Prikaz svih dostupnih restorana sa ocjenama i platformama za dostavu*

### Lista Narudžbi
![Narudžbe](screenshots/orders.png)
*Pregled svih narudžbi sa statusima i detaljima*

### Forma za Naručivanje
![Naručivanje](screenshots/place-order.png)
*Interaktivna forma za kreiranje nove narudžbe*

## 🎓 Lab Vježba - Ispunjeni Zahtjevi

✅ **2 modela** - Restaurant i Order sa min. 4 atributa  
✅ **Relacija 1:N** - Jedan restoran → više narudžbi  
✅ **3+ GET rute** - /restaurants, /orders, /orders/place/{id}, /restaurants/{id}/orders  
✅ **3 HTML stranice** - list-restaurants, list-orders, place-order  
✅ **In-memory podaci** - DemoData.java sa demo restoranima i narudžbama  
✅ **Interaktivna akcija** - Kreiranje nove narudžbe  
✅ **MVC arhitektura** - Jasna podjela na Model, View, Controller  
✅ **Thymeleaf integracija** - Dinamički prikaz podataka

## 📝 Napomene

- Aplikacija koristi in-memory podatke (bez baze podataka)
- Podaci se resetuju pri svakom ponovnom pokretanju
- Demo podaci uključuju 5 restorana i 3 narudžbe
- Platforme za dostavu: Glovo i Korpa

## 🤝 Doprinos

Projekat je razvijen u paru prema specifikacijama lab vježbe:
- Jasna podjela odgovornosti između članova tima
- Zajednički rad na akcijama i integraciji
- Praćenje Git best practices

## 📄 Licenca

Ovaj projekat je kreiran za edukativne svrhe u okviru kursa Web Programiranje.
