# EcsSim – University Resource Management Simulator

A simulation of a university's operations built in Java, modelling budget management, facility construction, staff hiring, and student capacity. The system simulates year-by-year university growth with financial constraints. Developed as coursework at the University of Southampton.

## Features

- **University Simulation** — Year-by-year simulation of budget allocation, facility building, and staff management
- **Facility Management** — Build and upgrade Halls, Labs, and Theatres with different costs and student capacities
- **Staff System** — Hire staff from a market, assign them to facilities, with skill-based teaching effectiveness
- **Budget Constraints** — Revenue from students balanced against construction and staffing costs
- **Estate Tracking** — Monitor total capacity, number of facilities, and maintenance costs
- **Human Resources** — Manage staff hiring, uninstructed students, and staffing levels

## Architecture

```
src/
├── EcsSim.java                    # Main simulator — runs yearly simulation loop
├── StaffReader.java               # Reads staff data from file
├── staff.txt                      # Staff data input file
├── facilities/
│   ├── Facility.java              # Base facility class
│   └── buildings/
│       ├── Building.java          # Abstract building with capacity and levels
│       ├── Hall.java              # Student accommodation (cost: 100)
│       ├── Lab.java               # Research laboratory (cost: 300)
│       └── Theatre.java           # Lecture theatre (cost: 200)
└── university/
    ├── University.java            # Core university model (budget, build, hire)
    ├── Estate.java                # Manages all facilities and capacity
    ├── HumanResource.java         # Staff assignment and management
    └── Staff.java                 # Individual staff member with skill level
```

## Tech Stack

- **Language:** Java
- **Concepts:** Object-Oriented Design, Inheritance, Simulation, File I/O

## Usage

```bash
cd src
javac EcsSim.java
java EcsSim
```

## Coursework Context

Built for **COMP1202 – Programming I** at the University of Southampton. The project demonstrates object-oriented design principles including inheritance, encapsulation, polymorphism, and simulation modelling.
