package com.hoaphat.pvt.repository.event;

import com.hoaphat.pvt.model.event.SercuritySchedule;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ISercurityScheduleRepository extends CrudRepository<SercuritySchedule,Integer> {
    List<SercuritySchedule> findAllByOrderByIdAsc();
}
