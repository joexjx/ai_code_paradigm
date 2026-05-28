import re
from collections import Counter


POSITIVE = {"good", "great", "fast", "stable", "clean", "useful", "excellent", "happy", "success", "love"}
NEGATIVE = {"bad", "slow", "error", "failed", "bug", "risk", "blocked", "unstable", "sad", "hate"}
STOPWORDS = {
    "the", "a", "an", "and", "or", "to", "of", "in", "for", "with", "is", "are",
    "this", "that", "it", "on", "as", "by", "be", "we", "you", "i"
}


def handle(payload):
    title = payload.get("title", "")
    content = payload.get("content", "")
    text = f"{title} {content}".strip()
    words = re.findall(r"[A-Za-z0-9_]+", text.lower())
    word_count = len(words)
    char_count = len(content)
    positive = sum(1 for word in words if word in POSITIVE)
    negative = sum(1 for word in words if word in NEGATIVE)
    score = 0.5
    if positive or negative:
        score = (positive + 1) / (positive + negative + 2)
    if score >= 0.62:
        tone = "positive"
    elif score <= 0.38:
        tone = "negative"
    else:
        tone = "neutral"

    candidates = [word for word in words if len(word) > 3 and word not in STOPWORDS]
    keywords = [word for word, _ in Counter(candidates).most_common(5)]
    summary_source = content.strip().replace("\n", " ")
    summary = summary_source[:180] + ("..." if len(summary_source) > 180 else "")

    return {
        "summary": summary,
        "tone": tone,
        "wordCount": word_count,
        "charCount": char_count,
        "score": round(score, 4),
        "keywords": keywords,
    }
