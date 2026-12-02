package com.hoaphat.pvt.controller;

import com.hoaphat.pvt.model.event.SercuritySchedule;
import com.hoaphat.pvt.service.ISercurityScheduleService;
import com.hoaphat.pvt.service.NotificationService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@SpringBootTest(properties = "app.site-name=Phòng vật tư Test")
@AutoConfigureMockMvc
class SercuritySchedulePageIntegrationTest {
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ISercurityScheduleService service;

    @MockBean
    private NotificationService notificationService;

    @Test
    void managerCanOpenManagementPage() throws Exception {
        SercuritySchedule message = new SercuritySchedule(4, "Lịch tháng 11",
                "Khu A", "Khu B", "Kiểm tra chéo");
        when(service.getAllForManagement()).thenReturn(Collections.singletonList(message));

        mockMvc.perform(get("/home/manager/security-messages")
                        .with(user("manager").roles("MANAGER")))
                .andExpect(status().isOk())
                .andExpect(view().name("securityMessages"))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Quản lý thông báo lịch")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Lịch tháng 11")));
    }

    @Test
    void employeeCannotOpenManagementPage() throws Exception {
        mockMvc.perform(get("/home/manager/security-messages")
                        .with(user("employee").roles("EMPLOYEE")))
                .andExpect(status().isForbidden());
    }

    @Test
    void managerCanUpdateMessage() throws Exception {
        mockMvc.perform(post("/home/manager/security-messages/4/update")
                        .param("str1", "Lịch tháng 12")
                        .param("str2", "Khu A")
                        .param("str3", "Khu B")
                        .param("str4", "Kiểm tra chéo")
                        .with(user("manager").roles("MANAGER"))
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/home/manager/security-messages"));

        verify(service).update(4, "Lịch tháng 12", "Khu A", "Khu B", "Kiểm tra chéo");
    }
}
