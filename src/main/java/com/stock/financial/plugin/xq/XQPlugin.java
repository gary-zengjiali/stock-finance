package com.stock.financial.plugin.xq;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.util.CollectionUtils;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import com.stock.financial.dto.ResponseDTO;
import com.stock.financial.dto.dc.StockQuery;
import com.stock.financial.dto.xq.XQBaseDTO;
import com.stock.financial.plugin.BasePlugin;

public abstract class XQPlugin<K, V extends XQBaseDTO> extends BasePlugin<K, V> {

    protected final Logger       log = LoggerFactory.getLogger(getClass());

    protected final RestTemplate restTemplate;

    public ResponseDTO<List<K>> getData(StockQuery query) {
        String url = getURI(query);
        ResponseDTO<List<K>> responseDTO = new ResponseDTO<>();
        List<K> all = new ArrayList<>();
        List<V> list = convert(httpRequest(url, null));
        do {
            Long timestamp = null;
            for (V v : list) {
                all.add(mapToData(v, responseDTO));
                timestamp = v.getReportDate();
            }
            if (!CollectionUtils.isEmpty(list)) {
                list = convert(httpRequest(url, getTimestamp(timestamp)));
            }
        } while (!CollectionUtils.isEmpty(list));
        responseDTO.setData(all);
        postProcessList(query, responseDTO);
        return responseDTO;
    }

    /**
     * get uri
     *
     * @return URI
     */
    protected abstract String getURI(StockQuery query);

    protected abstract List<V> convert(String jsonStr);

    /**
     * request
     *
     * @param url the url
     * @param timestamp the timestamp
     * @return Response
     */
    protected String httpRequest(String url, Long timestamp) {
        if (timestamp != null) {
            url = url + timestamp;
        }
        try {
            ResponseEntity<String> responseEntity = restTemplate.exchange(url, HttpMethod.GET, headers(), String.class);
            return responseEntity.getBody();
        } catch (Exception e) {
            log.error("http reqeust xq occurred Exception.url:{}", url, e);
            throw new RuntimeException(e);
        }
    }

    /**
     * get the time of the previous quarter based on the timesramp
     *
     * @param timestamp the timestamp
     * @return timesamp
     */
    protected Long getTimestamp(Long timestamp) {
        // 将时间戳转换为 LocalDateTime
        LocalDate date = Instant.ofEpochMilli(timestamp).atZone(ZoneId.systemDefault()).toLocalDate();
        // 往前推1个季度（3个月）
        LocalDate newDate = date.minusMonths(3);
        // 将新的 LocalDate 转换回时间戳
        return newDate.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    /**
     * headers
     *
     * @return entity
     */
    protected HttpEntity<MultiValueMap<String, String>> headers() {
        HttpHeaders headers = new HttpHeaders();
        headers.add("user-agent",
                    "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/54.0.2840.99 Safari/537.36");
        headers.add(HttpHeaders.COOKIE,
                    "s=ci15l6k2ko; cookiesu=291728974445788; device_id=02b7dccd5c55c4d252029a094b882643; smidV2=2024101514404687508de892595d367210c033f2434b6c006463c3928bfbdd0; bid=568d4dc2e8cce9d245f27b2a5044ffff_m2a2rig7; u=291728974445788; acw_tc=0a27a9e517491133816897797e00578bd6390474792aa8d89b4619953bd35b; xq_a_token=1761314ec4bc6cbe0dec68e68a1d6903623a1853; xqat=1761314ec4bc6cbe0dec68e68a1d6903623a1853; xq_r_token=113ff6c9d2f7990e25c1079246420fdf17bcc4f7; xq_id_token=eyJ0eXAiOiJKV1QiLCJhbGciOiJSUzI1NiJ9.eyJ1aWQiOi0xLCJpc3MiOiJ1YyIsImV4cCI6MTc1MTI0NTg0MywiY3RtIjoxNzQ5MTEzMzQ4MTY2LCJjaWQiOiJkOWQwbjRBWnVwIn0.UzTaRsqweeGO-ODDuvh63vStLdOzMGNm4fq2ZyEnUmTExEeg2ZFomX2CqbhNotddEKMoMNVwFkz8HcktihVC1xoDtUG2GQ14aXc_oELvC1bfnZbFiQ1-GSnJThf0_LKJDkvlwMZWoxXSWgb7b6fdWfq8bXpr8ELcVfXif8gvkgCVTcYacHkl468kbkMVoLYzCzzq9oTWFucXhOWO3nQEGuirsBMeJxqz7tzjIvLk0mBtTze3gLrEolJvONof3qAhkVp0jQYvy99VmvVpn6RMsmkSpKUIiQzPTPLWUHnJrtFqBdn0oCfTP-uUX4OSV_mDa7ioLylcdp6KkowBtqd-Ng; is_overseas=0; .thumbcache_f24b8bbe5a5934237bbc0eda20c1b6e7=Ma/aalHW78TuzvjwSaJdd5hvbInLr/WnVUebZ6Ru5yfIEDnXFnVypVP2vTnQdr0KsuvBwh5+gpJKZN0I/idq9w%3D%3D; ssxmod_itna=Qq+20KDIxRoTi7eKAK9GbDRDQwDKq0dGMD3qiQGgDYq7=GFnDCOGz=mDBKD87QK9xDvK84KbwKCDBwDpiDnqD8XDQeDv4Zb74C5RpYueI8RgqHK=3OeQ1u=3kQDzipo7IOv89B4xAoYsDibDBKDna4DjhqHDemaDCeDQxirDD4DA0YD0Eo+pDDdaSAmF9HoP4x+a4GWpQB3pDGCR4Gt+REva95xa4DW240kh4iaqI+IplxDE2hRpjbpD7pjEAQ0q4i33ZY0Dq0OgbB5RGgI1F49hQG1L54HPP4PQaiiQju45jqtyTiioBa4YGS44Ptirn2xtDsB+DgbX4hrB4H92Db4y/FBKnBGBrmwV7+bRr1+5xb0HQOoa5tBhNYDiFux4+rjDqRHtnDPbRM7GDD; ssxmod_itna2=Qq+20KDIxRoTi7eKAK9GbDRDQwDKq0dGMD3qiQGgDYq7=GFnDCOGz=mDBKD87QK9xDvK84KbwIiDG3W0=e0OYYGa8m7fT=eD0Hjx5I/3vIfWS8GiB1G2n6r74ju6ZScxoIV80W=Wfz0=ftGhRS4EE9gfeqohiCjrYqODCB254D+hGtYYw+nTxD");
        return new HttpEntity<>(headers);
    }

    protected XQPlugin(RestTemplate restTemplate){
        super(restTemplate);
        this.restTemplate = restTemplate;
    }

}
