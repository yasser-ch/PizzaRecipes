# 🍕 Luxe Pizza — Carte Gastronomique

> TP Android Studio · ListView · Adapter personnalisé · Architecture DAO/Service · Luxe / Gastronomique

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Status](https://img.shields.io/badge/Status-En%20cours-orange?style=for-the-badge)

---

## 📱 Présentation

**Luxe Pizza** est une application Android développée dans le cadre d'un TP sur la ListView, les Adapters personnalisés et l'architecture en couches (DAO / Service / Adapter / UI).
L'interface adopte un style **Luxe / Gastronomique** : fond sombre, accents dorés, typographie serif raffinée.

---

## ✨ Fonctionnalités

### 🎬 Splash Screen
- Animation **fade-in** sur le logo au démarrage
- Transition automatique vers la liste après 2.5 secondes

### 🍕 Liste des Pizzas (RecipeListActivity)
- Affichage de **10 pizzas** avec image, nom, prix et durée
- **ListView** avec `RecipeAdapter` personnalisé
- Cards dorées avec tags prix et durée
- Clic sur une pizza → écran de détail

### 📋 Détail d'une Pizza (RecipeDetailActivity)
- Image hero plein largeur
- Nom, prix, durée
- Sections **Ingrédients**, **Description**, **Étapes**
- Cards glassmorphism dorées

---

## 🧠 Concepts appris

| Concept | Description |
|---|---|
| `BaseAdapter` | Adapter personnalisé pour ListView |
| `ListView` | Affichage d'une liste scrollable |
| `DAO Pattern` | Interface générique `IDao<T>` |
| `Singleton Service` | `ProduitService` en mémoire |
| `Intent + putExtra` | Passage de données entre activités |
| `AlphaAnimation` | Animation fade-in sur le Splash |
| Architecture en couches | classes / dao / service / adapter / ui |

---

## 🗂️ Structure du projet
<img width="412" height="439" alt="image" src="https://github.com/user-attachments/assets/1c41060d-5982-40f2-b77a-b5023f061708" />


---

## ⚠️ État actuel

Le projet compile sans erreur mais rencontre un crash au chargement de la ListView dû à un problème de compatibilité d'attributs XML (`paddingHorizontal`, `paddingVertical`) avec certaines versions Android. La logique métier, l'architecture et le style sont complets.

---

## 🚀 Lancer le projet

1. Clone le repo :
```bash
git clone https://github.com/tonnom/pizza-recipes.git
```
2. Ouvre dans **Android Studio**
3. Lance sur émulateur ou appareil physique ▶

---

## 👨‍💻 Développé avec

- **Android Studio**
- **Java**
- **MaterialComponents**
- **BaseAdapter + ListView**
- **Architecture DAO / Service / UI**
## 👨‍💻  Auteur 
Yasser Chettour Étudiant en Ingénierie Cybersécurité à l'École Nationale des Sciences Appliquées de Marrakech,Université Cadi Ayyad.
