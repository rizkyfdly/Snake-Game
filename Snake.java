import java.util.LinkedList;

public class Snake {
    private LinkedList<int[]> body;
    private String direction;

    public Snake() {
        body = new LinkedList<>();
        body.add(new int[]{5, 5}); // posisi awal
        direction = "RIGHT";
    }

    public LinkedList<int[]> getBody() {
        return body;
    }

    public String getDirection() {
        return direction;
    }

    public void setDirection(String dir) {
        direction = dir;
    }

    public void move() {
        int[] head = body.getFirst();
        int x = head[0];
        int y = head[1];

        switch (direction) {
            case "UP": y--; break;
            case "DOWN": y++; break;
            case "LEFT": x--; break;
            case "RIGHT": x++; break;
        }

        body.addFirst(new int[]{x, y});
        body.removeLast();
    }
}