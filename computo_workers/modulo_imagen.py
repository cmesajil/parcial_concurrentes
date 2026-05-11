# ===============================
# modulo_imagen.py
# ===============================

from chunks.convolution import convolution
from chunks.feedforward import feedforward


def procesar_imagen(imagen):

    print("\n[MODULO IMAGEN]")

    # ===============================
    # PIPELINE
    # ===============================

    features = convolution(imagen)

    resultado = feedforward(features)

    return resultado
