package com.hoaphat.pvt.service;

import com.hoaphat.pvt.model.event.SercuritySchedule;
import com.hoaphat.pvt.repository.event.ISercurityScheduleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class SercurityScheduleService implements ISercurityScheduleService{
    @Autowired
    private ISercurityScheduleRepository sercurityScheduleRepository;

    @Override
    public List<SercuritySchedule> getAll() {
        List<SercuritySchedule> result = new ArrayList<>();
        for (SercuritySchedule schedule : sercurityScheduleRepository.findAllByOrderByIdAsc()) {
            if (hasContent(schedule)) {
                result.add(schedule);
            }
        }
        return result;
    }

    @Override
    public List<SercuritySchedule> getAllForManagement() {
        return sercurityScheduleRepository.findAllByOrderByIdAsc();
    }

    @Override
    public SercuritySchedule create(String str1, String str2, String str3, String str4) {
        SercuritySchedule schedule = new SercuritySchedule();
        applyContent(schedule, str1, str2, str3, str4);
        return sercurityScheduleRepository.save(schedule);
    }

    @Override
    public SercuritySchedule update(Integer id, String str1, String str2, String str3, String str4) {
        if (id == null) {
            throw new IllegalArgumentException("Thông báo không hợp lệ.");
        }
        SercuritySchedule schedule = sercurityScheduleRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Thông báo không còn tồn tại."));
        applyContent(schedule, str1, str2, str3, str4);
        return sercurityScheduleRepository.save(schedule);
    }

    @Override
    public void delete(Integer id) {
        if (id == null || !sercurityScheduleRepository.existsById(id)) {
            throw new IllegalArgumentException("Thông báo không còn tồn tại.");
        }
        sercurityScheduleRepository.deleteById(id);
    }

    private void applyContent(SercuritySchedule schedule, String str1, String str2,
                              String str3, String str4) {
        String title = normalize(str1);
        String firstContent = normalize(str2);
        String secondContent = normalize(str3);
        String thirdContent = normalize(str4);
        validateLength(title);
        validateLength(firstContent);
        validateLength(secondContent);
        validateLength(thirdContent);
        if (!hasText(title) && !hasText(firstContent)
                && !hasText(secondContent) && !hasText(thirdContent)) {
            throw new IllegalArgumentException("Cần nhập ít nhất một nội dung thông báo.");
        }
        schedule.setStr1(title);
        schedule.setStr2(firstContent);
        schedule.setStr3(secondContent);
        schedule.setStr4(thirdContent);
    }

    private String normalize(String value) {
        return value == null ? "" : value.trim();
    }

    private void validateLength(String value) {
        if (value.length() > 255) {
            throw new IllegalArgumentException("Mỗi phần thông báo không được vượt quá 255 ký tự.");
        }
    }

    private boolean hasContent(SercuritySchedule schedule) {
        return schedule != null && (hasText(schedule.getStr1())
                || hasText(schedule.getStr2())
                || hasText(schedule.getStr3())
                || hasText(schedule.getStr4()));
    }

    private boolean hasText(String value) {
        return value != null && !value.trim().isEmpty();
    }
}
