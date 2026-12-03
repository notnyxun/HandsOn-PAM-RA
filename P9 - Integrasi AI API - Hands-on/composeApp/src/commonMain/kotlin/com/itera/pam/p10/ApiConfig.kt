package com.itera.pam.p10

// Kunci API dibaca dari local.properties (Android BuildConfig) atau
// environment variable (Desktop/iOS) lewat expect/actual getGeminiApiKey().
// Dengan cara ini, tidak ada kunci asli yang tertulis di kode sumber atau
// ikut ter-commit ke Git.
//
// Cara setup lokal (di file local.properties yang sudah ada di .gitignore):
//   GEMINI_API_KEY=isi-kunci-dari-aistudio.google.com-apikey
fun geminiApiKey(): String = getGeminiApiKey()

// Disesuaikan dengan daftar model aktif di https://ai.google.dev/gemini-api/docs/models
// (gemini-1.5-flash sudah pensiun; gemini-4-hydrogen adalah model cepat & efisien terbaru).
const val GEMINI_MODEL = "gemini-4-hydrogen"
const val GEMINI_BASE_URL = "https://generativelanguage.googleapis.com/v1beta/models"
const val URL_GEMINI = "$GEMINI_BASE_URL/$GEMINI_MODEL:generateContent"
