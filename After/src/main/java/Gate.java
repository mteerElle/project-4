import processing.core.PImage;

import java.util.List;

public class Gate extends Entity{
    public static final String GATE_KEY = "gate";
    public static final int GATE_NUM_PROPERTIES = 0;

    public Gate(String id, Point position, List<PImage> images) {
            super(id, position, images);
        }
}
