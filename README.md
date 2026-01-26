# 📝 Gestionnaire de tâches – Java (CLI)

Ce projet est un **mini gestionnaire de tâches en Java**, développé dans un objectif **pédagogique et progressif**.  
Il permet de mettre en pratique les bases solides de Java avant une évolution vers une interface graphique avec **JavaFX**.

---

## 🎯 Objectifs pédagogiques

- Maîtriser les fondamentaux de Java
- Appliquer une architecture simple et claire
- Comprendre la séparation des responsabilités (modèle / service / interface)
- Manipuler :
  - les `enum`
  - les `UUID`
  - les `Optional`
  - les streams et lambdas
  - la gestion des entrées utilisateur via `Scanner`

---

## ⚙️ Fonctionnalités actuelles (version CLI)

L’application fonctionne en **ligne de commande** et permet de :

- ➕ Créer une tâche
- 📋 Afficher toutes les tâches
- 🔍 Rechercher une tâche par ID
- 🏷️ Rechercher des tâches par mot-clé dans le titre
- ✅ Marquer une tâche comme terminée
- ❌ Supprimer une tâche
- 🚪 Quitter proprement l’application

Chaque tâche contient :
- un identifiant unique (`UUID`)
- un titre
- une description
- une priorité (`LOW`, `MEDIUM`, `HIGH`)
- un état (terminée ou non)

---

## 🧱 Architecture du projet

com.arodev.todo
│
├── Task.java // Modèle métier
├── Priority.java // Enum des priorités
├── TaskService.java // Logique métier (gestion des tâches)
└── Main.java // Interface CLI (Scanner, menu utilisateur)


### Principes appliqués
- La logique métier est centralisée dans `TaskService`
- L’interface utilisateur (CLI) est contenue dans `Main`
- Utilisation de `Optional<Task>` pour éviter les `null`
- Utilisation de `UUID` pour des identifiants uniques et évolutifs

---

## ▶️ Lancer le projet

### Prérequis
- Java 17+ (ou Java 11 minimum)
- Un IDE Java (IntelliJ IDEA, Eclipse, VS Code…)

### Exécution
1. Cloner le dépôt
2. Compiler le projet
3. Lancer la classe `Main`
4. Suivre les instructions affichées dans la console

---

## 🚀 Évolutions prévues

- [x] Version CLI fonctionnelle
- [x] Refactorisation des IDs avec `UUID`
- [x] Validation avancée des entrées utilisateur
- [ ] Tests unitaires
- [ ] Interface graphique avec **JavaFX**
- [ ] Persistence des données (fichier / base de données)

---

## 👨‍💻 Auteur

Projet développé dans un cadre d’apprentissage Java perso en autodidacte, avec une montée en compétences progressive et orientée bonnes pratiques.

---

## 📌 Remarque

Ce projet est volontairement évolutif :  
le code métier actuel sera **réutilisé tel quel** dans la future version JavaFX.
