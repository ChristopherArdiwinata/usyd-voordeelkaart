package org.json;

import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public class HTTP {
    public static final String CRLF = "\r\n";

    public static JSONObject toJSONObject(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        HTTPTokener hTTPTokener = new HTTPTokener(str);
        String strNextToken = hTTPTokener.nextToken();
        if (strNextToken.toUpperCase(Locale.ROOT).startsWith("HTTP")) {
            jSONObject.put("HTTP-Version", strNextToken);
            jSONObject.put("Status-Code", hTTPTokener.nextToken());
            jSONObject.put("Reason-Phrase", hTTPTokener.nextTo((char) 0));
            hTTPTokener.next();
        } else {
            jSONObject.put("Method", strNextToken);
            jSONObject.put("Request-URI", hTTPTokener.nextToken());
            jSONObject.put("HTTP-Version", hTTPTokener.nextToken());
        }
        while (hTTPTokener.more()) {
            String strNextTo = hTTPTokener.nextTo(':');
            hTTPTokener.next(':');
            jSONObject.put(strNextTo, hTTPTokener.nextTo((char) 0));
            hTTPTokener.next();
        }
        return jSONObject;
    }

    public static String toString(JSONObject jSONObject) throws JSONException {
        StringBuilder sb2 = new StringBuilder();
        if (jSONObject.has("Status-Code") && jSONObject.has("Reason-Phrase")) {
            sb2.append(jSONObject.getString("HTTP-Version"));
            sb2.append(' ');
            sb2.append(jSONObject.getString("Status-Code"));
            sb2.append(' ');
            sb2.append(jSONObject.getString("Reason-Phrase"));
        } else {
            if (!jSONObject.has("Method") || !jSONObject.has("Request-URI")) {
                throw new JSONException("Not enough material for an HTTP header.");
            }
            sb2.append(jSONObject.getString("Method"));
            sb2.append(' ');
            sb2.append('\"');
            sb2.append(jSONObject.getString("Request-URI"));
            sb2.append('\"');
            sb2.append(' ');
            sb2.append(jSONObject.getString("HTTP-Version"));
        }
        sb2.append(CRLF);
        for (String str : jSONObject.keySet()) {
            String strOptString = jSONObject.optString(str);
            if (!"HTTP-Version".equals(str) && !"Status-Code".equals(str) && !"Reason-Phrase".equals(str) && !"Method".equals(str) && !"Request-URI".equals(str) && !JSONObject.NULL.equals(strOptString)) {
                sb2.append(str);
                sb2.append(": ");
                sb2.append(jSONObject.optString(str));
                sb2.append(CRLF);
            }
        }
        sb2.append(CRLF);
        return sb2.toString();
    }
}
