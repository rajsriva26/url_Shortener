package com.example.UrlShortner.Service;

import com.example.UrlShortner.Model.URLconstant;
import org.springframework.stereotype.Service;

import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class URLService {

    private final Map<String, String> urlToShort = new ConcurrentHashMap<>();
    private final Map<String, String> shortToUrl = new ConcurrentHashMap<>();
    private final Map<String, Integer> domainCount = new ConcurrentHashMap<>();
        public String getShortUrl(String incomingUrl) {
        if (urlToShort.containsKey(incomingUrl)) {
            return urlToShort.get(incomingUrl);
        }
        String shortCode = Integer.toHexString(incomingUrl.hashCode());
        String shortUrl = URLconstant.BASE_URL+shortCode;

        urlToShort.put(incomingUrl, shortUrl);
        shortToUrl.put(shortUrl, incomingUrl);

        String domain = getDomain(incomingUrl);
        domainCount.put(domain, domainCount.getOrDefault(domain, 0) + 1);

        return shortUrl;
    }

    public String getOriginalUrl(String shortUrl) {
        return shortToUrl.get(shortUrl);
    }

    public List<String> getTopDomains() {
        List<String> top3Domains= domainCount.entrySet().stream().sorted((a,b)->b.getValue()
                .compareTo(a.getValue())).limit(3)
                .map(entry->entry.getKey()+": "+entry.getValue()).toList();
        return top3Domains;
    }


    private String getDomain(String incomingUrl){
        try {
            return new URL(incomingUrl).getHost();
        }catch (Exception e){
            return "incorrect url";
        }
    }

}
