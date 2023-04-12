# Mesh Generator (Assignment #2 Walkthrough)

  - Authors: Ghena Hatoum

## How to install?

```
mvn install
```

It creates three jars:

  1. `generator/generator.jar` to generate meshes
  2. `island/island.jar` to generate island meshes
  3. `pathfinder/pathfinder.jar` to get the shortest path
  4. `visualizer/visualizer.jar` to visualize such meshes as SVG files

## Examples of execution

### Generating a mesh, grid or irregular

```
java -jar generator/generator.jar -k grid -h 1080 -w 1920 -p 1000 -s 20 -o img/grid.mesh
java -jar generator/generator.jar -k irregular -h 1080 -w 1920 -p 1000 -s 20 -o img/irregular.mesh
```

One can run the generator with `-help` as option to see the different command line arguments that are available

### Generating an island mesh

```
java -jar island/island.jar -c 12 -s circle -a volcano -l 15 -r 10 -aq 20 -h wet -b tropical -seed 35 -i img/irregular.mesh -o img/island.mesh
```

#### City:

```
-c, --city: number of cities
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

### Pathfinder
Pathfinder is a function that has two responsibilities:
  - Building a graph
  - Finding the shortest path
  The program uses Dijkstra algorithm to find the shortest path.
Dijkstra's algorithm is used to find the shortest path between two nodes in a graph. It works by calculating the distance from the starting node to all other nodes and selecting the node with the smallest distance in each iteration. The algorithm continues until the destination node is reached or all nodes have been visited. However, it only works for graphs with non-negative edge weights.
  We add it into it's own category since it is a common problem so it can be implemented using different classes.

## Backlog

### Definition of Done
The output is correct based on provided requirements as well as the implemented code. The code respects 
SOLID principles and utilizes GRASP and GoF patterns.

### Product Backlog

| Id | Feature title | Status |
|:--:|---------------|--------|
|  F01  |       Allow user to input oval shape        |   X     |
|  F02  |       Create an oval island       |    X   |
|  F03  |       Allow user to input a square shape       |    D    |
|  F04  |       Create square island        |    D    |
|  F05  |       Provide an island with elevation       |   D     |
|  F06  |       Allow user to choose canyon elevation        |    X    |
|  F07  |       create an island with a canyon        |    X   |
|  F08  |       Allow user to choose volcano elevation      |   D     |
|  F09  |       Create an island with a volcano      |    D    |
|  F10  |       Allow user to choose an arctic elevation       |     D   |
|  F11  |       Create an arctic island        |   D     |
|  F12  |       create an island with one lake       |    D    |
|  F13  |       allow user to choose number of lakes       |   D     |
|  F14  |       create a river (blue segment)       |   D     |
|  F15  |       create a river that springs from land      |    D    |
|  F16  |       create a river that stops at a body of water      |    D    |
|  F17  |       create a river that flows to ocean (h->l)       |    D    |
|  F18  |       create a river that flows to lake  (h->l)     |    D    |
|  F19  |       Allow user to choose number of rivers        |  D      |
|  F20  |       Give rivers volume property       |     D   |
|  F21  |       Provide accurate river merges       |    D    |
|  F22  |       Create one aquifer object       |   D     |
|  F23  |       Allow user to choose number of aquifers       |    D    |
|  F24  |       Assign aquifers a volume      |    D    |
|  F25  |       Provide users with humidity data       |   D     |
|  F26  |       Create an island with wet soil       |    D    |
|  F27  |       Create an island with dry soil     |    D    |
|  F28  |       Create an island with mild soil    |   D     |
|  F29  |       Give user ability to choose soil type      |    D    |
|  F30  |       Allow user to choose polar zone      |    D    |
|  F31  |       Polar zone assigns biomes to tiles       |   D     |
|  F32  |       Allow user to choose temperate zone      |    D    |
|  F33  |       Temperate zone assigns biomes to tiles      |    D    |
|  F34  |       Allow user to choose tropical zone          |    D    |
|  F35  |       Tropical zone assigns biomes to tiles       |    D    |
|  F36  |       User is able to assign a seed to a generated island     |     D    |
|  F37  |       Choosing seed allows user to recall previous islands        |     D      |
|  F38  |       Allowing user to input the number of cities        |     D      |
|  F39  |       Having nodes in a graph        |     D      |
|  F40  |       Having edges in a graph        |     D      |
|  F41  |       Having weights for each edge based on distance        |     D      |
|  F42  |       Having weights for each edge based on elevation and distance        |     D      |
|  F43  |       Having weights for each edge based on distance        |     D      |
|  F44  |       Get the shortest path given a starting node        |     D      |
|  F45  |       Having a name for each city        |     D      |
|  F46  |       Having a node for each city        |     D      |
|  F47  |       Having a size for each city        |     D      |
|  F48  |       Allowing user to get the shortest path to connect all the nodes        |     D      |
|  F49  |       Showing the cities using red dots        |     D      |
|  F50  |       Showing the size of the cities using red dots        |     D      |
|  F51  |       Printing the names of the cities        |     X      |
|  F52  |       Printing the shortest path        |      D     |
