package com.example.UrlShortner.Service;

import com.example.UrlShortner.Model.URLconstant;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class URLServiceTest {

    @InjectMocks
    URLService service;

    @Test
    void testGetShortUrlStoresMapping() {
        String originalUrl = "https://www.youtube.com/watch?v=abc123";
        String shortUrl = service.getShortUrl(originalUrl);

        assertNotNull(shortUrl);
        assertTrue(shortUrl.contains(URLconstant.BASE_URL));

        assertEquals(originalUrl, service.getOriginalUrl(shortUrl));
    }

    @Test
    void testGetShortUrlReturnsSameForDuplicate() {
        String originalUrl = "https://www.udemy.com/course/java";
        String shortUrl1 = service.getShortUrl(originalUrl);
        String shortUrl2 = service.getShortUrl(originalUrl);

        assertEquals(shortUrl1, shortUrl2);
    }

    @Test
    void testGetTopDomains() {
        service.getShortUrl("https://www.youtube.com/watch?v=abc123");
        service.getShortUrl("https://www.udemy.com/course/java");
        service.getShortUrl("https://www.wikipedia.org/wiki/Java");
        service.getShortUrl("https://www.youtube.com/watch?v=xyz456");

        List<String> topDomains = service.getTopDomains();

        assertEquals(3, topDomains.size());
    }


    }
