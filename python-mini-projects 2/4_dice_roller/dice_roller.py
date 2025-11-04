import random

def roll_dice(num_dice=1):
    """Rolls a given number of dice and prints the results.
    Args:
        num_dice (int): How many six-sided dice to roll.
    """
    # Generate 'num_dice' random integers between 1 and 6
    rolls = [random.randint(1, 6) for _ in range(num_dice)]
    print(f"🎲 You rolled: {', '.join(map(str, rolls))}")
    print(f"Total: {sum(rolls)}")

if __name__ == "__main__":
    while True:
        try:
            num = int(input("How many dice? (0 to quit): "))
            if num == 0:
                break
            roll_dice(num)
        except ValueError:
            print("Please enter a number.")
