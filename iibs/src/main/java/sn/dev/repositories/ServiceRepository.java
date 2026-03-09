package sn.dev.repositories;

import sn.dev.entities.Service;

public class ServiceRepository extends GenericRepository<Service, Long> {
    public ServiceRepository() {
        super(Service.class);
    }
}