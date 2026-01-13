package com.watayouxiang.httpclient.model.response;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

/**
 * author : TaoWang
 * date : 2020-01-07
 * desc :
 */
public class SigInDateListResp implements Serializable {

    public int consecutiveDays;
    public List<String> checkDateList;

    public Map<String, String> map;
    public double allAmount;

}
