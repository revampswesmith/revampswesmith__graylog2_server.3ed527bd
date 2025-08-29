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

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;


public class StreamCacheServiceNew {
    public StreamService streamService;
    public  ScheduledExecutorService executorService;
    public Map<String, Stream> nameToStream;
    public Map<String, Stream> idToStream;
    public Map<String, Stream> descriptionToStream;


    public StreamCacheServiceNew(StreamService streamService, ScheduledExecutorService executorService) {
        this.streamService = streamService;
        this.executorService = executorService;
        this.nameToStream = new Map<>();
        this.descriptionToStream = new Map<>();
        this.idToStream = new Map<>();
        this.descriptionToStream = new Map<>();
    }

    public void VOLT_StreamCacheServiceNewCons(Map<String, Stream> nameToStream,
                                               Map<String, Stream> idToStream,
                                               Map<String, Stream> descriptionToStream) {
        this.nameToStream = nameToStream;
        this.idToStream = idToStream;
        this.descriptionToStream = descriptionToStream;
    }

    public StreamCacheServiceNew(StreamService v0, ScheduledExecutorService v1, Map<String, Stream> v2,
                                 Map<String, Stream> v3, Map<String, Stream> v4) {
        streamService = v0;
        executorService = v1;
        nameToStream = v2;
        idToStream = v3;
        descriptionToStream = v4;
    }

    protected void startUp() {
        updateStreams();
    }

    public void handleStreamUpdate(Object event) {
        executorService.schedule(this::updateStreams, 0, TimeUnit.SECONDS);
    }


    public void updateStream(Stream s) {
        this.nameToStream.put(s.getName(), s);
        this.idToStream.put(s.getId(), s);
        this.descriptionToStream.put(s.getDescription(), s);
    }

    public void updateStreams() {
        for(Stream s : streamService.loadAllEnabled()) {
            updateStream(s);
        }
    }

    public Stream getStreamById(String id) {
        return idToStream.get(id);
    }

    public Stream getStreamByName(String name) {
        return nameToStream.get(name);
    }

    public Stream getStreamByDescription(String description) {
        return descriptionToStream.get(description);
    }
}