package com.sfexpress.domain.waybill;

import java.util.Optional;

public interface WaybillRepository {
    void save(Waybill waybill);
    Optional<Waybill> findById(WaybillId id);
}
