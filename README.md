# Iron Peak Gym

A JavaFX desktop **gym management system** with a modern dark theme. It lets
staff register members, view membership plans, process payments, and manage
members from an admin dashboard — with member data persisted to a plain-text
file.

## Features

| Screen | File | What it does |
| --- | --- | --- |
| Home | `Main.java` | Landing screen with navigation tiles to all sections |
| Register Member | `RegisterScreen.java` | Register a new member (name, age 10–100, plan) with validation; saved immediately |
| Membership Plans | `PlansScreen.java` | Shows the three plans with prices and features |
| Payment | `PaymentScreen.java` | Process a payment by member/plan/amount with validation |
| Admin Login | `adminLoginScreen.java` | Staff login (demo credentials below) |
| Members Dashboard | `MembersDashboard.java` | Admin-only view: plan statistics and the full members table |
| Support / Contact | `SupportScreen.java` | Gym contact details and a message box with send feedback |

### Membership plans

| Plan | Price | Features |
| --- | --- | --- |
| Basic | EGP 499 /month | 1 visit/day, locker access, basic equipment |
| Premium | EGP 799 /month | Unlimited visits, personal locker, all equipment, group classes |
| VIP | EGP 999 /month | Unlimited visits, private locker, all equipment, group classes, 1 PT session/month, priority booking |

### Demo admin login

| Username | Password |
| --- | --- |
| `admin` | `123` |

> These credentials are hardcoded for demonstration purposes.

## Screenshots

| Home screen | Register Member |
| --- | --- |
| ![Home screen](<ScreenShots/Screenshot 2026-12-11 152126.png>) | ![Register Member](<ScreenShots/Screenshot 2026-12-11 152214.png>) |

| Admin dashboard |
| --- |
| ![Admin dashboard](<ScreenShots/Screenshot 2026-12-11 152442.png>) |

## Tech stack

- **Language:** Java (JDK 17+; developed and tested with Java 26)
- **UI:** JavaFX 26 (`javafx.controls`, `javafx.graphics`, `javafx.base`) — no FXML, all UI built in code
- **Storage:** flat file (`members.txt`, CSV) — no database
- **IDE:** IntelliJ IDEA project (`GymProject2.iml`); no build tool (Maven/Gradle)

## OOP concepts used

- **Inheritance:** `Member extends Person` (`name`, `age` inherited; `plan` added)
- **Encapsulation:** private fields with getters in the model classes
- **Collections:** members kept in an `ArrayList<Member>` managed by `Gym`
- **File I/O:** members are loaded/saved to `members.txt` on startup and on every change
- **Separation of concerns:** one class per screen, shared theme helpers in `Main`

## Project structure

```text
Iron-Peak-Gym/
├── Main.java                 # Home screen + shared theme/style helpers (entry point)
├── Gym.java                  # Static member list + members.txt load/save
├── Person.java               # Base model: name, age
├── Member.java               # Member extends Person (+ plan)
├── RegisterScreen.java       # Register Member window
├── PlansScreen.java          # Membership Plans window
├── PaymentScreen.java        # Payment window
├── adminLoginScreen.java     # Admin Login window
├── MembersDashboard.java     # Admin dashboard (stats + members table)
├── SupportScreen.java        # Support / Contact window
├── members.txt               # Member data (CSV, created/updated at runtime)
└── GymProject2.iml           # IntelliJ module file
```

## Getting started

### Prerequisites

- JDK 17 or newer
- [JavaFX SDK](https://gluonhq.com/products/javafx/) (tested with JavaFX 26)
- IntelliJ IDEA (recommended) or any Java IDE

### Run with IntelliJ IDEA

1. Clone the repository and open the project folder in IntelliJ IDEA.
2. Make sure a JDK is configured for the project
   (*File → Project Structure → Project → SDK*).
3. Add the JavaFX SDK `lib` folder as a project library
   (*File → Project Structure → Libraries → + → Java library…*)
   if it is not already listed.
4. Run `Main.main()`.

### Run from the command line

Replace `<path-to-javafx-sdk>` with your JavaFX SDK folder, and run from the
project root (so `members.txt` is loaded/saved next to the sources):

```bash
javac --module-path <path-to-javafx-sdk>/lib --add-modules javafx.controls,javafx.graphics -d out *.java

java --module-path <path-to-javafx-sdk>/lib --add-modules javafx.controls,javafx.graphics -cp out Main
```

On Windows (PowerShell):

```powershell
javac --module-path C:\path\to\javafx-sdk-26\lib --add-modules javafx.controls,javafx.graphics -d out *.java
java --module-path C:\path\to\javafx-sdk-26\lib --add-modules javafx.controls,javafx.graphics -cp out Main
```

## Data storage

Members are stored in `members.txt` in the project root, one member per line:

```text
name,age,plan
```

Example:

```text
ahmed,25,VIP
yossef,20,Premium
zizo,23,Basic
```

The file is loaded when the app starts and rewritten every time a member is
registered. Delete members by editing the file directly.

## Notes

- Payment processing and support messages provide UI feedback only — they are
  not persisted or charged.
- Admin credentials are hardcoded (`admin` / `123`) for demonstration.
- Adding, editing, and deleting members from the dashboard is not implemented
  yet; registration is the only write path.
