package com.sfexpress.domain.transport;

import java.util.Optional;

public interface TransportTaskRepository {
    void save(TransportTask task);
    Optional<TransportTask> findById(TransportTaskId id);
}
