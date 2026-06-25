# Card Game

English version (version française ci-dessous 🇫🇷)

---

## 🇬🇧 Overview

A simple "high card" game written in Java. Each round builds a deck, registers up to five players, shuffles, deals one face-down card per player, then flips the cards: the player holding the highest card wins. Ties on rank are broken by suit (Clubs > Spades > Hearts > Diamonds). Cards are then returned to the deck and a new round can start.

The game itself is only a pretext. The goal of the project is to apply a clean MVC architecture, the SOLID principles, and a set of classic design patterns.

### Architecture (MVC)

The code follows a strict Model / View / Controller separation:

| Layer                     | Responsibility                                                                                                                                                               |
| ------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Model (`model`)           | Game state only, with no display logic: `Rank`, `Suit`, `PlayingCard`, `Deck`, `Hand`, `Player`                                                                              |
| View (`view`)             | User interface and event source. It never touches the model directly and only receives what it must display: `GameViewable`, `CommandLineView`, `GameSwing`, `GameViewables` |
| Controller (`controller`) | `GameController`: sequences the game through a state machine and delegates winner evaluation                                                                                 |

### Design patterns

| Pattern   | Location                                                         | Role                                                                                                                                                               |
| --------- | ---------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| State     | `GameController`                                                 | A state machine (AddingPlayers, CardsDealt, WinnerRevealed) decides which inputs are valid. An input received in the wrong state is ignored silently               |
| Strategy  | `GameEvaluator`, `HighCardGameEvaluator`, `LowCardGameEvaluator` | The rule used to pick the winner is an interchangeable implementation. The controller depends only on the interface                                                |
| Composite | `GameViewables`                                                  | Holds several `GameViewable` instances and forwards every call to all of them, so a group of views is handled like a single view                                   |
| Factory   | `DeckFactory`, `EvaluatorFactory`                                | Centralize object creation and select an implementation from an enum (`DeckType`, `EvaluatorType`)                                                                 |
| Builder   | `GameBuilder`, `HighCardNormalDeck`, `HighCardSmallDeck`         | Each concrete builder assembles a complete, preconfigured `Game`: a deck combined with an evaluation rule                                                          |
| Adapter   | `GameSwingAdapter`, `JeuVisible`                                 | Lets a controller written against a custom interface (`JeuVisible`) drive a view that exposes the standard `GameViewable` interface, without modifying either side |

### SOLID principles

| Principle             | How it is applied                                                                                                                                |
| --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| Single Responsibility | Winner evaluation is moved out of the controller into dedicated classes, and a `Hand` is kept separate from a `Player`                           |
| Open/Closed           | A new rule (lowest card wins) is added as a new `GameEvaluator`, without modifying the controller                                                |
| Liskov Substitution   | Any `GameEvaluator` or `GameViewable` can replace another without changing the controller                                                        |
| Interface Segregation | The controller knows only the `GameViewable` abstraction, never a concrete view                                                                  |
| Dependency Inversion  | The deck and the evaluation rule are injected into the controller through the builder, and the view depends on the controller, never the reverse |

### Tech stack

| Item                | Value      |
| ------------------- | ---------- |
| Language            | Java       |
| Build tool          | Maven      |
| Graphical interface | Java Swing |

### Build and run

Requirements: a JDK and Maven.

```bash
# Compile
mvn compile

# Run (a Swing window opens; the console also accepts input)
java -cp target/classes com.r304.cardgame.App
```

The application starts a Swing window and, in parallel, a command-line view that reads from the console.

---

## 🇫🇷 Présentation

Un jeu de "carte la plus haute" écrit en Java. À chaque manche, on construit un paquet, on enregistre jusqu'à cinq joueurs, on mélange, on distribue une carte face cachée à chacun, puis on retourne les cartes : le joueur qui détient la carte la plus haute gagne. En cas d'égalité de rang, la couleur départage (Trèfles > Piques > Cœurs > Carreaux). Les cartes sont ensuite remises dans le paquet et une nouvelle manche peut commencer.

Le jeu n'est qu'un prétexte. L'objectif du projet est d'appliquer une architecture MVC propre, les principes SOLID et un ensemble de design patterns classiques.

### Architecture (MVC)

Le code suit une séparation stricte Modèle / Vue / Contrôleur :

| Couche                    | Responsabilité                                                                                                                                                                                           |
| ------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Modèle (`model`)          | L'état du jeu uniquement, sans logique d'affichage : `Rank`, `Suit`, `PlayingCard`, `Deck`, `Hand`, `Player`                                                                                             |
| Vue (`view`)              | Interface utilisateur et source d'événements. Elle ne touche jamais directement au modèle et reçoit seulement ce qu'elle doit afficher : `GameViewable`, `CommandLineView`, `GameSwing`, `GameViewables` |
| Contrôleur (`controller`) | `GameController` : séquence le jeu via une machine à états et délègue l'évaluation du gagnant                                                                                                            |

### Design patterns

| Pattern   | Emplacement                                                      | Rôle                                                                                                                                                                            |
| --------- | ---------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| State     | `GameController`                                                 | Une machine à états (AddingPlayers, CardsDealt, WinnerRevealed) décide quelles entrées sont valides. Une entrée reçue dans un mauvais état est ignorée silencieusement          |
| Strategy  | `GameEvaluator`, `HighCardGameEvaluator`, `LowCardGameEvaluator` | La règle qui désigne le gagnant est une implémentation interchangeable. Le contrôleur ne dépend que de l'interface                                                              |
| Composite | `GameViewables`                                                  | Contient plusieurs `GameViewable` et transmet chaque appel à toutes, de sorte qu'un groupe de vues se manipule comme une seule vue                                              |
| Factory   | `DeckFactory`, `EvaluatorFactory`                                | Centralisent la création d'objets et choisissent une implémentation à partir d'un enum (`DeckType`, `EvaluatorType`)                                                            |
| Builder   | `GameBuilder`, `HighCardNormalDeck`, `HighCardSmallDeck`         | Chaque builder concret assemble un `Game` complet et préconfiguré : un paquet associé à une règle d'évaluation                                                                  |
| Adapter   | `GameSwingAdapter`, `JeuVisible`                                 | Permet à un contrôleur écrit pour une interface personnelle (`JeuVisible`) de piloter une vue qui expose l'interface standard `GameViewable`, sans modifier ni l'une ni l'autre |

### Principes SOLID

| Principe                         | Application                                                                                                                          |
| -------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------ |
| Responsabilité unique (SRP)      | L'évaluation du gagnant sort du contrôleur vers des classes dédiées, et `Hand` reste séparée de `Player`                             |
| Ouvert/Fermé (OCP)               | Une nouvelle règle (la carte la plus basse gagne) s'ajoute comme un nouveau `GameEvaluator`, sans modifier le contrôleur             |
| Substitution de Liskov (LSP)     | N'importe quel `GameEvaluator` ou `GameViewable` peut en remplacer un autre sans changer le contrôleur                               |
| Ségrégation des interfaces (ISP) | Le contrôleur ne connaît que l'abstraction `GameViewable`, jamais une vue concrète                                                   |
| Inversion des dépendances (DIP)  | Le paquet et la règle d'évaluation sont injectés dans le contrôleur via le builder, et la vue dépend du contrôleur, jamais l'inverse |

### Stack technique

| Élément             | Valeur     |
| ------------------- | ---------- |
| Langage             | Java       |
| Outil de build      | Maven      |
| Interface graphique | Java Swing |

### Compilation et exécution

Prérequis : un JDK et Maven.

```bash
# Compiler
mvn compile

# Exécuter (une fenêtre Swing s'ouvre ; la console accepte aussi des entrées)
java -cp target/classes com.r304.cardgame.App
```

L'application lance une fenêtre Swing et, en parallèle, une vue en ligne de commande qui lit depuis la console.
