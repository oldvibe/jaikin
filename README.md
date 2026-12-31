# Jaikin | Chaikin Curve Visualizer in Java

An interactive Java Swing implementation of Chaikin's corner-cutting algorithm. It demonstrates how a sequence of straight segments can be refined into a smoother open curve.

## Quick start

Requires a JDK and a graphical desktop. No external libraries are required.

```bash
git clone https://github.com/oldvibe/jaikin.git
cd jaikin
mkdir -p build
javac -d build *.java
java -cp build Main
```

| Input | Action |
| --- | --- |
| Left-click | Add a distinct control point |
| Enter | Draw a two-point line or animate subdivision with three or more points |
| Space | Clear the canvas (the current on-screen prompt incorrectly says Delete) |
| Escape | Exit |

The panel cycles through seven stored states at approximately 500 ms intervals.

## Design

```mermaid
flowchart LR
    A[Mouse input] --> B[Control points]
    B --> C[Chaikin subdivision]
    C --> D[Stored animation states]
    D --> E[Swing timer and rendering]
```

For each neighboring pair of points, the algorithm produces points at one-quarter and three-quarters of the segment, rounding each coordinate to an integer. Endpoint preservation and repeated application yield smoother shapes.

| File | Responsibility |
| --- | --- |
| [Main.java](Main.java) | Window initialization |
| [Chaikin.java](Chaikin.java) | Subdivision and defensive point copying |
| [ChaikinPanel.java](ChaikinPanel.java) | Canvas, event handling and animation |
| [runner.sh](runner.sh) | Existing build and launch helper |

## Verification

No automated tests are committed. Compile from source and manually verify point placement, repeated animation, clearing and exit. Integer coordinate rounding is a limitation for fine-grained subdivision.

Educational team project. Contributor history remains available through Git.
