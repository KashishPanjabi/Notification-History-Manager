# Notification History Manager

A Java console application that stores and manages notification history using a **stack** data structure. It works like the notification panel on a phone: the newest notification is always shown first, and older ones stay below it.

## Problem Statement
Apps and devices receive many notifications every day. Users usually want to see the most recent ones first, remove the latest one, or clear everything at once. This project models that behaviour using a stack, where the last notification added is the first one accessed.

## Objective
- Show a practical use of the stack data structure.
- Implement stack operations (push, pop, display) in Java.
- Handle edge cases such as an empty history or a full stack.

## Features
- **Receive a notification:** adds a new notification to the top of the stack (push).
- **Remove the latest notification:** deletes the most recent one (pop).
- **View history:** displays all notifications, latest first.
- **Clear history:** removes all notifications at once.
- **Menu-driven interface:** the user picks an option until they choose to exit.

## How It Works
The program uses an **array-based stack** with a `top` pointer.

| Operation | What happens |
|-----------|--------------|
| Push | `top` moves up and the new notification is stored |
| Pop | the notification at `top` is removed and `top` moves down |
| Display | prints from `top` down to the first notification |
| Clear | `top` is reset to -1, so the stack becomes empty |

Because a stack follows **Last In, First Out (LIFO)**, the latest notification is always the first one displayed or removed.

## Concepts Used
- Stack (array implementation)
- Classes and objects
- Menu-driven programs with `Scanner`
- Conditions and loops

## Requirements
- Java JDK 8 or higher
- VS Code or any terminal

## How to Run
**In VS Code:** open `NotificationHistoryManager.java` and click the **Run** button at the top right.

**In a terminal:**
```
javac NotificationHistoryManager.java
java NotificationHistoryManager
```

## Sample Output
```
Received: Notification 1
Received: Notification 2
--- Notification History (latest first) ---
Notification 2
Notification 1
```

## Future Scope
- Store notifications in a file so they are saved after closing the program
- Add timestamps to each notification
- Build a graphical interface
