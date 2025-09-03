import os
from fastapi import FastAPI, Request
from pydantic import BaseModel

app = FastAPI(
    title="My Docker API",
    description="API for managing Docker containers",
    version="1.0.0"
)

@app.get("/heath")
async def health_check():
    return {"status": "ok"}

class SampleRequestBody(BaseModel):
    message: str = 'ping'

@app.post('/ping')
async def create_request(request: Request, message: SampleRequestBody):
    return {
        'message': 'pong',
        'client': {
            'host': request.client.host,
            'port': request.client.port,
            'scheme': request.url.scheme
        },
        'headers': {k: v for k, v in request.headers.items()}
    }

@app.get('/secrets')
async def read_secret():
    secret_value = os.getenv('APP_SECRET')
    return {
        'secret': secret_value
    }
