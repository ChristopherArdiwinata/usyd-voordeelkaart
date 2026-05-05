package org.json;

/* JADX INFO: loaded from: classes6.dex */
public class JSONML {
    private static Object parse(XMLTokener xMLTokener, boolean z11, JSONArray jSONArray, boolean z12, int i11) throws JSONException {
        return parse(xMLTokener, z11, jSONArray, z12 ? JSONMLParserConfiguration.KEEP_STRINGS : JSONMLParserConfiguration.ORIGINAL, i11);
    }

    public static JSONArray toJSONArray(String str) throws JSONException {
        return (JSONArray) parse(new XMLTokener(str), true, (JSONArray) null, JSONMLParserConfiguration.ORIGINAL, 0);
    }

    public static JSONObject toJSONObject(String str) throws JSONException {
        return (JSONObject) parse(new XMLTokener(str), false, (JSONArray) null, false, 0);
    }

    public static String toString(JSONArray jSONArray) throws JSONException {
        int i11;
        StringBuilder sb2 = new StringBuilder();
        String string = jSONArray.getString(0);
        XML.noSpace(string);
        String strEscape = XML.escape(string);
        sb2.append('<');
        sb2.append(strEscape);
        Object objOpt = jSONArray.opt(1);
        if (objOpt instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) objOpt;
            for (String str : jSONObject.keySet()) {
                Object objOpt2 = jSONObject.opt(str);
                XML.noSpace(str);
                if (objOpt2 != null) {
                    sb2.append(' ');
                    sb2.append(XML.escape(str));
                    sb2.append('=');
                    sb2.append('\"');
                    sb2.append(XML.escape(objOpt2.toString()));
                    sb2.append('\"');
                }
            }
            i11 = 2;
        } else {
            i11 = 1;
        }
        int length = jSONArray.length();
        if (i11 >= length) {
            sb2.append('/');
            sb2.append('>');
        } else {
            sb2.append('>');
            do {
                Object obj = jSONArray.get(i11);
                i11++;
                if (obj != null) {
                    if (obj instanceof String) {
                        sb2.append(XML.escape(obj.toString()));
                    } else if (obj instanceof JSONObject) {
                        sb2.append(toString((JSONObject) obj));
                    } else if (obj instanceof JSONArray) {
                        sb2.append(toString((JSONArray) obj));
                    } else {
                        sb2.append(obj.toString());
                    }
                }
            } while (i11 < length);
            sb2.append('<');
            sb2.append('/');
            sb2.append(strEscape);
            sb2.append('>');
        }
        return sb2.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x01a4, code lost:
    
        throw r9.syntaxError("Reserved attribute.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x01ad, code lost:
    
        r7 = r9.nextToken();
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x01b3, code lost:
    
        if ((r7 instanceof java.lang.String) == false) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x01b5, code lost:
    
        r7 = (java.lang.String) r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x01bb, code lost:
    
        if (r12.isKeepStrings() == false) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x01be, code lost:
    
        r7 = org.json.XML.stringToValue(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x01cd, code lost:
    
        throw r9.syntaxError("Missing value");
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0143 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0142 A[RETURN] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.Object parse(org.json.XMLTokener r9, boolean r10, org.json.JSONArray r11, org.json.JSONMLParserConfiguration r12, int r13) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 535
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.json.JSONML.parse(org.json.XMLTokener, boolean, org.json.JSONArray, org.json.JSONMLParserConfiguration, int):java.lang.Object");
    }

    public static JSONArray toJSONArray(String str, boolean z11) throws JSONException {
        return (JSONArray) parse(new XMLTokener(str), true, (JSONArray) null, z11, 0);
    }

    public static JSONObject toJSONObject(String str, boolean z11) throws JSONException {
        return (JSONObject) parse(new XMLTokener(str), false, (JSONArray) null, z11, 0);
    }

    public static JSONArray toJSONArray(String str, JSONMLParserConfiguration jSONMLParserConfiguration) throws JSONException {
        return (JSONArray) parse(new XMLTokener(str), true, (JSONArray) null, jSONMLParserConfiguration, 0);
    }

    public static JSONObject toJSONObject(String str, JSONMLParserConfiguration jSONMLParserConfiguration) throws JSONException {
        return (JSONObject) parse(new XMLTokener(str), false, (JSONArray) null, jSONMLParserConfiguration, 0);
    }

    public static JSONArray toJSONArray(XMLTokener xMLTokener, JSONMLParserConfiguration jSONMLParserConfiguration) throws JSONException {
        return (JSONArray) parse(xMLTokener, true, (JSONArray) null, jSONMLParserConfiguration, 0);
    }

    public static JSONObject toJSONObject(XMLTokener xMLTokener) throws JSONException {
        return (JSONObject) parse(xMLTokener, false, (JSONArray) null, false, 0);
    }

    public static JSONArray toJSONArray(XMLTokener xMLTokener, boolean z11) throws JSONException {
        return (JSONArray) parse(xMLTokener, true, (JSONArray) null, z11, 0);
    }

    public static JSONObject toJSONObject(XMLTokener xMLTokener, boolean z11) throws JSONException {
        return (JSONObject) parse(xMLTokener, false, (JSONArray) null, z11, 0);
    }

    public static JSONArray toJSONArray(XMLTokener xMLTokener) throws JSONException {
        return (JSONArray) parse(xMLTokener, true, (JSONArray) null, false, 0);
    }

    public static JSONObject toJSONObject(XMLTokener xMLTokener, JSONMLParserConfiguration jSONMLParserConfiguration) throws JSONException {
        return (JSONObject) parse(xMLTokener, false, (JSONArray) null, jSONMLParserConfiguration, 0);
    }

    public static String toString(JSONObject jSONObject) throws JSONException {
        StringBuilder sb2 = new StringBuilder();
        String strOptString = jSONObject.optString("tagName");
        if (strOptString == null) {
            return XML.escape(jSONObject.toString());
        }
        XML.noSpace(strOptString);
        String strEscape = XML.escape(strOptString);
        sb2.append('<');
        sb2.append(strEscape);
        for (String str : jSONObject.keySet()) {
            if (!"tagName".equals(str) && !"childNodes".equals(str)) {
                XML.noSpace(str);
                Object objOpt = jSONObject.opt(str);
                if (objOpt != null) {
                    sb2.append(' ');
                    sb2.append(XML.escape(str));
                    sb2.append('=');
                    sb2.append('\"');
                    sb2.append(XML.escape(objOpt.toString()));
                    sb2.append('\"');
                }
            }
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childNodes");
        if (jSONArrayOptJSONArray == null) {
            sb2.append('/');
            sb2.append('>');
        } else {
            sb2.append('>');
            int length = jSONArrayOptJSONArray.length();
            for (int i11 = 0; i11 < length; i11++) {
                Object obj = jSONArrayOptJSONArray.get(i11);
                if (obj != null) {
                    if (obj instanceof String) {
                        sb2.append(XML.escape(obj.toString()));
                    } else if (obj instanceof JSONObject) {
                        sb2.append(toString((JSONObject) obj));
                    } else if (obj instanceof JSONArray) {
                        sb2.append(toString((JSONArray) obj));
                    } else {
                        sb2.append(obj.toString());
                    }
                }
            }
            sb2.append('<');
            sb2.append('/');
            sb2.append(strEscape);
            sb2.append('>');
        }
        return sb2.toString();
    }
}
