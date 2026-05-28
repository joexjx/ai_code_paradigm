export interface DemoNote {
  id: number
  title: string
  content: string
  summary: string
  tone: "positive" | "neutral" | "negative"
  wordCount: number
  charCount: number
  score: number
  keywords: string[]
  createdAt: string
}

interface ApiEnvelope<T> {
  code: number
  message: string
  data: T
}

const API_BASE = import.meta.env.VITE_API_BASE || "http://localhost:18088/api"

async function request<T>(path: string, init?: RequestInit): Promise<T> {
  const response = await fetch(`${API_BASE}${path}`, {
    headers: {
      "Content-Type": "application/json",
      ...(init?.headers || {}),
    },
    ...init,
  })
  const body = (await response.json()) as ApiEnvelope<T>
  if (!response.ok || body.code !== 200) {
    throw new Error(body.message || `Request failed: ${response.status}`)
  }
  return body.data
}

export function getNotes() {
  return request<DemoNote[]>("/notes")
}

export function createNote(payload: { title: string; content: string }) {
  return request<DemoNote>("/notes", {
    method: "POST",
    body: JSON.stringify(payload),
  })
}
