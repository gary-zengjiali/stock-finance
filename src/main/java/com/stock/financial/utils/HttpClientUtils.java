package com.stock.financial.utils;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.commons.beanutils.ConvertUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.NameValuePair;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.utils.URIBuilder;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.util.EntityUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @author gary
 * @date 2018/10/16 9:51 AM
 */
public class HttpClientUtils {

    private static Logger log = LoggerFactory.getLogger(HttpClientUtils.class);

    public static String get(String url) {
        String result;
        try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
            URI uri = new URIBuilder(url).build();
            HttpGet httpGet = new HttpGet(uri);
            HttpResponse response = httpClient.execute(httpGet);
            result = returnResult(response, url);
        } catch (URISyntaxException | IOException e) {
            log.error("http get occurred URISyntaxException | IOException.url:{}", url);
            throw new RuntimeException(e);
        }
        return result;
    }

    /**
     * POST request
     *
     * @param url URL
     * @param parameterMap request parameter
     * @return result
     */
    public static String post(String url, Map<String, Object> parameterMap) {
        String result;
        try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
            HttpPost httpPost = new HttpPost(url);
            List<NameValuePair> nameValuePairs = new ArrayList<>();
            if (parameterMap != null) {
                for (Map.Entry<String, Object> entry : parameterMap.entrySet()) {
                    String name = entry.getKey();
                    String value = ConvertUtils.convert(entry.getValue());
                    if (StringUtils.isNotEmpty(name)) {
                        nameValuePairs.add(new BasicNameValuePair(name, value));
                    }
                }
            }
            httpPost.setEntity(new UrlEncodedFormEntity(nameValuePairs, "UTF-8"));
            HttpResponse httpResponse = httpClient.execute(httpPost);
            result = returnResult(httpResponse, url);
        } catch (IOException e) {
            log.error("Please check if the url is valid.url:{}", url, e);
            throw new RuntimeException("Please check if the url is valid.");
        }
        return result;
    }

    private static String returnResult(HttpResponse httpResponse, String url) throws IOException {
        String result;
        int httpStatus = 200;
        if (httpResponse.getStatusLine().getStatusCode() != httpStatus) {
            log.warn("http response.code:{},url:{}", httpResponse.getStatusLine().getStatusCode(), url);
            throw new RuntimeException("http request code is not 200.");
        }
        HttpEntity httpEntity = httpResponse.getEntity();

        result = EntityUtils.toString(httpEntity);
        EntityUtils.consume(httpEntity);
        return result;
    }
}
