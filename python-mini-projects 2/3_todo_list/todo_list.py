import os
from datetime import datetime

TODO_FILE = "todo.txt"

def load_tasks():
    """Load existing tasks from the text file."""
    if os.path.exists(TODO_FILE):
        with open(TODO_FILE, "r") as f:
            return f.read().splitlines()
    return []

def save_tasks(tasks):
    """Save all tasks back to the file."""
    with open(TODO_FILE, "w") as f:
        f.write("\n".join(tasks))

def show_tasks(tasks):
    """Display all current tasks."""
    if not tasks:
        print("✅ No tasks yet!")
    else:
        print("\nYour To-Do List:")
        for i, task in enumerate(tasks, 1):
            print(f"{i}. {task}")
        print()

def add_task(tasks):
    """Add a new task with an automatic timestamp (and optional deadline)."""
    task_name = input("Enter new task: ")
    deadline = input("Enter deadline (optional, e.g. 2025-11-10): ").strip()

    timestamp = datetime.now().strftime("%Y-%m-%d %H:%M")
    entry = f"{task_name} (added {timestamp})"

    if deadline:
        entry += f" | deadline: {deadline}"

    tasks.append(entry)
    save_tasks(tasks)
    print("✅ Task added!")

def remove_task(tasks):
    """Remove a task by its number."""
    show_tasks(tasks)
    try:
        index = int(input("Task number to remove: ")) - 1
        if 0 <= index < len(tasks):
            removed = tasks.pop(index)
            save_tasks(tasks)
            print(f"🗑️ Removed: {removed}")
        else:
            print("❌ Invalid task number.")
    except ValueError:
        print("❌ Please enter a valid number.")

def main():
    tasks = load_tasks()
    while True:
        print("\nOptions: [A]dd  [R]emove  [V]iew  [Q]uit")
        choice = input("Choose: ").strip().lower()

        if choice == "a":
            add_task(tasks)
        elif choice == "r":
            remove_task(tasks)
        elif choice == "v":
            show_tasks(tasks)
        elif choice == "q":
            print("👋 Goodbye!")
            break
        else:
            print("❌ Invalid option, please choose again.")

if __name__ == "__main__":
    main()
