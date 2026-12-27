# Online Voting System

A desktop voting application in Java Swing. Voters sign up, log in and cast one vote. An admin manages the voter list. Data is kept in simple text files, so no database is needed.


https://github.com/user-attachments/assets/8cac6a0e-71fc-4ff3-97de-09ca04915745


> This is a student project for learning Java. It is not an official election service and is not connected to any election commission or party. All voters and candidates in it are made up. Please do not enter a real NID number.

![Voting page](docs/screenshots/vote.jpg)

## Features

- **Voter:** create an account, log in, choose a candidate, submit one vote, see the live count
- **One vote per voter:** a second try is refused
- **Admin:** separate login, view all voters in a table, add, edit and delete voters

| Home | Login |
| --- | --- |
| ![Home](docs/screenshots/home.jpg) | ![Login](docs/screenshots/login.jpg) |
| **Result** | **Voter management** |
| ![Result](docs/screenshots/result.jpg) | ![Voters](docs/screenshots/voters.jpg) |

## Run it

You need JDK 8 or newer.

```bash
git clone https://github.com/Swadhin-genZ/OnlineVotingSystem.git
cd OnlineVotingSystem
javac -encoding UTF-8 Start.java
java Start
```

Run it from the project folder so it can find `images/` and `data/`.

### Demo accounts

| Role | Login | Password |
| --- | --- | --- |
| Voter | `1000000001`, `1000000002` or `1000000003` | `demo123` |
| Admin | `Admin` | `Admin` |

## How the code is organised

| Part | Classes |
| --- | --- |
| Start screen | `FrontPage` |
| Accounts | `SignUp`, `User`, `LogIn` (abstract), `UserLogIn`, `AdminLogIn` |
| Dashboards | `Homepage`, `UserHomepage`, `AdminHomepage` |
| Voting | `UserVotingPage` |
| Voter management | `UserData`, `AddUserFrame`, `EditUserData` |

It practises core object-oriented ideas: an abstract login class with two versions, inheritance between dashboards, encapsulation in `User`, event listeners and file reading and writing.

## Known limits

- Votes are counted in memory and reset when the program closes.
- Passwords are saved as plain text. A real system would hash them.
- The Update, Help, Reset Voter and Security buttons are not built yet.

## Author

Md. Rashedul Islam Shadhin, BSc in Computer Science and Engineering, American International University-Bangladesh
