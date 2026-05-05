package com.adjust.sdk.webbridge;

import android.net.Uri;
import android.webkit.WebView;
import com.adjust.sdk.AdjustAttribution;
import com.adjust.sdk.AdjustEventFailure;
import com.adjust.sdk.AdjustEventSuccess;
import com.adjust.sdk.AdjustFactory;
import com.adjust.sdk.AdjustSessionFailure;
import com.adjust.sdk.AdjustSessionSuccess;
import com.adjust.sdk.ILogger;
import com.adyen.checkout.components.core.Address;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class AdjustBridgeUtil {
    public static void execAdidCallbackCommand(final WebView webView, final String str, final String str2) {
        if (webView == null) {
            return;
        }
        webView.post(new Runnable() { // from class: com.adjust.sdk.webbridge.AdjustBridgeUtil.2
            @Override // java.lang.Runnable
            public void run() {
                if (str2 == null) {
                    webView.loadUrl("javascript:" + str + "(null);");
                    return;
                }
                webView.loadUrl("javascript:" + str + "('" + str2 + "');");
            }
        });
    }

    public static void execAttributionCallbackCommand(final WebView webView, final String str, final AdjustAttribution adjustAttribution) {
        if (webView == null) {
            return;
        }
        webView.post(new Runnable() { // from class: com.adjust.sdk.webbridge.AdjustBridgeUtil.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (adjustAttribution == null) {
                        webView.loadUrl("javascript:" + str + "(null);");
                        return;
                    }
                    JSONObject jSONObject = new JSONObject();
                    Object obj = adjustAttribution.trackerName;
                    if (obj == null) {
                        obj = JSONObject.NULL;
                    }
                    jSONObject.put("trackerName", obj);
                    Object obj2 = adjustAttribution.trackerToken;
                    if (obj2 == null) {
                        obj2 = JSONObject.NULL;
                    }
                    jSONObject.put("trackerToken", obj2);
                    Object obj3 = adjustAttribution.campaign;
                    if (obj3 == null) {
                        obj3 = JSONObject.NULL;
                    }
                    jSONObject.put("campaign", obj3);
                    Object obj4 = adjustAttribution.network;
                    if (obj4 == null) {
                        obj4 = JSONObject.NULL;
                    }
                    jSONObject.put("network", obj4);
                    Object obj5 = adjustAttribution.creative;
                    if (obj5 == null) {
                        obj5 = JSONObject.NULL;
                    }
                    jSONObject.put("creative", obj5);
                    Object obj6 = adjustAttribution.adgroup;
                    if (obj6 == null) {
                        obj6 = JSONObject.NULL;
                    }
                    jSONObject.put("adgroup", obj6);
                    Object obj7 = adjustAttribution.clickLabel;
                    if (obj7 == null) {
                        obj7 = JSONObject.NULL;
                    }
                    jSONObject.put("clickLabel", obj7);
                    Object obj8 = adjustAttribution.costType;
                    if (obj8 == null) {
                        obj8 = JSONObject.NULL;
                    }
                    jSONObject.put("costType", obj8);
                    Double d11 = adjustAttribution.costAmount;
                    jSONObject.put("costAmount", (d11 == null || d11.isNaN()) ? 0.0d : adjustAttribution.costAmount.doubleValue());
                    Object obj9 = adjustAttribution.costCurrency;
                    if (obj9 == null) {
                        obj9 = JSONObject.NULL;
                    }
                    jSONObject.put("costCurrency", obj9);
                    Object obj10 = adjustAttribution.fbInstallReferrer;
                    if (obj10 == null) {
                        obj10 = JSONObject.NULL;
                    }
                    jSONObject.put("fbInstallReferrer", obj10);
                    jSONObject.put("jsonResponse", adjustAttribution.jsonResponse == null ? JSONObject.NULL : new JSONObject(adjustAttribution.jsonResponse));
                    webView.loadUrl("javascript:" + str + "(" + jSONObject.toString() + ");");
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        });
    }

    public static void execEventFailureCallbackCommand(final WebView webView, final String str, final AdjustEventFailure adjustEventFailure) {
        if (webView == null || adjustEventFailure == null) {
            return;
        }
        webView.post(new Runnable() { // from class: com.adjust.sdk.webbridge.AdjustBridgeUtil.7
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject = new JSONObject();
                try {
                    Object obj = adjustEventFailure.eventToken;
                    if (obj == null) {
                        obj = JSONObject.NULL;
                    }
                    jSONObject.put("eventToken", obj);
                    Object obj2 = adjustEventFailure.message;
                    if (obj2 == null) {
                        obj2 = JSONObject.NULL;
                    }
                    jSONObject.put("message", obj2);
                    Object obj3 = adjustEventFailure.adid;
                    if (obj3 == null) {
                        obj3 = JSONObject.NULL;
                    }
                    jSONObject.put("adid", obj3);
                    Object obj4 = adjustEventFailure.timestamp;
                    if (obj4 == null) {
                        obj4 = JSONObject.NULL;
                    }
                    jSONObject.put("timestamp", obj4);
                    jSONObject.put("willRetry", adjustEventFailure.willRetry ? String.valueOf(true) : String.valueOf(false));
                    Object obj5 = adjustEventFailure.callbackId;
                    if (obj5 == null) {
                        obj5 = JSONObject.NULL;
                    }
                    jSONObject.put("callbackId", obj5);
                    Object obj6 = adjustEventFailure.jsonResponse;
                    if (obj6 == null) {
                        obj6 = JSONObject.NULL;
                    }
                    jSONObject.put("jsonResponse", obj6);
                    webView.loadUrl("javascript:" + str + "(" + jSONObject.toString() + ");");
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        });
    }

    public static void execEventSuccessCallbackCommand(final WebView webView, final String str, final AdjustEventSuccess adjustEventSuccess) {
        if (webView == null || adjustEventSuccess == null) {
            return;
        }
        webView.post(new Runnable() { // from class: com.adjust.sdk.webbridge.AdjustBridgeUtil.6
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject = new JSONObject();
                try {
                    Object obj = adjustEventSuccess.eventToken;
                    if (obj == null) {
                        obj = JSONObject.NULL;
                    }
                    jSONObject.put("eventToken", obj);
                    Object obj2 = adjustEventSuccess.message;
                    if (obj2 == null) {
                        obj2 = JSONObject.NULL;
                    }
                    jSONObject.put("message", obj2);
                    Object obj3 = adjustEventSuccess.adid;
                    if (obj3 == null) {
                        obj3 = JSONObject.NULL;
                    }
                    jSONObject.put("adid", obj3);
                    Object obj4 = adjustEventSuccess.timestamp;
                    if (obj4 == null) {
                        obj4 = JSONObject.NULL;
                    }
                    jSONObject.put("timestamp", obj4);
                    Object obj5 = adjustEventSuccess.callbackId;
                    if (obj5 == null) {
                        obj5 = JSONObject.NULL;
                    }
                    jSONObject.put("callbackId", obj5);
                    Object obj6 = adjustEventSuccess.jsonResponse;
                    if (obj6 == null) {
                        obj6 = JSONObject.NULL;
                    }
                    jSONObject.put("jsonResponse", obj6);
                    webView.loadUrl("javascript:" + str + "(" + jSONObject.toString() + ");");
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        });
    }

    public static void execSessionFailureCallbackCommand(final WebView webView, final String str, final AdjustSessionFailure adjustSessionFailure) {
        if (webView == null || adjustSessionFailure == null) {
            return;
        }
        webView.post(new Runnable() { // from class: com.adjust.sdk.webbridge.AdjustBridgeUtil.5
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject = new JSONObject();
                try {
                    Object obj = adjustSessionFailure.message;
                    if (obj == null) {
                        obj = JSONObject.NULL;
                    }
                    jSONObject.put("message", obj);
                    Object obj2 = adjustSessionFailure.adid;
                    if (obj2 == null) {
                        obj2 = JSONObject.NULL;
                    }
                    jSONObject.put("adid", obj2);
                    Object obj3 = adjustSessionFailure.timestamp;
                    if (obj3 == null) {
                        obj3 = JSONObject.NULL;
                    }
                    jSONObject.put("timestamp", obj3);
                    jSONObject.put("willRetry", adjustSessionFailure.willRetry ? String.valueOf(true) : String.valueOf(false));
                    Object obj4 = adjustSessionFailure.jsonResponse;
                    if (obj4 == null) {
                        obj4 = JSONObject.NULL;
                    }
                    jSONObject.put("jsonResponse", obj4);
                    webView.loadUrl("javascript:" + str + "(" + jSONObject.toString() + ");");
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        });
    }

    public static void execSessionSuccessCallbackCommand(final WebView webView, final String str, final AdjustSessionSuccess adjustSessionSuccess) {
        if (webView == null || adjustSessionSuccess == null) {
            return;
        }
        webView.post(new Runnable() { // from class: com.adjust.sdk.webbridge.AdjustBridgeUtil.4
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject = new JSONObject();
                try {
                    Object obj = adjustSessionSuccess.message;
                    if (obj == null) {
                        obj = JSONObject.NULL;
                    }
                    jSONObject.put("message", obj);
                    Object obj2 = adjustSessionSuccess.adid;
                    if (obj2 == null) {
                        obj2 = JSONObject.NULL;
                    }
                    jSONObject.put("adid", obj2);
                    Object obj3 = adjustSessionSuccess.timestamp;
                    if (obj3 == null) {
                        obj3 = JSONObject.NULL;
                    }
                    jSONObject.put("timestamp", obj3);
                    Object obj4 = adjustSessionSuccess.jsonResponse;
                    if (obj4 == null) {
                        obj4 = JSONObject.NULL;
                    }
                    jSONObject.put("jsonResponse", obj4);
                    webView.loadUrl("javascript:" + str + "(" + jSONObject.toString() + ");");
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        });
    }

    public static void execSingleValueCallback(final WebView webView, final String str, final String str2) {
        if (webView == null) {
            return;
        }
        webView.post(new Runnable() { // from class: com.adjust.sdk.webbridge.AdjustBridgeUtil.8
            @Override // java.lang.Runnable
            public void run() {
                webView.loadUrl("javascript:" + str + "('" + str2 + "');");
            }
        });
    }

    public static Boolean fieldToBoolean(Object obj) {
        if (obj == null) {
            return null;
        }
        String string = obj.toString();
        if (string.equalsIgnoreCase("true")) {
            return Boolean.TRUE;
        }
        if (string.equalsIgnoreCase("false")) {
            return Boolean.FALSE;
        }
        return null;
    }

    public static Double fieldToDouble(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            return Double.valueOf(Double.parseDouble(obj.toString()));
        } catch (Exception unused) {
            return null;
        }
    }

    public static Integer fieldToInteger(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(obj.toString()));
        } catch (Exception unused) {
            return null;
        }
    }

    public static Long fieldToLong(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            return Long.valueOf(Long.parseLong(obj.toString()));
        } catch (Exception unused) {
            return null;
        }
    }

    public static String fieldToString(Object obj) {
        if (obj == null) {
            return null;
        }
        String string = obj.toString();
        if (string.equals(Address.ADDRESS_NULL_PLACEHOLDER)) {
            return null;
        }
        return string;
    }

    public static ILogger getLogger() {
        return AdjustFactory.getLogger();
    }

    public static String[] jsonArrayToArray(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null) {
            return null;
        }
        String[] strArr = new String[jSONArray.length()];
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            strArr[i11] = jSONArray.get(i11).toString();
        }
        return strArr;
    }

    public static void sendDeeplinkToWebView(final WebView webView, final Uri uri) {
        if (webView != null) {
            webView.post(new Runnable() { // from class: com.adjust.sdk.webbridge.AdjustBridgeUtil.1
                @Override // java.lang.Runnable
                public void run() {
                    webView.loadUrl("javascript:adjust_deeplink('" + uri.toString() + "');");
                }
            });
        }
    }
}
