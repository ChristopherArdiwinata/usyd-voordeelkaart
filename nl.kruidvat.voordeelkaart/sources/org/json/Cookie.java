package org.json;

import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public class Cookie {
    public static String escape(String str) {
        String strTrim = str.trim();
        int length = strTrim.length();
        StringBuilder sb2 = new StringBuilder(length);
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = strTrim.charAt(i11);
            if (cCharAt < ' ' || cCharAt == '+' || cCharAt == '%' || cCharAt == '=' || cCharAt == ';') {
                sb2.append('%');
                sb2.append(Character.forDigit((char) ((cCharAt >>> 4) & 15), 16));
                sb2.append(Character.forDigit((char) (cCharAt & 15), 16));
            } else {
                sb2.append(cCharAt);
            }
        }
        return sb2.toString();
    }

    public static JSONObject toJSONObject(String str) {
        Object objTrim;
        JSONObject jSONObject = new JSONObject();
        JSONTokener jSONTokener = new JSONTokener(str);
        String strUnescape = unescape(jSONTokener.nextTo('=').trim());
        if ("".equals(strUnescape)) {
            throw new JSONException("Cookies must have a 'name'");
        }
        jSONObject.put("name", strUnescape);
        jSONTokener.next('=');
        jSONObject.put("value", unescape(jSONTokener.nextTo(';')).trim());
        jSONTokener.next();
        while (jSONTokener.more()) {
            String lowerCase = unescape(jSONTokener.nextTo("=;")).trim().toLowerCase(Locale.ROOT);
            if ("name".equalsIgnoreCase(lowerCase)) {
                throw new JSONException("Illegal attribute name: 'name'");
            }
            if ("value".equalsIgnoreCase(lowerCase)) {
                throw new JSONException("Illegal attribute name: 'value'");
            }
            if (jSONTokener.next() != '=') {
                objTrim = Boolean.TRUE;
            } else {
                objTrim = unescape(jSONTokener.nextTo(';')).trim();
                jSONTokener.next();
            }
            if (!"".equals(lowerCase) && !"".equals(objTrim)) {
                jSONObject.put(lowerCase, objTrim);
            }
        }
        return jSONObject;
    }

    public static String toString(JSONObject jSONObject) throws JSONException {
        StringBuilder sb2 = new StringBuilder();
        String strTrim = null;
        String strTrim2 = null;
        for (String str : jSONObject.keySet()) {
            if ("name".equalsIgnoreCase(str)) {
                strTrim = jSONObject.getString(str).trim();
            }
            if ("value".equalsIgnoreCase(str)) {
                strTrim2 = jSONObject.getString(str).trim();
            }
            if (strTrim != null && strTrim2 != null) {
                break;
            }
        }
        if (strTrim == null || "".equals(strTrim.trim())) {
            throw new JSONException("Cookie does not have a name");
        }
        if (strTrim2 == null) {
            strTrim2 = "";
        }
        sb2.append(escape(strTrim));
        sb2.append("=");
        sb2.append(escape(strTrim2));
        for (String str2 : jSONObject.keySet()) {
            if (!"name".equalsIgnoreCase(str2) && !"value".equalsIgnoreCase(str2)) {
                Object objOpt = jSONObject.opt(str2);
                if (!(objOpt instanceof Boolean)) {
                    sb2.append(';');
                    sb2.append(escape(str2));
                    sb2.append('=');
                    sb2.append(escape(objOpt.toString()));
                } else if (Boolean.TRUE.equals(objOpt)) {
                    sb2.append(';');
                    sb2.append(escape(str2));
                }
            }
        }
        return sb2.toString();
    }

    public static String unescape(String str) {
        int i11;
        int length = str.length();
        StringBuilder sb2 = new StringBuilder(length);
        int i12 = 0;
        while (i12 < length) {
            char cCharAt = str.charAt(i12);
            if (cCharAt == '+') {
                cCharAt = ' ';
            } else if (cCharAt == '%' && (i11 = i12 + 2) < length) {
                int iDehexchar = JSONTokener.dehexchar(str.charAt(i12 + 1));
                int iDehexchar2 = JSONTokener.dehexchar(str.charAt(i11));
                if (iDehexchar >= 0 && iDehexchar2 >= 0) {
                    cCharAt = (char) ((iDehexchar * 16) + iDehexchar2);
                    i12 = i11;
                }
            }
            sb2.append(cCharAt);
            i12++;
        }
        return sb2.toString();
    }
}
