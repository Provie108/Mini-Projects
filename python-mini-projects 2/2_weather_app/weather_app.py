import requests

def get_weather(city_name, api_key):
    """Fetches weather data for a given city using OpenWeatherMap API.
    Args:
        city_name (str): e.g. 'Dublin'
        api_key (str): Your OpenWeatherMap API key
    """
    base_url = "https://api.openweathermap.org/data/2.5/weather"
    params = {"q": city_name, "appid": api_key, "units": "metric"}

    # Send GET request
    response = requests.get(base_url, params=params)

    if response.status_code == 200:
        data = response.json()
        print(f"🌦️ Weather in {city_name}:")
        print(f"Temperature: {data['main']['temp']}°C")
        print(f"Condition: {data['weather'][0]['description'].title()}")
        print(f"Humidity: {data['main']['humidity']}%")
    else:
        print("❌ City not found or error with API key.")

if __name__ == "__main__":
    # Replace with your actual OpenWeatherMap API key
    api_key = "YOUR_API_KEY_HERE"
    get_weather("Dublin", api_key)
