import requests

def convert_currency(amount, from_currency, to_currency):
    """Converts a given amount from one currency to another using ExchangeRate API.
    Args:
        amount (float): The amount of money to convert.
        from_currency (str): The 3-letter base currency code, e.g., 'USD'.
        to_currency (str): The 3-letter target currency code, e.g., 'EUR'.
    """
    url = f"https://api.exchangerate-api.com/v4/latest/{from_currency.upper()}"
    response = requests.get(url)

    if response.status_code == 200:
        data = response.json()
        rate = data["rates"].get(to_currency.upper())

        if rate:
            converted = amount * rate
            print(f"💱 {amount} {from_currency.upper()} = {converted:.2f} {to_currency.upper()}")
        else:
            print("❌ Invalid target currency.")
    else:
        print("❌ Error fetching exchange rates.")

if __name__ == "__main__":
    convert_currency(100, "USD", "EUR")
