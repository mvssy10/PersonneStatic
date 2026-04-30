# PersonneStatic

## Description
Projet Java illustrant la différence entre un attribut **statique** et un attribut **non-statique** dans une classe.

## Structure
- `Personne.java` : classe avec deux compteurs (static et non-static)
- `Main.java` : point d'entrée qui crée 4 instances et affiche les compteurs

## Exécution
1. Cloner le projet :
   git clone https://github.com/TON_USERNAME/PersonneStatic.git
2. Ouvrir dans IntelliJ : File → Open → sélectionner le dossier
3. Exécuter `Main.java`

## Résultat attendu
(1,4)

## Explication
| Compteur | Type | Valeur finale | Raison |
|---|---|---|---|
| `nbLocal` | Non-statique | 1 | Repart de 0 pour chaque objet |
| `nbInstances` | Statique | 4 | Partagé, incrémenté à chaque `new` |
