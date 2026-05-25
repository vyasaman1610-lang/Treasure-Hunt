# Treasure Hunt Graph Simulator

An interactive Java Swing application that simulates a treasure hunt using graph traversal concepts. Users can create nodes, connect paths, and run a simulation where treasure hunters compete to maximize profit while traveling across the map.

---

## 🚀 Features

- Interactive graph creation
- Add nodes dynamically
- Connect nodes with weighted edges
- Treasure hunt simulation
- Random hunter destination assignment
- Profit calculation system
- Winner detection
- Real-time graph rendering using Java Swing

---

## 🛠️ Tech Stack

- Java
- Java Swing
- AWT Graphics
- Collections Framework

---

## 🎮 Controls

| Action | Input |
|---|---|
| Add Node | Left Click |
| Connect Nodes | Right Click |
| Run Simulation | RUN Button |

---

## 📌 How It Works

### 1. Create Nodes
Left click anywhere on the canvas to create graph nodes.

### 2. Connect Nodes
Right click two nodes to create a weighted edge between them.

### 3. Start Simulation
Press the `RUN` button to begin the treasure hunt.

The program automatically assigns:
- **East-Blue** → Source node
- **Cave** → Destination
- **Mountain** → Destination
- **Sea-Floor** → Destination

Treasure hunters:
- Luffy
- Law
- Blackbeard

The system calculates:
- Shortest path
- Food cost
- Fuel cost
- Final profit

The hunter with the highest profit wins.

---

## 💰 Cost Formula

### Food Cost
```java
(distance / 5) * 100
```

### Fuel Cost
```java
distance * 40
```

### Profit
```java
profit = treasureValue - (foodCost + fuelCost)
```

---

## 📂 Project Structure

```bash
.
├── Main.java
└── README.md
```

---

## ▶️ Run Locally

### Compile
```bash
javac Main.java
```

### Run
```bash
java Main
```

---

## 📸 Screenshots

Add screenshots of your application here.

```bash
screenshots/app.png
```

---

## 🔮 Future Improvements

- Full Dijkstra Algorithm
- Drag-and-drop nodes
- Save/Load graph support
- Animated shortest paths
- Better UI styling
- Custom edge weights
- Multiplayer simulation
- Sound effects

---

## 📋 Sample Output

```text
Hunter: Luffy
Destination: Cave
Distance: 12
Food Cost: 200
Fuel Cost: 480
Profit: -180

🏆 WINNER: Law
```

---

## 📄 License

This project is licensed under the MIT License.

---

## 👨‍💻 Author

Made with Java Swing 🚀
