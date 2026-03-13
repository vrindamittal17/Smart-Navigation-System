import org.graphstream.graph.*;
import org.graphstream.algorithm.Dijkstra;

public class PathFinder {

    private Graph graph;

    public PathFinder(Graph graph) {
        this.graph = graph;
    }

    public void shortestPath(String start, String end) {

        // Reset previous colors
        for(Node n : graph){
            n.removeAttribute("ui.style");
        }

        for(Edge e : graph.getEachEdge()){
            e.removeAttribute("ui.style");
        }

        Dijkstra dijkstra = new Dijkstra(Dijkstra.Element.EDGE, null, "length");

        dijkstra.init(graph);
        dijkstra.setSource(graph.getNode(start));
        dijkstra.compute();

        Path path = dijkstra.getPath(graph.getNode(end));

        if(path == null){
            System.out.println("No path found.");
            return;
        }

        System.out.println("Shortest Path:");
        System.out.println(path);

        double distance = dijkstra.getPathLength(graph.getNode(end));
        System.out.println("Total Distance: " + distance);

        // Highlight nodes
        for(Node node : path.getNodePath()){
            node.setAttribute("ui.style", "fill-color: red;");
        }

        // Highlight edges
        for(Edge edge : path.getEdgePath()){
            edge.setAttribute("ui.style", "fill-color: red; size: 3px;");
        }
    }
}