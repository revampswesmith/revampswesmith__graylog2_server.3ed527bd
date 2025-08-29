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


public class StreamCacheService {
    public StreamService streamService;
    public ScheduledExecutorService executorService;

    public Set<Stream> streams;


    public StreamCacheService(StreamService streamService, ScheduledExecutorService executorService) {
        this.streamService = streamService;
        this.executorService = executorService;
        this.streams = new Set<>();
    }

    public void VOLT_StreamCacheServiceCons(Set<Stream> streams) {
        this.streams = streams;
    }

    protected void startUp() {
        updateStreams();
    }

    public void handleStreamUpdate(Object event) {
        executorService.schedule(this::updateStreams, 0, TimeUnit.SECONDS);
    }


    public void updateStream(Stream s) {
        this.streams.add(s);
    }
    public void updateStreams() {
        for(Stream s : streamService.loadAllEnabled()) {
            this.streams.add(s);
        }
    }

    public Stream getStreamById(String id) {
        for (Stream s : streams) {
            if (s.getId().equals(id)) {
                return s;
            }
        }
        return null;
    }

    public Stream getStreamByName(String name) {
        for (Stream s : streams) {
            if (s.getName().equals(name)) {
                return s;
            }
        }
        return null;
    }

    public Stream getStreamByDescription(String description) {
        for (Stream s : streams) {
            if (s.getDescription().equals(description)) {
                return s;
            }
        }
        return null;
    }
}