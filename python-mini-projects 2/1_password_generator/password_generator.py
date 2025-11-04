import random
import string

def generate_password(length=12):
    """Generates a random password with letters, digits, and punctuation.
    Args:
        length (int): Desired password length.
    Returns:
        str: A randomly generated password string.
    """
    # Build the allowed character set: letters + digits + punctuation
    characters = string.ascii_letters + string.digits + string.punctuation
    # Pick 'length' random characters and join into a string
    password = ''.join(random.choices(characters, k=length))
    return password

if __name__ == "__main__":
    # Example: generate a 16-char password
    print("🔐 Randomly Generated Password:")
    print(generate_password(16))
