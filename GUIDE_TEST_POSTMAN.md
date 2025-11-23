# 📮 Guide de Test Postman - API Café

## 🔗 URL de Base
```
http://localhost:8088/ghadaProject
```

---

## 📦 1. COMMANDE

### Base URL
```
http://localhost:8088/ghadaProject/commande
```

### ✅ GET - Récupérer toutes les commandes
**Méthode:** `GET`  
**URL:** `http://localhost:8088/ghadaProject/commande`  
**Headers:** Aucun  
**Body:** Aucun

**Réponse attendue:**
```json
[
  {
    "idCommande": 1,
    "totalCommande": 150.5,
    "dateCommande": "2024-01-15",
    "statuCommande": "EN_COURS",
    "clientId": 1,
    "detailCommandeIds": [1, 2]
  }
]
```

---

### ✅ GET - Récupérer une commande par ID
**Méthode:** `GET`  
**URL:** `http://localhost:8088/ghadaProject/commande/1`  
**Headers:** Aucun  
**Body:** Aucun

---

### ✅ POST - Créer une nouvelle commande
**Méthode:** `POST`  
**URL:** `http://localhost:8088/ghadaProject/commande`  
**Headers:**
```
Content-Type: application/json
```

**Body (raw JSON):**
```json
{
  "totalCommande": 250.75,
  "dateCommande": "2024-01-20",
  "statuCommande": "EN_COURS",
  "clientId": 1
}
```

**Valeurs possibles pour `statuCommande`:**
- `EN_COURS`
- `LIVREE`
- `ANNULE`

**Réponse attendue:**
```json
{
  "idCommande": 1,
  "totalCommande": 250.75,
  "dateCommande": "2024-01-20",
  "statuCommande": "EN_COURS",
  "clientId": 1,
  "detailCommandeIds": null
}
```

---

### ✅ PUT - Mettre à jour une commande
**Méthode:** `PUT`  
**URL:** `http://localhost:8088/ghadaProject/commande/1`  
**Headers:**
```
Content-Type: application/json
```

**Body (raw JSON):**
```json
{
  "totalCommande": 300.0,
  "dateCommande": "2024-01-20",
  "statuCommande": "LIVREE",
  "clientId": 1
}
```

---

### ✅ DELETE - Supprimer une commande
**Méthode:** `DELETE`  
**URL:** `http://localhost:8088/ghadaProject/commande/1`  
**Headers:** Aucun  
**Body:** Aucun

---

### ✅ DELETE - Supprimer toutes les commandes
**Méthode:** `DELETE`  
**URL:** `http://localhost:8088/ghadaProject/commande`  
**Headers:** Aucun  
**Body:** Aucun

---

## 📋 2. DETAIL_COMMANDE

### Base URL
```
http://localhost:8088/ghadaProject/dc
```

### ✅ GET - Récupérer tous les détails de commande
**Méthode:** `GET`  
**URL:** `http://localhost:8088/ghadaProject/dc`  
**Headers:** Aucun  
**Body:** Aucun

**Réponse attendue:**
```json
[
  {
    "idDetailCommande": 1,
    "quantiteArticle": 3,
    "sousTotalDetailArticle": 45.0,
    "sousTotalDetailCommandeApresPromo": 40.5,
    "articleId": 1,
    "commandeId": 1
  }
]
```

---

### ✅ GET - Récupérer un détail de commande par ID
**Méthode:** `GET`  
**URL:** `http://localhost:8088/ghadaProject/dc/1`  
**Headers:** Aucun  
**Body:** Aucun

---

### ✅ POST - Créer un nouveau détail de commande
**Méthode:** `POST`  
**URL:** `http://localhost:8088/ghadaProject/dc`  
**Headers:**
```
Content-Type: application/json
```

**Body (raw JSON):**
```json
{
  "quantiteArticle": 5,
  "sousTotalDetailArticle": 75.0,
  "sousTotalDetailCommandeApresPromo": 67.5,
  "articleId": 1,
  "commandeId": 1
}
```

**Réponse attendue:**
```json
{
  "idDetailCommande": 1,
  "quantiteArticle": 5,
  "sousTotalDetailArticle": 75.0,
  "sousTotalDetailCommandeApresPromo": 67.5,
  "articleId": 1,
  "commandeId": 1
}
```

---

### ✅ PUT - Mettre à jour un détail de commande
**Méthode:** `PUT`  
**URL:** `http://localhost:8088/ghadaProject/dc/1`  
**Headers:**
```
Content-Type: application/json
```

**Body (raw JSON):**
```json
{
  "quantiteArticle": 10,
  "sousTotalDetailArticle": 150.0,
  "sousTotalDetailCommandeApresPromo": 135.0,
  "articleId": 1,
  "commandeId": 1
}
```

---

### ✅ DELETE - Supprimer un détail de commande
**Méthode:** `DELETE`  
**URL:** `http://localhost:8088/ghadaProject/dc/1`  
**Headers:** Aucun  
**Body:** Aucun

---

### ✅ DELETE - Supprimer tous les détails de commande
**Méthode:** `DELETE`  
**URL:** `http://localhost:8088/ghadaProject/dc`  
**Headers:** Aucun  
**Body:** Aucun

---

## 🎁 3. PROMOTION

### Base URL
```
http://localhost:8088/ghadaProject/promotion
```

### ✅ GET - Récupérer toutes les promotions
**Méthode:** `GET`  
**URL:** `http://localhost:8088/ghadaProject/promotion`  
**Headers:** Aucun  
**Body:** Aucun

**Réponse attendue:**
```json
[
  {
    "idPromotion": 1,
    "pourcentagePromotion": "20%",
    "dateDebutPromo": "2024-01-01",
    "dateFinPromo": "2024-01-31",
    "articleIds": [1, 2, 3]
  }
]
```

---

### ✅ GET - Récupérer une promotion par ID
**Méthode:** `GET`  
**URL:** `http://localhost:8088/ghadaProject/promotion/1`  
**Headers:** Aucun  
**Body:** Aucun

---

### ✅ POST - Créer une nouvelle promotion
**Méthode:** `POST`  
**URL:** `http://localhost:8088/ghadaProject/promotion`  
**Headers:**
```
Content-Type: application/json
```

**Body (raw JSON):**
```json
{
  "pourcentagePromotion": "15%",
  "dateDebutPromo": "2024-02-01",
  "dateFinPromo": "2024-02-28",
  "articleIds": [1, 2]
}
```

**Réponse attendue:**
```json
{
  "idPromotion": 1,
  "pourcentagePromotion": "15%",
  "dateDebutPromo": "2024-02-01",
  "dateFinPromo": "2024-02-28",
  "articleIds": [1, 2]
}
```

**Exemple avec un seul article:**
```json
{
  "pourcentagePromotion": "10%",
  "dateDebutPromo": "2024-03-01",
  "dateFinPromo": "2024-03-31",
  "articleIds": [1]
}
```

**Exemple sans articles (liste vide):**
```json
{
  "pourcentagePromotion": "5%",
  "dateDebutPromo": "2024-04-01",
  "dateFinPromo": "2024-04-30",
  "articleIds": []
}
```

---

### ✅ PUT - Mettre à jour une promotion
**Méthode:** `PUT`  
**URL:** `http://localhost:8088/ghadaProject/promotion/1`  
**Headers:**
```
Content-Type: application/json
```

**Body (raw JSON):**
```json
{
  "pourcentagePromotion": "25%",
  "dateDebutPromo": "2024-02-01",
  "dateFinPromo": "2024-02-28",
  "articleIds": [1, 2, 3, 4]
}
```

---

### ✅ DELETE - Supprimer une promotion
**Méthode:** `DELETE`  
**URL:** `http://localhost:8088/ghadaProject/promotion/1`  
**Headers:** Aucun  
**Body:** Aucun

---

### ✅ DELETE - Supprimer toutes les promotions
**Méthode:** `DELETE`  
**URL:** `http://localhost:8088/ghadaProject/promotion`  
**Headers:** Aucun  
**Body:** Aucun

---

## 🔧 Configuration Postman

### 1. Créer une Collection
1. Ouvrez Postman
2. Cliquez sur **"New"** → **"Collection"**
3. Nommez-la **"Café API - Ghada Mahmoud"**

### 2. Créer une Variable d'Environnement
1. Cliquez sur **"Environments"** → **"Create Environment"**
2. Nommez-la **"Local Development"**
3. Ajoutez la variable :
   - **Variable:** `baseUrl`
   - **Initial Value:** `http://localhost:8088/ghadaProject`
   - **Current Value:** `http://localhost:8088/ghadaProject`

4. Utilisez cette variable dans vos requêtes : `{{baseUrl}}/commande`

### 3. Exemples d'URLs avec Variables
```
{{baseUrl}}/commande
{{baseUrl}}/dc
{{baseUrl}}/promotion
```

---

## ⚠️ Erreurs Courantes

### 404 Not Found
- Vérifiez que l'application Spring Boot est démarrée
- Vérifiez l'URL (port 8088 et context-path `/ghadaProject`)
- Vérifiez que l'endpoint existe

### 400 Bad Request
- Vérifiez le format JSON du body
- Vérifiez que tous les champs requis sont présents
- Vérifiez les types de données (dates au format `YYYY-MM-DD`)

### 500 Internal Server Error
- Vérifiez que les IDs référencés existent (clientId, articleId, commandeId)
- Vérifiez les logs de l'application Spring Boot

### Erreur "Entity not found"
- Assurez-vous que les IDs fournis (clientId, articleId, etc.) existent dans la base de données
- Créez d'abord les entités liées avant de créer les relations

---

## 📝 Ordre Recommandé pour les Tests

1. **Créer un Client** (si pas déjà fait)
   - POST `/client` ou utiliser un client existant

2. **Créer des Articles** (si pas déjà fait)
   - POST `/article` ou utiliser des articles existants

3. **Créer une Commande**
   - POST `/commande` avec un `clientId` valide

4. **Créer un Detail_Commande**
   - POST `/dc` avec `articleId` et `commandeId` valides

5. **Créer une Promotion**
   - POST `/promotion` avec des `articleIds` valides

6. **Tester les GET** pour récupérer les données

7. **Tester les PUT** pour mettre à jour

8. **Tester les DELETE** pour supprimer

---

## 🎯 Exemples de Scénarios Complets

### Scénario 1 : Créer une commande complète

1. **Créer une commande:**
```json
POST {{baseUrl}}/commande
{
  "totalCommande": 100.0,
  "dateCommande": "2024-01-20",
  "statuCommande": "EN_COURS",
  "clientId": 1
}
```

2. **Créer un détail de commande:**
```json
POST {{baseUrl}}/dc
{
  "quantiteArticle": 2,
  "sousTotalDetailArticle": 50.0,
  "sousTotalDetailCommandeApresPromo": 45.0,
  "articleId": 1,
  "commandeId": 1
}
```

3. **Récupérer la commande:**
```
GET {{baseUrl}}/commande/1
```

---

### Scénario 2 : Créer une promotion avec plusieurs articles

```json
POST {{baseUrl}}/promotion
{
  "pourcentagePromotion": "20%",
  "dateDebutPromo": "2024-01-01",
  "dateFinPromo": "2024-01-31",
  "articleIds": [1, 2, 3, 4, 5]
}
```

---

## 📚 Documentation Swagger

Une fois l'application démarrée, vous pouvez accéder à la documentation Swagger :
```
http://localhost:8088/ghadaProject/swagger-ui.html
```

Ou
```
http://localhost:8088/ghadaProject/swagger-ui/index.html
```

---

## ✅ Checklist de Test

- [ ] GET toutes les commandes
- [ ] GET une commande par ID
- [ ] POST créer une commande
- [ ] PUT mettre à jour une commande
- [ ] DELETE supprimer une commande
- [ ] GET tous les détails de commande
- [ ] GET un détail de commande par ID
- [ ] POST créer un détail de commande
- [ ] PUT mettre à jour un détail de commande
- [ ] DELETE supprimer un détail de commande
- [ ] GET toutes les promotions
- [ ] GET une promotion par ID
- [ ] POST créer une promotion
- [ ] PUT mettre à jour une promotion
- [ ] DELETE supprimer une promotion

---

**Bon test ! 🚀**

