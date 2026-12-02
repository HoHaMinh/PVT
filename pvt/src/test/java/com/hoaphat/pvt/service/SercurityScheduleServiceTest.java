package com.hoaphat.pvt.service;

import com.hoaphat.pvt.model.event.SercuritySchedule;
import com.hoaphat.pvt.repository.event.ISercurityScheduleRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SercurityScheduleServiceTest {
    @Mock
    private ISercurityScheduleRepository repository;

    @InjectMocks
    private SercurityScheduleService service;

    @Test
    void getAllRemovesNullAndWhitespaceOnlyMessages() {
        SercuritySchedule empty = new SercuritySchedule(1, null, " ", "", null);
        SercuritySchedule content = new SercuritySchedule(2, "Nhắc lịch", null,
                "Kiểm tra hồ sơ", " ");
        when(repository.findAllByOrderByIdAsc()).thenReturn(Arrays.asList(null, empty, content));

        List<SercuritySchedule> result = service.getAll();

        assertEquals(1, result.size());
        assertSame(content, result.get(0));
    }

    @Test
    void createTrimsAndSavesAllContentParts() {
        service.create(" Lịch tháng 11 ", " Khu A ", " Khu B ", " Kiểm tra chéo ");

        ArgumentCaptor<SercuritySchedule> captor = ArgumentCaptor.forClass(SercuritySchedule.class);
        verify(repository).save(captor.capture());
        assertEquals("Lịch tháng 11", captor.getValue().getStr1());
        assertEquals("Khu A", captor.getValue().getStr2());
        assertEquals("Khu B", captor.getValue().getStr3());
        assertEquals("Kiểm tra chéo", captor.getValue().getStr4());
    }

    @Test
    void blankMessageIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> service.create(" ", null, "", "  "));
    }

    @Test
    void updateChangesExistingRecordWithoutReplacingItsId() {
        SercuritySchedule existing = new SercuritySchedule(7, "Cũ", "", "", "");
        when(repository.findById(7)).thenReturn(Optional.of(existing));

        service.update(7, "Mới", "Nội dung", "", "");

        assertEquals(Integer.valueOf(7), existing.getId());
        assertEquals("Mới", existing.getStr1());
        assertEquals("Nội dung", existing.getStr2());
        verify(repository).save(existing);
    }

    @Test
    void deleteRequiresAnExistingRecord() {
        when(repository.existsById(99)).thenReturn(false);

        assertThrows(IllegalArgumentException.class, () -> service.delete(99));
    }
}
