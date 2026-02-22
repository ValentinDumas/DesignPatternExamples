<p align="center">
  <img src="https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java 21"/>
  <img src="https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white" alt="Maven"/>
  <img src="https://img.shields.io/badge/Design%20Patterns-14-blueviolet?style=for-the-badge" alt="14 Patterns"/>
  <img src="https://img.shields.io/badge/License-MIT-blue?style=for-the-badge" alt="MIT License"/>
</p>

# 🧩 Design Pattern Examples — Gang of Four in Practice

> **A hands-on catalogue of classic GoF design patterns implemented in modern Java 21, with real-world inspired scenarios — from strategy-based combat systems to state-driven vending machines.**

---

## 💡 Why This Project?

Design patterns are best learned by doing, not just reading UML diagrams. This project provides **concrete, runnable implementations** of 14 GoF patterns organized as self-contained modules, each with its own domain scenario. Every pattern follows a unified `DesignPattern` contract, making it easy to explore and compare them.

### Patterns at a Glance

| Category | Pattern | Scenario |
|---|---|---|
| **Behavioral** | Strategy | Characters choosing weapons (Knife, Sword, Axe, Bow) |
| **Behavioral** | Observer | Weather station broadcasting updates to displays |
| **Behavioral** | Command | Home automation remote control with undo support |
| **Behavioral** | Template Method | Beverages with customizable preparation steps |
| **Behavioral** | Iterator | Restaurant menu traversal across different collections |
| **Behavioral** | State | Gumball machine with state-driven transitions |
| **Structural** | Decorator | Coffee shop order system with dynamic condiment wrapping |
| **Structural** | Adapter | Duck-to-Turkey adapter & Enumeration-to-Iterator bridge |
| **Structural** | Facade | Home theater system simplified behind a single interface |
| **Structural** | Composite | Recursive menu hierarchy with uniform component API |
| **Structural** | Proxy | Remote proxy for monitoring gumball machines |
| **Creational** | Factory | Pizza stores with regional ingredient factories |
| **Creational** | Singleton | Thread-safe single-instance patterns |
| **Compound** | MVC / Compound | Duck simulator combining Factory, Decorator & Composite |

---

## 🏗️ Architecture

```
                    ┌────────────────────────┐
                    │       Main.java        │
                    │  Runs all 14 patterns  │
                    └───────────┬────────────┘
                                │
                  ┌─────────────┴─────────────┐
                  │   «interface»              │
                  │   DesignPattern            │
                  │   + execute(): void        │
                  └─────────────┬──────────────┘
                                │ implements
        ┌───────────┬───────────┼───────────┬───────────┐
        │           │           │           │           │
        ▼           ▼           ▼           ▼           ▼
  ┌───────────┐ ┌────────┐ ┌─────────┐ ┌────────┐ ┌─────────┐
  │ Strategy  │ │Observer│ │ Command │ │Factory │ │  ...10  │
  │ Pattern   │ │Pattern │ │ Pattern │ │Pattern │ │  more   │
  └───────────┘ └────────┘ └─────────┘ └────────┘ └─────────┘
```

### 🔑 The Core Contract

```java
public interface DesignPattern {
    void execute();
}
```

> **💬 Why it matters:** Every pattern implements this common interface, so running any example is as simple as calling `execute()`. The `Main` class wires them all together for a full demo run.

---

## 📂 Project Structure

```
src/main/java/com/craftagents/
├── Main.java                          ← Entry point — runs all patterns
├── contract/
│   └── DesignPattern.java             ← Common interface for all patterns
│
├── strategy/                          ← 🗡️ Weapon behaviors for characters
│   ├── behavior/                        (WeaponBehavior, Axe, Sword, Knife, Bow)
│   └── character/                       (King, Queen, Knight, Troll)
│
├── observer/                          ← 🌦️ Weather station & display elements
│   ├── display/                         (CurrentConditions, Forecast, Statistics)
│   └── weather/                         (WeatherData, Subject, Observer)
│
├── decorator/                         ← ☕ Beverage + condiment wrapping
│   ├── beverage/                        (Espresso, HouseBlend, DarkRoast, Decaf)
│   └── condiment/                       (Milk, Mocha, Soy, Whip)
│
├── factory/                           ← 🍕 Pizza stores & ingredient factories
│   ├── pizza/                           (CheesePizza, ClamPizza, PepperoniPizza)
│   └── store/                           (NYPizzaStore, ChicagoPizzaStore)
│
├── singleton/                         ← 🔒 Thread-safe single instances
├── command/                           ← 🎮 Remote control with undo
│   ├── commands/                        (Light, Stereo, GarageDoor, CeilingFan)
│   ├── invokers/                        (SimpleRemote, RemoteControl, WithUndo)
│   └── receivers/                       (Light, Stereo, GarageDoor, CeilingFan)
│
├── adapter/                           ← 🔌 Duck ↔ Turkey, Enumeration ↔ Iterator
├── facade/                            ← 🎬 Home theater simplified
├── templatemethod/                    ← 🍵 Beverage preparation steps
├── iterator/                          ← 📋 Menu traversal
├── composite/                         ← 🌳 Recursive menu hierarchy
├── state/                             ← 🎰 Gumball machine states
├── proxy/                             ← 📡 Remote gumball monitor
└── compound/mvc/                      ← 🦆 Duck simulator (Factory + Decorator + Composite)
```

---

## 🚀 Getting Started

### Prerequisites

- **Java 21+**
- **Maven 3.8+** (or use the included Maven Wrapper)

### Run

```bash
# Clone the repository
git clone https://github.com/ValentinDumas/DesignPatternExamples.git
cd DesignPatternExamples

# Compile and run all pattern demos
mvn compile exec:java -Dexec.mainClass="com.craftagents.Main"

# Build the project
mvn clean package
```

---

## 🎯 Skills Demonstrated

- **Gang of Four Patterns** — 14 classic patterns implemented with real-world scenarios
- **SOLID Principles** — Open/Closed, Single Responsibility, Dependency Inversion throughout
- **Interface-Based Polymorphism** — Unified `DesignPattern` contract across all examples
- **Clean Code** — Expressive naming, clear package boundaries, self-documenting structure
- **Domain Modeling** — Each pattern uses a memorable, concrete domain (weapons, coffee, pizza, etc.)
- **Modern Java** — Built with Java 21 features and idioms

---

## 📄 License

This project is licensed under the **MIT License** — see the [LICENSE](LICENSE) file for details.

---

<p align="center">
  <sub>Built with ☕ and a passion for clean architecture</sub>
</p>