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


public interface StreamService {
    Stream create(Map<String, Object> fields);

    String save(Stream stream);

    Stream load(String id);

    void destroy(Stream stream);

    List<Stream> loadAll();

    public List<Stream> loadAllEnabled();

    /**
     * @return the total number of streams
     */
    long count();

    void pause(Stream stream);

    void resume(Stream stream);

    List<StreamRule> getStreamRules(Stream stream);

    List<Stream> loadAllWithConfiguredAlertConditions();

}