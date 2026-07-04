# 🌌 Stellar Fusion Collapse Engine

A real-time 2D astrophysics sandbox simulation that models **Hydrostatic Equilibrium**—the cosmic tug-of-war that keeps stars alive. Built entirely in Java using native libraries (`Swing` and `AWT`), this project simulates the delicate balance between inward gravitational collapse and outward thermal fusion radiation pressure.

---

## 🕹️ Gameplay & Concept

In a living star, gravity pulls all matter toward the core, while nuclear fusion explosions push energy outward. Your mission is to maintain this equilibrium. 

* **The Objective:** Keep the stellar plasma swarm floating safely within the critical boundary thresholds.
* **The Challenge:** As time passes, the star fuses lighter elements into heavier ones (Hydrogen ➡️ Helium ➡️ Carbon ➡️ Iron). The core density increases, making gravity progressively stronger and the star much more volatile to control.

### 💀 Failure States
* **Gravitational Collapse (Black Hole):** If you let the particles fall too close to the center coordinate point, gravity wins and collapses the star into a singularity.
* **Thermal Explosion (Supernova):** If you spam the fusion pulse button too rapidly, radiation pressure wins, tearing the star's outer layers apart into a supernova.

---

## 🎮 Controls

| Key | Action | Description |
| :--- | :--- | :--- |
| **`SPACEBAR`** | **Trigger Fusion Pulse** | Generates an outward kinetic shockwave from the core. (Consumes fuel) |
| **`R`** | **Reset Simulation** | Available on the Game Over screen to restart the stellar lifecycle. |

---

## 🔬 Core Physics Engine Features

1. **Inward Vector Fields:** Simulates Newton's gravity mechanics pulling thousands of isolated plasma objects toward an absolute central attractor coordinate point `(X, Y)`.
2. **Viscous Damping Drag:** Implements fluid-like air resistance to stabilize particle velocity vectors and prevent chaotic hyper-explosions.
3. **Mass Density Shifting:** Automatically scales the gravity intensity coefficients dynamically over runtime milestones as the star evolves across elemental lifecycle stages.
4. **Trajectory Warning Indicators:** Renders explicit dashed threshold bounding lines to visually notify the user of imminent collapse or explosion states.

---

## 🛠️ Compilation & Execution

This application has **zero external dependencies** and runs completely on standard Java Development Kits (JDK 8 or higher).

1. Clone or download the repository.
2. Save the main file as `Main.java`.
3. Open your terminal or command prompt in the directory containing the file.
4. Compile the source code:
   ```bash
   javac Main.java
   ```
5. Run the compiled application:
   ```bash
   java Main
   ```

---

## 🎨 Visual Themes

The project features a high-density abstract visual design layout:
* **Deep Space Void:** Dark canvas background optimizing particle color contrast.
* **Glowing Stellar Cores:** Real-time color-shifting particles indicating current element stages (Yellow ➡️ Orange ➡️ Magenta ➡️ Cyan).
* **Heads-Up Display (HUD):** Live data feeds displaying your current survival time, element matrix status, active gravity values, and a fuel corridor gauge.
