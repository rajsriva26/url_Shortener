This project is for URl shortner

-------Controller---------
1./api/short
for the incoming request as above with query parameter as any website, we take in the value of the incoming website and then there
service call taking the incoming website and generating the shorturl and given as response.

2./api/{shortenCode}
in order the redirect our short url to original url we take the hexa code of the shortened url and pass then as a path variable in
the api call and after the business logic is performed to find the original url ,we redirect our postman to it.

3./api/metrics
in order the find the top3 website mostly shortened we can use this api, this api will return a List<String> and the string added in
list are having values of the domain concatenated with number of occurences.

--------Service-------
1.getShortUrl()
the above method is responsible for creation of shorten url for an incoming larger url. It takes the larger url as input and add a base
url as "http://bitly.com/" and we calculate the hexacode for the same and add it in base url. Before calculation we check in our map
urltoShort whether that url has been shortened before , if yes we return the exisiting old one else we create a new shorten url and add
in our urltoShort map along with shortToUrl map.

2.getOriginalUrl()
this method helps us to find the original url which was shortened. We already have an exisiting map where we added all the shortened
url correspoding to there original url , we simply use that map and return the original url.

3.getTopDomains()
this method help us to find the top 3 domains which were mostly occurered, we simply sort the map on the basis of values and then
limit the top 3 values and add them into a list.

4.getDomain()
in order to filter the domain of the incoming url we can use this method.