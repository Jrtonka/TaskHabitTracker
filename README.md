Task & Habit Tracker

A simple Java console app for managing daily tasks and habits. It uses Object-Oriented Programming (OOP), saves data to a data.csv file, and runs a small background reminder thread.

Features

Add Task: Add a one-time task with a title and due date.

Add Habit: Add a repeatable habit that counts your streak.

View All Items: See all tasks and habits together in one list.

Complete Item by ID: Mark a task [DONE] or increase a habit's streak by 1.

Auto-Save (data.csv): Saves your items automatically and loads them back when you restart.

Reminder Thread: A background Runnable thread checks every 20 seconds if you still have unfinished tasks.

Files in src/

Item.java – Abstract parent class for all items (id, title, completed).

Task.java – Subclass of Item for one-time tasks with a due date.

Habit.java – Subclass of Item for repeatable habits with a streak counter.

TrackerService.java – Stores items in a List<Item> and handles adding, viewing, and completing them.

CsvStorage.java – Reads and writes items to data.csv.

Main.java – Runs the console menu and starts the background reminder thread.

How to Run

Open the project in IntelliJ IDEA.

Open src/Main.java.

Click Run 'Main.main()' (Shift + F10).

Type 1–5 in the console to use the menu.