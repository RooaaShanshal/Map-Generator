package ca.mcmaster.cas.se2aa4.a2.island.Water;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.map.*;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static ca.mcmaster.cas.se2aa4.a2.island.map.Type.*;

public class River{

    Tile spring;
    Structs.Mesh aMesh;

    Structs.Polygon springPoly;

    Structs.Vertex SpringVertex;
    int Flow;

    Boolean river;
    Tile tile;

    List<Structs.Polygon> polygons;
    Map map;

    public River(Map m){
        map = m;
        aMesh = map.getM();
        polygons = aMesh.getPolygonsList();
        int i = getRandomNumber(0, map.getLands().size()-1);
        tile = map.getLands().get(i);
        Structs.Vertex v = aMesh.getVertices(aMesh.getSegments(tile.getPolygon().getSegmentIdxs(0)).getV1Idx());
        SpringVertex = v;
        map.addToRivers(SpringVertex);
        System.out.println(map.getRivers().get(0));
    }

    public Boolean getNextTile(){
        double min = tile.getElevation();
        Tile minT = tile;
        Boolean b = false;
        for(int i = 0; i < tile.getNeighbors().size(); i++){
            Tile t = tile.getNeighbors().get(i);
            double e = t.getElevation();
            if(min >= e){
                System.out.println("found an elevation less then");
                System.out.println(t.getElevation() + " " + tile.getElevation());
                if(isNeighbor(t.getPolygon())) {
                    b = true;
                    System.out.println("they are neighbors");
                    min = e;
                    minT = t;
                }
            }
        }
        if(b){
            System.out.println("Goes here");
            tile = minT;
            SpringVertex = shareV(minT);
            map.addToRivers(SpringVertex);
            System.out.println();
            return true;
        }
        return false;
    }

    public Map notFinished(){
        boolean b;
        do{
            b = getNextTile();
        }while(b);
        for(Structs.Vertex v : map.getRivers()){
            System.out.println(v);
        }
        return map;
    }

    public Structs.Vertex getV(Structs.Polygon p){
        for(int i = 0; i<p.getSegmentIdxsCount(); i++){
            Structs.Segment segment = aMesh.getSegments(p.getSegmentIdxs(i));
            Structs.Vertex vertex1 = aMesh.getVertices(segment.getV1Idx());
            Structs.Vertex vertex2 = aMesh.getVertices(segment.getV2Idx());
            if(vertex1.equals(SpringVertex)){
                return vertex2;
            }
            else if(vertex2.equals(SpringVertex)){
                return vertex1;
            }
        }
        return null;
    }

    public Boolean isNeighbor(Structs.Polygon p){
        for(Structs.Vertex vertex : returnVertices(p)){
            if(vertex.equals(SpringVertex)){
                return true;
            }
        }
        return false;
    }

    public Structs.Vertex shareV(Tile t){
        Structs.Polygon p1 = tile.getPolygon();
        Structs.Polygon p2 = t.getPolygon();
        for(Structs.Vertex v1 : returnVertices(p1)){
            for(Structs.Vertex v2 : returnVertices(p2)){
                if(v1.equals(v2)){
                    return v1;
                }
            }
        }
        return null;
    }

//    public
//
//    public int getSpringVertex(){return SpringVertexIndex;}
//    public void setSpringVertexIndex(int SVI){this.SpringVertexIndex = SVI;}



    public int getRandomNumber(int min, int max) {
        return (int) ((Math.random() * (max - min)) + min);
    }
    public Structs.Polygon getRandomPoly(){
        int i = getRandomNumber(0, aMesh.getPolygonsCount());
        return aMesh.getPolygons(i);
    }
    public ArrayList<Structs.Vertex> returnVertices(Structs.Polygon poly){
        List<Integer> polySegsIdx = poly.getSegmentIdxsList();
        ArrayList<Structs.Vertex> polyVertices = new ArrayList<>();
        for(int i = polySegsIdx.get(0); i<polySegsIdx.size(); i++){
            polyVertices.add(aMesh.getVertices(i));
        }
        return polyVertices;
    }

//    public void riverSpring(){
//        List<Structs.Vertex> polyVert = returnVertices(getRandomPoly());
//        int i = getRandomNumber(0, polyVert.size()-1);
//        setSpringVertexIndex(i);
//    }
//
//    public void setSpringPoly(){
//        int spring = getSpringVertex();
//
//        for(Structs.Polygon p: polygons){
//            List<Structs.Vertex> polyVert = returnVertices(p);
//            if(polyVert.contains(spring)){
//                this.springPoly = p;
//                break;
//            }
//        }
//
//    }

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

//    public void riverPath(){
//        setSpringPoly(); //finds a random polygon with the vertex for spring
//        getOriginTile(springPoly); //turns polygon to tile
//        Tile next = checkNeighbours(spring); //chooses next tile (less elevation)
//        while(next != null && checkType(next) != 1){ //check type makes sure its not ocean/lake
//            List<Structs.Vertex> neighbourVert = returnVertices(next.getPolygon());
//            next = checkNeighbours(next);
//            Segment seg = new Segment(river);
//        }
//    }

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
