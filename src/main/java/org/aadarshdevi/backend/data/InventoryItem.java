package org.aadarshdevi.backend.data;

import lombok.Getter;
import lombok.Setter;

import java.awt.*;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;

public class InventoryItem implements Serializable {

    private static final long serialVersionUID = 1L;
    @Getter
    int id;
    @Getter
    @Setter
    String name;
    @Setter
    HashMap<Color, Integer> colorGroups;
    @Setter
    ArrayList<String> tags;

    public InventoryItem(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public InventoryItem(int id, String name, ArrayList<String> tags) {
        super();
        this.tags = tags;
    }

    public InventoryItem(int id, String name, HashMap<Color, Integer> colorGroups) {
        super();
        this.colorGroups = colorGroups;
    }

    public InventoryItem(int id, String name, ArrayList<String> tags, HashMap<Color, Integer> colorGroups) {
        super();
        this.tags = tags;
        this.colorGroups = colorGroups;
    }

    public void addColorGroup(Color color, int count) {
        colorGroups.put(color, count);
    }

    public void removeColorGroup(Color color) throws EmptyHashMapException {
        if (colorGroups.isEmpty()) {
            throw new EmptyHashMapException();
        } else if (!colorGroups.containsKey(color)) {
            throw new KeyNotFoundException(color.toString());
        }
        colorGroups.remove(color);
    }

    public void addTag(String tag) {
        tags.add(tag);
    }

    public void removeTag(String tag) {
        if (tags.isEmpty()) {
            throw new ListEmptyException();
        } else if (!tags.contains(tag)) {
            throw new TagNotFoundException(tag);
        }
        tags.remove(tag);
    }
}
