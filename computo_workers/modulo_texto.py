# ===============================
# modulo_texto.py
# ===============================

from chunks.embedding import embedding
from chunks.feedforward import feedforward


def procesar_texto(texto):

    print("\n[MODULO TEXTO]")

    # ===============================
    # PIPELINE
    # ===============================

    vector = embedding(texto)

    resultado = feedforward(vector)

    return resultado
