
<h1 align="center">E-Commerce Microservices</h1>

<p align="center">
  <strong>Deux microservices Spring Boot pour un système e-commerce avec conversion automatique des devises grâce à l’API ExchangeRate</strong>
</p>

<p align="center">
  <strong>Développé par : Fatima Ezzahra Bachri </strong>
</p>

---

## 🧾 Description du projet

Ce projet met en œuvre **deux microservices Spring Boot** destinés à la gestion d’un système e-commerce.
Ils permettent de gérer les **produits** et les **achats**, tout en intégrant une **conversion de devises en temps réel** prenant en charge plus de **160 monnaies**, via **ExchangeRate-API**.

---

## 🏗️ Structure du projet

```
Microservices-ECommerce
├── msProductB/        # Microservice de gestion des produits
├── msAchatB/          # Microservice de gestion des achats
└── README.md           # Documentation du projet
```


---

## 🛍️ Microservice Produit (msProductB)

### 🔗 Endpoints API

* `GET /api/product/{id}` — Récupérer un produit par ID
* `POST /api/product/add` — Ajouter un nouveau produit
* `PUT /api/product/update/{id}` — Mettre à jour un produit
* `DELETE /api/product/delete/{id}` — Supprimer un produit
* `GET /api/product/all` — Obtenir la liste de tous les produits


---

## 💳 Microservice Achat (msAchatB)

### 🔗 Endpoints API

* `POST /api/achat` — Créer un achat avec conversion automatique de la devise
* `GET /api/achat/{id}` — Obtenir les détails d’un achat
* `PUT /api/achat/{id}` — Mettre à jour un achat
* `DELETE /api/achat/{id}` — Supprimer un achat
* `GET /api/achat/all` — Récupérer la liste complète des achats


---

## 🚀 Démarrage rapide

### ⚙️ Prérequis

* **Java 17**
* **Maven 3.6+**
* **XAMPP / MySQL**
* **Clé API ExchangeRate**

### ▶️ Exécution du projet

1. Cloner le dépôt :

   ```bash
   git clone https://github.com/Faty131/Microservices-Exchange.git
   ```
2. Configurer la base de données MySQL pour les deux microservices.
3. Ajouter la clé **ExchangeRate-API** dans le fichier `application.properties`.
4. Lancer les microservices avec Maven :

   ```bash
   mvn spring-boot:run
   ```
5. Tester les endpoints via **Postman** ou **Swagger UI**.

