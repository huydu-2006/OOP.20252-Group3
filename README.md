# Interactive Simulation of Ecosystem Food Chains

Capstone project for the **Object-Oriented Programming** course, 2025.2 semester.

The application is a Java Swing simulation of a small ecosystem on a 2D grid. Plants, herbivores, and carnivores live in the same environment, consume energy, move, reproduce, die, and affect population and energy-flow statistics over time.

## Demo Video

Demo video link: **[Demo](https://drive.google.com/file/d/14zmDEEGH4PL98TQXqaSGftrwL8d8KXRN/view?usp=drive_link)**
## Team Members and Assignment
| Member                | Student ID | Main assignment                                                                                                                               | Contribution |
| --------------------- | ---------- |-----------------------------------------------------------------------------------------------------------------------------------------------| ------------ |
| Do Huy Du             | 202417108  | Project structure, model engine, grid model, configuration, undo/redo snapshots, integration fixes, general and package design diagrams       | 20%          |
| Nguyen Tran Nhat Minh | 202417166  | Swing UI screens, configuration flow, use case diagram, UI class diagram, controller connection, UI refinements                               | 20%          |
| Nguyen Quang Minh     | 202417164  | Tracker package, population and energy statistics, JFreeChart integration, chart panels, tracker tests and diagrams                           | 20%          |
| Nguyen Dang Duong     | 202417117  | Animal hierarchy behavior, movement, eating, reproduction logic, organism tests and stress tests, organism tests and diagrams, report.        | 20%          |
| Vu Anh Duc            | 202417113  | Organism aging/death support, early MVC/controller support, model behavior refinements, organism and controller diagrams, presentation slide. | 20%          |

## Project Overview

The simulator models a food chain with three organism types:

- **Plants** photosynthesize, gain energy, and are periodically spawned by the simulation engine.
- **Herbivores** move through the grid, search for plants, eat plants, lose energy over time, and reproduce when their energy is high enough.
- **Carnivores** search for herbivores, eat them, lose energy over time, and reproduce under configured conditions.

Users can choose a predefined scenario or create a custom initial population, then run the simulation step by step or continuously. The UI also supports runtime controls, population charts, energy charts, reset, undo, and redo.

## Main Features

- Swing GUI with main menu, configuration, simulation, help, and about screens.
- Scenario selection: Balanced, Overpopulation, Extinction, or Custom.
- Grid-based ecosystem rendering with separate organism renderers.
- Simulation controls: Start, Pause, Step, Reset, Undo, Redo, and Back.
- Runtime settings for simulation speed and birth-rate multiplier.
- Population tracking for plants, herbivores, and carnivores.
- Energy tracking for trophic levels and ecosystem health calculations.
- JFreeChart-based statistics dialogs.
- Manual test classes for grid, engine, tracker, and organism behavior.
## Architecture

The code is organized around an MVC-like structure:

- `main.java.MainApp`: application entry point and top-level `JFrame`.
- `main.java.controller`: connects the Swing view with the simulation engine.
- `main.java.model.engine`: simulation loop, scenarios, configuration, factories, and history snapshots.
- `main.java.model.grid`: 2D grid and cell model.
- `main.java.model.organism`: organism hierarchy and behavior interfaces.
- `main.java.model.tracker`: population and energy tracking.
- `main.java.view`: Swing screens, panels, reusable components, and grid rendering.

## Project Structure

```text  
.
├── README.md
├── lib/
│   ├── jcommon-1.0.24.jar
│   └── jfreechart-1.5.6.jar
├── design/
│   ├── GeneralClassDiagram/ 
│   ├── UseCaseDiagram/
│   └── main/java/
│       ├── controller/
│       ├── model/
│       │   ├── engine
│       │   ├── grid
│       │   └── organism
│       └── view/
├── presentation/
├── report/
└── src/
    ├── main/
    │   └── java/
    │       ├── MainApp.java
    │       ├── controller/
    │       ├── model/
    │       └── view/
    └── test/main/java/
        └── model/
```  

## External Libraries

This project uses these following external charting libraries:
- `lib/jfreechart-1.5.6.jar`
- `lib/jcommon-1.0.24.jar`

These libraries are used only for rendering population and energy charts in the Swing UI. In our repo, we have put them in lib/ folder.

## Requirements

- Java Development Kit (JDK) 21 or later is recommended.
- IntelliJ IDEA is recommended since it's easy to use.
- Full screen mode when running app.
## How to Run

### Option 1: IntelliJ IDEA

1. Open the project directory in IntelliJ IDEA.
2. Make sure `lib/jfreechart-1.5.6.jar` and `lib/jcommon-1.0.24.jar` are added as project libraries.
3. Use `src` as the source root.
4. Run `main.java.MainApp`.

### Option 2: VS Code

1. Install the **Extension Pack for Java** (Microsoft) from the VS Code marketplace.
2. Open the project folder (`OOP.20252-03`) in VS Code.
3. Add the JFreeChart libraries to the project classpath:
    - Open the **Java Projects** view in the sidebar.
    - Under **Referenced Libraries**, click the `+` icon and add both:
        - `lib/jfreechart-1.5.6.jar`
        - `lib/jcommon-1.0.24.jar`
4. Open `src/main/java/MainApp.java`.
5. Click **Run** above the `main` method, or press `F5` to launch the application.
### First-time usage

1. From the **Main Menu**, click **Start** to open the configuration screen.
2. Choose a scenario (Balanced / Overpopulation / Extinction) or **Custom** and set the grid size and initial populations.
3. Click **Confirm** to enter the simulation screen.
4. Use the right sidebar:
    - **Start / Pause / Step** to control the simulation loop.
    - **Undo / Redo** to navigate the snapshot history.
    - **Reset** to restart with the same configuration.
    - **Runtime Settings** to adjust speed and birth-rate multiplier on the fly.
5. Open the population and energy chart dialogs from the stats panel to view trends.
## Design Documents

Astah UML files and exported PNG images are stored in `design/`:

- Use case diagram: `design/UseCaseDiagram/`
- General class diagram: `design/GeneralClassDiagram/`
- Engine package class diagrams: `design/main/java/model/engine/`
- Grid package class diagrams: `design/main/java/model/grid/`
- Tracker package class diagrams: `design/main/java/model/tracker/`
- View package class diagrams: `design/main/java/view/`