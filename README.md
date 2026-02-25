# Java Collections & Passenger Management

A Java learning project covering Collections framework, JSON processing, SOLID principles and unit testing. The main module simulates an airline passenger management system with real-world data processing scenarios.

## Tech Stack

- Java 17
- Maven
- Gson (JSON parsing)
- Lombok
- JUnit 5 (unit tests)

## Modules

### ✈️ Passenger Management System (`System/`)

The core module — loads 20 passengers from a JSON file and processes them using various query operations.

**Entities:** `Passenger`, `Ticket`, `Luggage`, `SpecialServices`

**Service operations (`PassengerProcessingService`):**

| Method | Description |
|--------|-------------|
| `countPassengerAmount()` | Total number of passengers |
| `returnPassengerOlderThan(age)` | Filter passengers by minimum age |
| `returnPassengerByTicketNumber(number)` | Find passenger by ticket number |
| `countPassengersByClass(classType)` | Count passengers in ECONOMY or BUSINESS |
| `countByClass()` | Map of class type → passenger count |
| `returnTotalManifestWeight()` | Sum of all luggage weights |
| `returnSeatNumbers()` | List of all assigned seats |
| `returnPassengerWithMoreLuggage(minBags)` | Find passengers exceeding bag limit |
| `findTheOldestPassenger()` | Identify oldest passenger |
| `checkTheLuggageUnderLimit(weightLimit)` | Verify all luggage is within weight limit |
| `groupByServices()` | Group passengers by special service (INFANT, WHEELCHAIR, NONE) |

**Data source:** `src/main/resources/Passengers.json` — 20 passengers with realistic flight data

### 📚 Collections Examples (`Collections/example_1/`)

- **`CollectionsMain`** — List vs Set performance comparison (`contains()` on 1M elements)
- **`MapsMain`** — HashMap usage, grouping objects by city with `Map<String, List<T>>`

### 🔷 SOLID Principles (`solid/`)

Demonstrates Single Responsibility Principle — area calculation separated from output formatting:
- `AreaCalculator` — calculates total area of mixed shapes
- `ShapesPrinter` — formats result as JSON or CSV string

### 🧪 Set & Map Practice (`Practice_SetMap/`)

| Exercise | Topic |
|----------|-------|
| `LibraryInventory` | Set/Map for book management by genre and author |
| `StudentGradesRegistry` | Nested `Map<Student, Map<Subject, List<Grade>>>` |
| `ProductCategories` | Grouping products by category |
| `ShoppingCartMerge` | Merging multiple carts |
| `UniqueUsernames` | Set for duplicate detection |
| `WordFrequencyCounter` | Map for word occurrence counting |
| `FriendsConnections` | Set for mutual friend detection |

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   ├── System/                  # Airline passenger management
│   │   ├── Collections/example_1/   # List, Set, Map examples
│   │   ├── Practice_SetMap/         # Set & Map exercises
│   │   └── solid/                   # SOLID principles demo
│   └── resources/
│       └── Passengers.json          # Sample flight data (20 passengers)
└── test/
    └── java/
        └── System/                  # JUnit 5 tests for passenger service
```

## Running the Project

Run any module directly from IntelliJ IDEA, or via Maven:

```bash
mvn compile exec:java -Dexec.mainClass="System.Main"
```

## Running Tests

```bash
mvn test
```
