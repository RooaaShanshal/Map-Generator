# Mesh Generator (Assignment #2 Walkthrough)

  - Authors: Graziela Cardoso Braga, Ghena Hatoum, Rooaa Shanshal

## How to install?

```
mvn install
```

It creates three jars:

  1. `generator/generator.jar` to generate meshes
  2. `island/island.jar` to generate island meshes
  3. `visualizer/visualizer.jar` to visualize such meshes as SVG files

## Examples of execution

### Generating a mesh, grid or irregular

```
java -jar generator/generator.jar -k grid -h 1080 -w 1920 -p 1000 -s 20 -o img/grid.mesh
java -jar generator/generator.jar -k irregular -h 1080 -w 1920 -p 1000 -s 20 -o img/irregular.mesh
```

One can run the generator with `-help` as option to see the different command line arguments that are available

### Generating an island mesh

```
java -jar island/island.jar -s circle -a volcano -l 15 -r 10 -aq 20 -h wet -b tropical -seed 35 -i img/irregular.mesh -o img/island.mesh
```

#### Shapes:

```
-s, --shape: circle, plus, rectangle, triangle
```

#### Elevation:

```
-a, --altitude: arctic, volcano
```

#### Soil:

```
-h, --soil: dry, mild, wet
```

#### Biomes:

```
-b,  --biomes: polar, tropical, temperate
```
![img.png](img.png)
![img_2.png](img_2.png)
![img_1.png](img_1.png)

### Visualizing a mesh, (regular or debug mode)

```
java -jar visualizer/visualizer.jar -i img/grid.mesh -o img/grid.svg          
java -jar visualizer/visualizer.jar -i img/grid.mesh -o img/grid_debug.svg -x
java -jar visualizer/visualizer.jar -i img/irregular.mesh -o img/irregular.svg   
java -jar visualizer/visualizer.jar -i img/irregular.mesh -o img/irregular_debug.svg -x
```

### Visualizing a mesh, (of an island regular or debug mode)

```
java -jar visualizer/visualizer.jar -i img/island.mesh -o img/island.svg          
java -jar visualizer/visualizer.jar -i img/island.mesh -o img/island_debug.svg -x
```

Note: PDF versions of the SVG files were created with `rsvg-convert`.

## Backlog

### Definition of Done
The output is correct based on provided requirements as well as the implemented code. The code respects SOLID principles.

### Product Backlog

| Id | Feature title | Who? | Start | End | Status |
|:--:|---------------|------|-------|-----|--------|
|  F01  |       Allow user to input oval shape        |   Grazi   |    30/01/2023   |  15/02/2023   |   D     |
|  F02  |       Create an oval island       |   Grazi   |    30/01/2023   |   15/02/2023  |    D    |
|  F03  |       Allow user to input a square shape       |   Grazi   |   30/01/2023    |   15/02/2023  |    D    |
|  F04  |       Create square island        |   Ghena & Rooaa   |    20/02/2023   |  20/02/2023   |    D    |
|  F05  |       Provide an island with elevation       |   Ghena   |   20/02/2023    |  21/02/2023   |   D     |
|  F06  |       Allow user to choose canyon elevation        |   Ghena   |   21/02/2023    |   21/02/2023  |    D    |
|  F07  |       create an island with a canyon        |   Ghena   |   22/02/2023    |  22/02/2023   |    D    |
|  F08  |       Minimal: No duplicated segments       |   Ghena   |   22/02/2023    |  22/02/2023   |   D     |
|  F09  |       Minimal: No duplicated polygons        |   Ghena   |   22/02/2023    |  22/02/2023   |    D    |
|  F10  |       GridMesh: square is polygon        |   Grazi, Ghena, & Rooaa   |   17/02/2023   |  21/02/2023   |     D   |
|  F11  |       GridMesh: polygon references neighbors        |   Rooaa   |   22/02/2023    |  22/02/2023   |   D     |
|  F12  |       GridMesh: polygon references centroid       |   Grazi & Ghena   |   22/02/2023     |  22/02/2023    |    D    |
|  F13  |       GridMesh: vertices have colours RGB       |   GitHub Classroom   |    30/02/2023   |  30/02/2023   |   D     |
|  F14  |       GridMesh: segments have colours RGB        |   Ghena   |   15/02/2023    |  15/02/2023   |   D     |
|  F15  |       GridMesh: polygons have colours RGB        |   Ghena   |   22/02/2023    |   22/02/2023  |    D    |
|  F16  |       GridMesh: introduce transparency (alpha) to all components  RGBA      |   Grazi   |   22/02/2023    |  22/02/2023   |    D    |
|  F17  |       GridMesh: thickness information of vertices        |  Grazi    |   20/02/2023    |  22/02/2023   |    D    |
|  F18  |       GridMesh: thickness information of segments       |   Grazi   |   20/02/2023    |  22/02/2023   |    D    |
|  F19  |       GridMesh: thickness information of polygons        |    Grazi  |   20/02/2023    |  22/02/2023   |  D      |
|  F20  |       GridMesh: Debug Mode (-X)       |   Grazi   |   22/02/2023    |  22/02/2023   |     D   |
|  F21  |       Irregular: Generate random points       |   Rooaa   |   22/02/2023    |  23/02/2023   |    D    |
|  F22  |       Irregular: a polygon is a Voronoi tile       |   Ghena & Rooaa   |    22/02/2023   |  23/02/2023   |   D     |
|  F23  |       Irregular: one Lloyd relaxation       |   Ghena & Rooaa   |   23/02/2023    |  24/02/2023   |    D    |
|  F24  |       Irregular: SVG canvas is 500 by 500       |   Rooaa   |   23/02/2023    |   23/02/2023  |    D    |
|  F25  |       Irregular: a neighbor is a polygon connected with Delaunay's triangulation       |   Ghena & Rooaa   |   23/02/2023    |  24/02/2023   |   D     |
|  F26  |       Irregular: Segments ordered by Convex Hull       |      |       |     |    D    |  --> Feature implemented with other feature
|  F27  |       User: selects type of mesh (grid or irregular)      |   Grazi   |    22/02/2023   |  23/02/2023   |    D    |
|  F28  |       User: selects number of polygons      |   Grazi   |    22/02/2023   |  23/02/2023   |   D     |
|  F29  |       User: selects relaxation level (i.e. x Lloyd relaxations)      |   Grazi   |   22/02/2023    |  23/02/2023   |    D    |
|  F30  |       User: selects help      |   Grazi   |   22/02/2023    |   23/02/2023  |    D    |
|  F31  |       User: if nothing is selected --> options (i.e. help)       |   Grazi   |   22/02/2023    |   23/02/2023  |   D     |
|  F32  |       User: Default number of polygons if no user input       |   Grazi   |   22/02/2023    |  23/02/2023   |    D    |
|  F33  |       User: Default number of relaxations if no user input       |   Grazi   |    22/02/2023   |  23/02/2023   |    D    |