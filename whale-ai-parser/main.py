import re
from fastapi import FastAPI
from pydantic import BaseModel

app = FastAPI(
    title="Whale CMS - AI Email Parser",
    description="Lightweight service for parsing confirmation emails and extracting key fields",
    version="1.0.0",
)


class EmailParseRequest(BaseModel):
    subject: str
    body: str
    sender: str = ""


class EmailParseResponse(BaseModel):
    is_confirmation: bool
    container_no: str | None = None
    confirmed_date: str | None = None
    status: str | None = None
    confidence: float = 0.0


CONTAINER_NO_PATTERN = re.compile(r"[A-Z]{4}\d{7}")
DATE_PATTERN = re.compile(r"\d{4}-\d{2}-\d{2}|\d{2}/\d{2}/\d{4}")
CONFIRMATION_KEYWORDS = ["confirmed", "confirmation", "approved", "accepted", "pencilled"]


@app.get("/health")
def health_check():
    return {"status": "ok", "service": "whale-ai-parser"}


@app.post("/parse", response_model=EmailParseResponse)
def parse_email(request: EmailParseRequest):
    """Rule-based email parser (prototype level).
    Extracts container numbers, dates, and checks for confirmation intent.
    """
    text = f"{request.subject} {request.body}".lower()

    is_confirmation = any(kw in text for kw in CONFIRMATION_KEYWORDS)

    container_match = CONTAINER_NO_PATTERN.search(request.body.upper())
    container_no = container_match.group() if container_match else None

    date_match = DATE_PATTERN.search(request.body)
    confirmed_date = date_match.group() if date_match else None

    confidence = 0.0
    if is_confirmation:
        confidence += 0.5
    if container_no:
        confidence += 0.3
    if confirmed_date:
        confidence += 0.2

    status = "CONFIRMED" if is_confirmation else "UNKNOWN"

    return EmailParseResponse(
        is_confirmation=is_confirmation,
        container_no=container_no,
        confirmed_date=confirmed_date,
        status=status,
        confidence=confidence,
    )
