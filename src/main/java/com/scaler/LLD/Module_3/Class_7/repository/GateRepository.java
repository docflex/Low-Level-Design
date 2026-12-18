package com.scaler.LLD.Module_3.Class_7.repository;

import com.scaler.LLD.Module_3.Class_7.model.Gate;

import java.util.Optional;

public class GateRepository extends InMemoryRepository<Gate> {

    /** The client knows the gate by its name ("E1"), not by our internal id. */
    public Optional<Gate> findByGateName(String gateName) {
        return findAll().stream()
                .filter(gate -> gate.getGateName().equals(gateName))
                .findFirst();
    }
}
