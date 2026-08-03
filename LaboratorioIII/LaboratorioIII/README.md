# Laboratorio III - Java (Excepciones + POO)

Repo del laboratorio de Java. Practico fundamentos del lenguaje, manejo de
excepciones y Programación Orientada a Objetos (clases, herencia, polimorfismo,
abstracción, interfaces), y de paso uso Git/GitHub como corresponde.

## Cómo está organizado

```
LaboratorioIII/
├── Nivel1_Fundamentos_Excepciones/   -> 25 ejercicios de try-catch, throw, excepciones propias
├── Nivel2_POO_Basica/                -> 25 ejercicios de clases, encapsulamiento, getters/setters
├── Nivel3_POO_Avanzada/
│   ├── Herencia/         -> 5 ejercicios
│   ├── Polimorfismo/     -> 5 ejercicios
│   ├── Abstraccion/      -> 5 ejercicios
│   └── Integracion/      -> 5 ejercicios (interfaces, listas polimórficas)
└── README.md
```

Cada ejercicio tiene su propia carpeta con un solo `.java` adentro, para que quede
ordenado y se pueda revisar uno por uno.

## Compilar y correr un ejercicio

Parado en la carpeta del ejercicio:

```bash
javac NombreArchivo.java
java NombreArchivo
```

Por ejemplo:

```bash
cd Nivel1_Fundamentos_Excepciones/01_DivisionEntreCero
javac DivisionEntreCero.java
java DivisionEntreCero
```

## Subida a GitHub (con Git Bash)

```bash
git init
git add .
git commit -m "Inicio del laboratorio: estructura por ejercicio"
git branch -M main
git remote add origin https://github.com/andrelemus14-spec/Laboratorio3AndreLemus.git
git push -u origin main
```

Después, cada vez que avanzo agrego cambios y subo con un commit que diga qué hice, por ejemplo:

```bash
git add .
git commit -m "Termino ejercicios 01-05 de Nivel 1"
git push
```

## Notas

- Todo el código ya lo compilé y probé, corre sin errores.
- Faltan las capturas de pantalla (ejecución de cada ejercicio + uso de Git Bash) para el PDF de evidencias que pide el lab.
