package com.example.UrlShortner.Controller;

import com.example.UrlShortner.Model.URLconstant;
import com.example.UrlShortner.Service.URLService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api")
public class UrlController {
    @Autowired
    URLService service;

    @PostMapping("/short")
    public String shorturl(@RequestParam String url){
        String shorturl=service.getShortUrl(url);
        return shorturl;
    }

    @GetMapping("/{shortenCode}")
    public ResponseEntity<Void> redirect(@PathVariable String shortenCode) {
        String shortUrl = URLconstant.BASE_URL + shortenCode;
        String originalUrl = service.getOriginalUrl(shortUrl);

        if (originalUrl == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(originalUrl))
                .build();
    }

    @GetMapping("/metrics")
    public List<String> metrics() {
        return service.getTopDomains();
    }


}
