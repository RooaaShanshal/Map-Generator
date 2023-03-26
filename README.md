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
