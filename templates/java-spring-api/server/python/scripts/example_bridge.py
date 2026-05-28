def handle(payload):
    name = payload.get("name", "world")
    return {
        "message": f"hello {name}",
        "received": payload,
    }
