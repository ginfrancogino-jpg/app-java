#!/bin/bash

# Lancia TINTME - l'app desktop JavaFX si aprirà automaticamente
cd /Users/gabriele/tintme-java

# Avvia in background redirigendo tutto l'output
nohup ./avvia-tintme.sh > /tmp/tintme.log 2>&1 &

# Attendi che l'app JavaFX si apra (è gestito da avvia-tintme.sh)
exit 0
