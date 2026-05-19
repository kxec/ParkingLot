package Repositories;

import Models.Gate;

import java.util.HashMap;
import java.util.Optional;

public class GateRepository {

    private HashMap<Long,Gate> gateDB;

    public GateRepository()
    {
        gateDB = new HashMap<>();
    }

    public Optional<Gate> fetchGateById(Long gateId)
    {
        if(gateDB.containsKey(gateId)) return Optional.of(gateDB.get(gateId));
        return Optional.empty();
    }

}
