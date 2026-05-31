package com.drive.util;

import com.drive.core.exception.HttpRequestException;
import lombok.experimental.UtilityClass;
import lombok.extern.slf4j.Slf4j;

import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

/**
 * @author zephyr26531
 * @date 2026/5/31 17:47
 * @description:
 * @version: 1.0
 */
@UtilityClass
@Slf4j
public class HttpClientUtil {

    private static final String CONTENT_TYPE = "Content-Type";

    private static final String X_WWW_FORM_URLENCODED = "application/x-www-form-urlencoded";

    private static final String OCTET_STREAM = "application/octet-stream";

    private static final String AUTHORIZATION = "Authorization";

    private static final String BEARER = "Bearer ";

    public static HttpResponse<String> sendGetRequest(String uri) {

        try(HttpClient client = HttpClient.newHttpClient()) {
            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(uri))
                .GET()
                .build();

            return client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (Exception e) {
            log.error("send get request failed, ", e);
            Thread.currentThread().interrupt();
            throw new HttpRequestException("HTTP request failed", e);
        }

    }

    public static HttpResponse<String> sendPostRequest(String uri, String params) {

        try(HttpClient client = HttpClient.newHttpClient()) {
            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(uri))
                .header(CONTENT_TYPE, X_WWW_FORM_URLENCODED)
                .POST(HttpRequest.BodyPublishers.ofString(params))
                .build();

            return client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (Exception e) {
            log.error("send post request failed, ", e);
            Thread.currentThread().interrupt();
            throw new HttpRequestException("HTTP request failed", e);
        }
    }

    public HttpResponse<String> uploadFile(String uri, String accessToken, InputStream inputStream) {
        try(HttpClient client = HttpClient.newHttpClient()) {
            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(uri))
                .header(AUTHORIZATION, BEARER + accessToken)
                .header(CONTENT_TYPE, OCTET_STREAM)
                .PUT(HttpRequest.BodyPublishers.ofInputStream(() -> inputStream))
                .build();
            return client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (Exception e) {
            log.error("upload file request failed, ", e);
            Thread.currentThread().interrupt();
            throw new HttpRequestException("HTTP request failed", e);
        }

    }

}