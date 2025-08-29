/*
 * Copyright (C) 2020 Graylog, Inc.
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the Server Side Public License, version 1,
 * as published by MongoDB, Inc.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * Server Side Public License for more details.
 *
 * You should have received a copy of the Server Side Public License
 * along with this program. If not, see
 * <http://www.mongodb.com/licensing/server-side-public-license>.
 */
public class DefaultStream implements Stream {
    private boolean defaultStream;
    private String description;
    private String title;
    private String tile;
    private boolean disabled;
    private String contentPack;
    private String id;

    private String name;

    public DefaultStream(boolean defaultStream,
                         String description,
                         String title,
                         String tile,
                         boolean disabled,
                         String contentPack,
                         String id,
                         String name) {
        this.defaultStream = defaultStream;
        this.description = description;
        this.title = title;
        this.tile = tile;
        this.disabled = disabled;
        this.contentPack = contentPack;
        this.id = id;
        this.name = name;
    }

    public String getName() {return this.name;}

    public String getTitle() {
        return this.title;
    }

    @Override
    public String getTile() {
        return this.tile;
    }

    public String getDescription() {
        return description;
    }

    public Boolean getDisabled() {
        return true;
    }

    public String getContentPack() {
        return null;
    }

    public String getId() {
        return this.id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setTile(String tile) {
        this.tile = title;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDisabled(Boolean disabled) {
        this.disabled = disabled;
    }

    public void setContentPack(String contentPack) {
        this.contentPack = contentPack;
    }

    public Boolean isPaused() {
        return true;
    }

    public Map<String, List<String>> getAlertReceivers() {
        return null;
    }

    public Map<String, Object> asMap(List<StreamRule> streamRules) {
        return null;
    }

    public List<StreamRule> getStreamRules() {
        return null;
    }

    public boolean isDefaultStream() {
        return true;
    }

    public void setDefaultStream(boolean defaultStream) {
        this.defaultStream = defaultStream;
    }

    public boolean getRemoveMatchesFromDefaultStream() {
        return true;
    }

    public void setRemoveMatchesFromDefaultStream(boolean removeMatchesFromDefaultStream) {
    }

    public void setIndexSetId(String indexSetId) {}

    public static boolean obj_equals(Object o1, Object o2) {
        if (o1 == null) return o2 == null;
        if (o2 == null) return o1 == null;
        return o1.equals(o2);
    }
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof DefaultStream)) return false;
        DefaultStream os = (DefaultStream) o;
        return defaultStream == os.defaultStream &&
                obj_equals(description, os.description) &&
                obj_equals(title, os.title) &&
                obj_equals(tile, os.tile) &&
                disabled == os.disabled &&
                obj_equals(contentPack, os.contentPack) &&
                obj_equals(id, os.id) &&
                obj_equals(name, os.name);
    }
}