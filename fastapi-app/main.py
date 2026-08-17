from fastapi import FastAPI

app = FastAPI(title="Docker Learning FastAPI")


@app.get("/")
def root() -> dict[str, str]:
    return {"message": "Hello from FastAPI!"}


@app.get("/health")
def health() -> dict[str, str]:
    return {"status": "ok"}
