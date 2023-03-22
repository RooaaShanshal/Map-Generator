package ca.mcmaster.cas.se2aa4.a2.island.river;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.map.*;

import java.util.List;

import static ca.mcmaster.cas.se2aa4.a2.island.map.Type.*;

public class River {

    Tile spring;
    Structs.Mesh aMesh;

    Structs.Polygon springPoly;

    int SpringVertexIndex;
    int Flow;

    Boolean river;

    List<Structs.Polygon> polygons = aMesh.getPolygonsList();

    public River(int SpringVertexIndex, int thickness){
        this.SpringVertexIndex = SpringVertexIndex;
        this.Flow = thickness;
    }

    public int getSpringVertex(){return SpringVertexIndex;}
    public void setSpringVertexIndex(int SVI){this.SpringVertexIndex = SVI;}



    public int getRandomNumber(int min, int max) {
        return (int) ((Math.random() * (max - min)) + min);
    }

    public List<Structs.Vertex> returnVertices(Structs.Polygon poly){
        List<Integer> polySegsIdx = poly.getSegmentIdxsList();
        List<Structs.Vertex> polyVertices = null;
        for(int i = polySegsIdx.get(0); i<polySegsIdx.size(); i++){
            polyVertices.add(aMesh.getVertices(i));
        }

        return polyVertices;

    }

    public Structs.Polygon getRandomPoly(){
        int i = getRandomNumber(0, aMesh.getPolygonsCount());
        return aMesh.getPolygons(i);
    }

    public void riverSpring(){
        List<Structs.Vertex> polyVert = returnVertices(getRandomPoly());
        int i = getRandomNumber(0, polyVert.size()-1);
        setSpringVertexIndex(i);
    }

    public void setSpringPoly(){
        int spring = getSpringVertex();

        for(Structs.Polygon p: polygons){
            List<Structs.Vertex> polyVert = returnVertices(p);
            if(polyVert.contains(spring)){
                this.springPoly = p;
                break;
            }
        }

    }

    public void getOriginTile(Structs.Polygon p){
        spring = new Tile(aMesh, springPoly);
    }

    public Tile checkNeighbours(Tile t){
        List<Tile> neighbours = t.getNeighbors();
        for(Tile tile : neighbours){
            if(tile.getElevation()<= spring.getElevation()){
                return tile;
            }
        }
        return null;  // i.e. no tile is lower than origin tile
    }

    public int checkType(Tile t){
        List<Tile> neighbours = t.getNeighbors();
        for(Tile tile : neighbours){
            if(tile.getType() == LAKE ||tile.getType() == OCEAN){
                return 1;
            }
        }
        return 0;
    }

    public void riverPath(){
        setSpringPoly(); //finds a random polygon with the vertex for spring
        getOriginTile(springPoly); //turns polygon to tile
        Tile next = checkNeighbours(spring); //chooses next tile (less elevation)
        while(next != null && checkType(next) != 1){ //check type makes sure its not ocean/lake
            next = checkNeighbours(next);
        }

    }







}
