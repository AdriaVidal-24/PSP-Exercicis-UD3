# Exercicis UD3 - Programació de Serveis i Processos

Recull d'exercicis de la Unitat 3 (sockets TCP i UDP). DAM 2, curs 26/27.

| Exercici | Contingut | Port |
|---|---|---|
| ex1 | Eco en majúscules fins a ADEU (TCP) | 2222 |
| ex2 | Endevinar un nombre secret (TCP) | 2222 |
| ex3 | Enviar una adreça en JSON i guardar-la a `direcciones.txt` (TCP) | 2222 |
| ex4 | Calculadora amb el format `OPERACIO\|NUM1\|NUM2` (TCP) | 2000 |
| ex5 | Enviament d'un fitxer línia a línia (TCP) | 1500 |
| ex6 | Previsió meteorològica per ciutat (UDP) | 6000 |
| ex7 | Ex2 multifil amb `ExecutorService` i un nombre secret compartit (TCP) | 2222 |

## Execució

Cada client té la IP del servidor a la constant `HOST` (`192.168.56.1`). Si el servidor i el client s'executen al mateix ordinador, s'ha de canviar per `localhost`.

Des de la carpeta de cada exercici:

```
javac -d bin src\*.java
java -cp bin Servidor
java -cp bin Client
```

Primer s'arrenca el servidor i després el client en una altra terminal. A l'ex7 es poden obrir diversos clients alhora.
