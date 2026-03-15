package com.example.UrlShortner.Controller;

import com.example.UrlShortner.Model.URLconstant;
import com.example.UrlShortner.Service.URLService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.ImportAutoConfiguration;
import org.springframework.boot.hibernate.autoconfigure.HibernateJpaAutoConfiguration;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@WebMvcTest(UrlController.class)
@AutoConfigureMockMvc(addFilters = false)
@ImportAutoConfiguration(exclude = {
        DataSourceAutoConfiguration.class,
        HibernateJpaAutoConfiguration.class
})

public class UrlControllerTest {
    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    URLService service;

    @Test
    void testShortUrl() throws Exception {
        String originalUrl = "https://www.youtube.com/valorant";
        String shortUrl = "http://bitly.com/yt123";

        when(service.getShortUrl(originalUrl)).thenReturn(shortUrl);

        mockMvc.perform(post("/api/short")
                        .param("url", originalUrl))
                .andExpect(status().isOk())
                .andExpect(content().string(shortUrl));
    }

    @Test
    void testRedirectFound() throws Exception {
        String shortenCode = "yt123";
        String shortUrl = URLconstant.BASE_URL + shortenCode;
        String originalUrl = "https://www.youtube.com/watch?v=abc123";

        when(service.getOriginalUrl(shortUrl)).thenReturn(originalUrl);

        mockMvc.perform(get("/api/" + shortenCode))
                .andExpect(status().isFound())  // 302
                .andExpect(header().string("Location", originalUrl));
    }

    @Test
    void testRedirectNotFound() throws Exception {
        String shortenCode = "invalid";
        String shortUrl = URLconstant.BASE_URL + shortenCode;

        when(service.getOriginalUrl(shortUrl)).thenReturn(null);

        mockMvc.perform(get("/api/" + shortenCode))
                .andExpect(status().isNotFound());
    }

    @Test
    void testMetricsReturnsTopDomains() throws Exception {
        List<String> mockDomains = List.of(
                "youtube.com: 2",
                "udemy.com: 1",
                "wikipedia.org: 1"
        );

        when(service.getTopDomains()).thenReturn(mockDomains);

        mockMvc.perform(get("/api/metrics"))
                .andExpect(status().isOk());
    }


}
