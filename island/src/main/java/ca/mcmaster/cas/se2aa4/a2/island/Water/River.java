package ca.mcmaster.cas.se2aa4.a2.island.Water;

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
            List<Structs.Vertex> neighbourVert = returnVertices(next.getPolygon());
            next = checkNeighbours(next);
            Segment seg = new Segment(river);
        }
    }

    public Structs.Vertex checkNeighbourVertices(Tile springTile, Tile t2){
        Structs.Polygon springPolygon = springTile.getPolygon();
        Structs.Polygon p2 = t2.getPolygon();

        List<Structs.Vertex> springVertList = returnVertices(springPolygon);
        List<Structs.Vertex> p2VertList = returnVertices(p2);

        for(Structs.Vertex springVert : springVertList){
            for(int i = 0; i<p2VertList.size(); i++){
                Structs.Vertex p2Vert = p2VertList.get(i);
                if(springVert == p2Vert){
                    if(i == 0){
                        return p2VertList.get(1);
                    }else if (i == 1){
                        return p2VertList.get(0);
                    }
                }
            }
        }

        return null;
    }



}
