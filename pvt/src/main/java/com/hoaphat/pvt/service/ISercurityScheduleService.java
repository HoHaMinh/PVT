package com.hoaphat.pvt.service;

import com.hoaphat.pvt.model.event.SercuritySchedule;

import java.util.List;

public interface ISercurityScheduleService {
    List<SercuritySchedule> getAll();

    List<SercuritySchedule> getAllForManagement();

    SercuritySchedule create(String str1, String str2, String str3, String str4);

    SercuritySchedule update(Integer id, String str1, String str2, String str3, String str4);

    void delete(Integer id);
}
