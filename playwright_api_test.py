import asyncio
from playwright.async_api import async_playwright

BASE_URL = "https://restful-booker.herokuapp.com"

async def run():
    async with async_playwright() as pw:
        request_context = await pw.request.new_context(base_url=BASE_URL)

        print("Checking /ping...")
        ping = await request_context.get("/ping")
        print("/ping status", ping.status)

        print("Authenticating /auth...")
        auth_response = await request_context.post(
            "/auth",
            data={
                "username": "admin",
                "password": "password123"
            },
            headers={"Content-Type": "application/json"}
        )
        print("/auth status", auth_response.status)
        auth_body = await auth_response.json()
        print("/auth token present", "token" in auth_body)

        print("Creating booking /booking...")
        booking_payload = {
            "firstname": "Jim",
            "lastname": "Brown",
            "totalprice": 111,
            "depositpaid": True,
            "bookingdates": {
                "checkin": "2018-01-01",
                "checkout": "2019-01-01"
            },
            "additionalneeds": "Breakfast"
        }
        booking_response = await request_context.post(
            "/booking",
            data=booking_payload,
            headers={"Content-Type": "application/json"}
        )
        print("/booking status", booking_response.status)
        booking_body = await booking_response.json()
        print("Booking created id", booking_body.get("bookingid"))

        await request_context.dispose()

if __name__ == "__main__":
    asyncio.run(run())
