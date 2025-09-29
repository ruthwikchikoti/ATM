# ATM System - State Design Pattern Implementation

This project implements an ATM (Automated Teller Machine) system using the State Design Pattern to manage different states and eliminate complex nested if-else statements.

## Design Pattern Used
**State Pattern** - Allows an object to alter its behavior when its internal state changes. The object will appear to change its class.

## Project Structure
```
ATM/
├── models/
│   ├── Account.java          # Account entity with balance operations
│   └── ATMCard.java          # ATM card entity
├── states/
│   ├── ATMState.java         # State interface
│   ├── IdleState.java        # Initial state - waiting for card
│   ├── CardInsertedState.java# Card inserted - waiting for PIN
│   ├── PinValidatedState.java# PIN validated - showing menu
│   └── TransactionState.java # Processing transaction
├── ATMContext.java           # Main ATM context managing states
├── ATMDemo.java              # Demo application
└── README.md                 # This file
```

## UML Class Diagram

```
                    ┌─────────────────┐
                    │   ATMContext    │
                    ├─────────────────┤
                    │ - currentState  │
                    │ - currentCard   │
                    │ - currentAccount│
                    │ - accountDB     │
                    ├─────────────────┤
                    │ + insertCard()  │
                    │ + enterPin()    │
                    │ + selectTrans() │
                    │ + enterAmount() │
                    │ + ejectCard()   │
                    │ + setState()    │
                    └─────────────────┘
                            │
                            │ uses
                            ▼
                    ┌─────────────────┐
                    │  <<interface>>  │
                    │    ATMState     │
                    ├─────────────────┤
                    │ + insertCard()  │
                    │ + enterPin()    │
                    │ + selectTrans() │
                    │ + enterAmount() │
                    │ + ejectCard()   │
                    │ + cancelTrans() │
                    └─────────────────┘
                            ▲
                            │ implements
              ┌─────────────┼─────────────┐
              │             │             │
    ┌─────────────┐ ┌──────────────┐ ┌─────────────────┐
    │  IdleState  │ │CardInserted  │ │ PinValidated    │
    │             │ │   State      │ │    State        │
    └─────────────┘ └──────────────┘ └─────────────────┘
                            │
                            │
                    ┌──────────────┐
                    │Transaction   │
                    │   State      │
                    └──────────────┘

    ┌─────────────────┐         ┌─────────────────┐
    │    Account      │         │    ATMCard      │
    ├─────────────────┤         ├─────────────────┤
    │ - accountNumber │         │ - cardNumber    │
    │ - pin           │         │ - accountNumber │
    │ - balance       │         │ - isBlocked     │
    ├─────────────────┤         ├─────────────────┤
    │ + validatePin() │         │ + blockCard()   │
    │ + withdraw()    │         │ + isBlocked()   │
    │ + deposit()     │         └─────────────────┘
    │ + getBalance()  │
    └─────────────────┘
```
