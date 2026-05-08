package com.stock.financial.plugin.futu;

import java.lang.reflect.Field;
import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.joda.time.DateTime;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.stock.financial.dto.futu.DataDTO;
import com.stock.financial.dto.futu.FUTUResponseDTO;
import com.stock.financial.dto.BaseDTO;
import com.stock.financial.model.enums.ParameterType;
import com.stock.financial.plugin.BasePlugin;
import com.stock.financial.utils.FastJsonUtils;

public abstract class FUTUPlugin<K, V extends BaseDTO> extends BasePlugin<K, V> {

    protected final Logger       log = LoggerFactory.getLogger(getClass());

    protected final RestTemplate restTemplate;

    /**
     * handle jsoanArray
     *
     * @param jsonArray the jsonArray
     * @param keys the keys
     * @param k hte obj class
     */
    protected void handleValues(String[] keys, JSONArray jsonArray, K k) {
        for (int j = 0; j < keys.length; j++) {
            JSONObject obj = jsonArray.getJSONObject(j);
            handleValues(obj, keys[j], k);
        }
    }

    /**
     * standard handle values
     *
     * @param jsonObject the list jsonObject
     * @param k the obj class
     */
    protected void handleValues(JSONObject jsonObject, String key, K k) {
        try {
            Field field = k.getClass().getDeclaredField(StringUtils.uncapitalize(key));
            field.setAccessible(true);
            setValue(field, jsonObject, k);
        } catch (Exception e) {
            log.error("handle values occurred Exception.key:{}", key, e);
            throw new RuntimeException(e);
        }
    }

    /**
     * set value
     *
     * @param field the field
     * @param jsonObject the jsonObject
     * @param k the Object class
     * @throws IllegalAccessException the IllegalAccessException
     */
    private void setValue(Field field, JSONObject jsonObject, K k) throws IllegalAccessException {
        ParameterType parameterType = ParameterType.getByCode(field.getType().getSimpleName());
        setParameterValue(parameterType, jsonObject);
        field.set(k, parameterType.getCurrentValue());
    }

    /**
     * set parameter value
     *
     * @param parameterType the parameterType
     * @param jsonObject the jsonObject
     */
    private void setParameterValue(ParameterType parameterType, JSONObject jsonObject) {
        String value = jsonObject.getString("value");
        String ratio = jsonObject.getString("ratio");
        String ringRatio = jsonObject.getString("ringRatio");
        switch (parameterType) {
            case BIG_DECIMAL:
                BigDecimal stringValue = jsonObject.getBigDecimal("raw_value");
                parameterType.setCurrentValue(value, stringValue, ratio, ringRatio);
                break;
            case LONG:
                Long longValue = jsonObject.getLongValue("raw_value");
                parameterType.setCurrentValue(value, longValue, ratio, ringRatio);
                break;
            case STRING:
            default:
                String rawValue = jsonObject.getString("raw_value");
                parameterType.setCurrentValue(value, rawValue, ratio, ringRatio);
        }
    }

    @SuppressWarnings("unchecked")
    protected DataDTO<JSONArray> httpRequest(String url, Long date) {
        if (date != null) {
            url = url + "&date=" + new DateTime(date * 1000).toString("yyyy/MM/dd");
        }
        ResponseEntity<String> responseEntity = restTemplate.exchange(url, HttpMethod.GET, headers(), String.class);
        FUTUResponseDTO<JSONArray> fUTUResponse;
        try {
            fUTUResponse = FastJsonUtils.convertJSONString2Object(responseEntity.getBody(), FUTUResponseDTO.class);
        } catch (Exception e) {
            log.error("convertJSONString2Object occurred Exception.body:{}", responseEntity.getBody(), e);
            throw e;
        }
        if (fUTUResponse == null) {
            log.warn("FUTUResponse is null.url:{}", url);
            throw new RuntimeException("FUTUResponse is null");
        }
        return fUTUResponse.getData();
    }

    protected DataDTO<JSONArray> httpRequest(String url) {
        return httpRequest(url, null);
    }

    /**
     * get jsonArray
     *
     * @param data the data
     * @return jsonArray
     */
    protected JSONArray getJsonArray(DataDTO<JSONArray> data) {
        if (data == null) {
            return null;
        }
        if (data.getList() == null) {
            return null;
        }
        if (data.getList().getValues() == null) {
            return null;
        }
        return data.getList().getValues();
    }

    protected HttpEntity<MultiValueMap<String, String>> headers() {
        HttpHeaders headers = new HttpHeaders();
        headers.add("User-Agent",
                    "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/129.0.0.0 Safari/537.36");
        headers.add(HttpHeaders.COOKIE,
                    "csrfToken=3gGhU-D4WFoD8DRbwC6TXg6c; locale=zh-cn; cipher_device_id=1728952196833676; device_id=1728952196833676; futunn_lang=zh-CN; _ga_370Q8HQYD7=GS1.2.1728952197.1.1.1728952431.8.0.0; _ga=GA1.1.270724005.1728952197; _csrf=BSDGzzqJMKzy6OOz8zka2nT624gA9v_j; FUTU_TOOL_STAT_UNIQUE_ID=17289525802748384; _ga_XECT8CPR37=GS1.1.1728952197.1.1.1728952669.60.0.0; _ga_EJJJZFNPTW=GS1.1.1728952197.1.1.1728952669.0.0.0; sensorsdata2015jssdkcross=%7B%22distinct_id%22%3A%22ftv1H8JSMhxNnmlwxjyfImKNNYfGPOZgP0xk9UtyWxU1aCKKN8OLXmCc2W207dXkw%2B2e%22%2C%22first_id%22%3A%221928d94e0ea178a-0d42dcac3638538-16525637-1484784-1928d94e0eb1671%22%2C%22props%22%3A%7B%22%24latest_traffic_source_type%22%3A%22%E5%BC%95%E8%8D%90%E6%B5%81%E9%87%8F%22%2C%22%24latest_search_keyword%22%3A%22%E6%9C%AA%E5%8F%96%E5%88%B0%E5%80%BC%22%2C%22%24latest_referrer%22%3A%22https%3A%2F%2Fchatgpt.com%2F%22%7D%2C%22identities%22%3A%22eyIkaWRlbnRpdHlfY29va2llX2lkIjoiMTkyOGQ5NGUwZWExNzhhLTBkNDJkY2FjMzYzODUzOC0xNjUyNTYzNy0xNDg0Nzg0LTE5MjhkOTRlMGViMTY3MSIsIiRpZGVudGl0eV9sb2dpbl9pZCI6ImZ0djFIOEpTTWh4Tm5tbHd4anlmSW1LTk5ZZkdQT1pnUDB4azlVdHlXeFUxYUNLS044T0xYbUNjMlcyMDdkWGt3KzJlIn0%3D%22%2C%22history_login_id%22%3A%7B%22name%22%3A%22%24identity_login_id%22%2C%22value%22%3A%22ftv1H8JSMhxNnmlwxjyfImKNNYfGPOZgP0xk9UtyWxU1aCKKN8OLXmCc2W207dXkw%2B2e%22%7D%7D; uid=7229510; showWatch=1; locale.sig=ObiqV0BmZw7fEycdGJRoK-Q0Yeuop294gBeiHL1LqgQ; passport_dp_data=Jl1w1ptFt7YiZ%2F3fyvF80SKmbtalAoUadFgzCgpJ%2BjSMKhk1SFwMMwgkZ8qR2XG3V7xugAXAoz51SN6IniAk0RcM5cMEoogz3Z4ZqB12jk4%3D; web_sig=Sw5bX%2BEOShDDY5atVVUimsu1Lx8V4%2FI%2BgjxO%2F1m3GTIHnUs%2FpJO1lef6jdXuQZl2a80j4eNg2VGzIMyzD0cjAVHVhunTdZO64ctBtt%2BBEzetofxCcCfOzg9qbQGIbB3XKotgsZsqhn%2Bmv7uV50kzIg%3D%3D; PHPSESSID=c9bc9kctkhg2did1ai9a6mdfl6; ftreport-jssdk%40session={%22distinctId%22:%22ftv1TR9n2fSL1srs6OACgt/xbSNc+UrQTX51fYU7cfi2ESnq0BMyCKTBaogEJPGAz3uQ%22%2C%22firstId%22:%22ftv1H8JSMhxNnmlwxjyfImKNNdTUuWwkNa1tvM83Z6MdI1iKN8OLXmCc2W207dXkw+2e%22%2C%22latestReferrer%22:%22https://www.futunn.com/stock/688016-SH/financial/balance-sheet?global_content={%5C%22promote_id%5C%22%253A13766%2C%5C%22sub_promote_id%5C%22%253A1}%22}");
        headers.add("Futu-X-Csrf-Token", "3gGhU-D4WFoD8DRbwC6TXg6c");
        headers.add("Priority", "u=1, i");
        headers.add("Quote-Token", "34b73cc51a");
        headers.add("Accept", "application/json, text/plain, */*");
        headers.add("Sec-Fetch-Site", "same-origin");
        headers.add("Sec-Fetch-Mode", "cors");
        headers.add("Sec-Fetch-Dest", "empty");
        headers.add("Sec-ch-ua-platform", "macOS");
        headers.add("Sec-ch-ua-mobile", "?0");
        headers.add("Content-Type", "application/json; charset=utf-8");
        headers.add("authority", "www.futunn.com");
        headers.add("Sec-Ch-Ua", "\"Google Chrome\";v=\"129\", \"Not=A?Brand\";v=\"8\", \"Chromium\";v=\"129\"");
        headers.add("Referer",
                    "https://www.futunn.com/stock/688016-SH/financial/balance-sheet?global_content=%7B%22promote_id%22%3A13766,%22sub_promote_id%22%3A1%7D");

        return new HttpEntity<>(headers);
    }

    protected FUTUPlugin(RestTemplate restTemplate){
        super(restTemplate);
        this.restTemplate = restTemplate;
    }

}
