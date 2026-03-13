import org.graphstream.graph.*;
import org.graphstream.graph.implementations.*;

public class GraphManager {

    private Graph graph;

    public GraphManager() {

        graph = new SingleGraph("Campus");

        graph.setAttribute("ui.stylesheet",
                "node { fill-color: blue; size: 15px; text-size: 14; text-alignment: above; }" +
                "edge { fill-color: gray; text-size: 12; }");
    }

    public void addBuilding(Building b) {

        if(graph.getNode(b.getName()) == null){

            Node node = graph.addNode(b.getName());

            node.setAttribute("xyz", b.getX(), b.getY(), 0);
            node.setAttribute("ui.label", b.getName());
        }
    }

    public void connectBuildings(String b1, String b2, double distance) {

        String edgeId = b1 + "-" + b2;

        if(graph.getEdge(edgeId) == null){

            Edge edge = graph.addEdge(edgeId, b1, b2);
            edge.setAttribute("length", distance);
            edge.setAttribute("ui.label", distance);
        }
    }

    public Graph getGraph(){
        return graph;
    }
}