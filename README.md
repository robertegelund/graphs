# Grafer og grafalgoritmer

Egne implementasjoner av grafer og klassiske grafalgoritmer, både i Java og i en Jupyter-notebook i Python. Laget for å øve på algoritmer og datastrukturer.

## Java (`java/`)

| Klasse | Innhold |
|---|---|
| `UndirectedUnweighted` | Urettet, uvektet graf med dybde-først (DFS) og bredde-først (BFS) |
| `UndirectedWeightedGraph` | Urettet, vektet graf med Dijkstra, Bellman-Ford og Prim (minimalt spenntre) |
| `DirectedWeightedGraph` | Rettet, vektet graf (arver fra `UndirectedWeightedGraph`) |
| `DirectedAcyclicGraph` | Rettet asyklisk graf (DAG) med topologisk sortering og korteste vei |
| `BinaryHeap` | Binær heap som brukes som prioritetskø i Dijkstra |
| `Relation` | En kant med vekt, sammenlignbar på vekt |

Tre av klassene har en `main`-metode som bygger en liten eksempelgraf og skriver ut resultatet. Det trengs bare en JDK, ingen avhengigheter.

```bash
cd java
javac -d out *.java
java -cp out UndirectedUnweighted
java -cp out UndirectedWeightedGraph    # skriver bl.a. minimalt spenntre og Dijkstra
java -cp out DirectedAcyclicGraph
```

## Python (`python/Graphs.ipynb`)

Notebooken bygger grafer fra tekst på formen `"A,B,2 \n B,C,3"` (fra, til og eventuelt vekt) og har funksjoner for:

- urettet og rettet graf, med og uten vekter, og tegning av dem med graphviz
- DFS, BFS og topologisk sortering
- Dijkstra og Bellman-Ford (korteste vei)
- Prim (minimalt spenntre)
- sterkt sammenhengende komponenter

Siste celle er et testprogram. Bytt ut `lines` og kommenter inn de algoritmene du vil prøve.

Notebooken trenger Jupyter og Python-pakken `graphviz`. For at tegningene skal vises må også selve Graphviz-programmet være installert (for eksempel `brew install graphviz` eller `apt install graphviz`).

```bash
pip install notebook graphviz
jupyter notebook python/Graphs.ipynb
```

## Kjente begrensninger

- `UndirectedWeightedGraph` har sitt eget `graph`-felt som skjuler feltet i superklassen. Det virker, men gjør arvehierarkiet vanskelig å følge.
- `dijkstra` og `bellmanFord` gir `NullPointerException` hvis startnoden ikke finnes i grafen.
