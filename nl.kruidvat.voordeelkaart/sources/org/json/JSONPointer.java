package org.json;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class JSONPointer {
    private static final String ENCODING = "utf-8";
    private final List<String> refTokens;

    public JSONPointer(String str) {
        String strSubstring;
        if (str == null) {
            throw new NullPointerException("pointer cannot be null");
        }
        if (str.isEmpty() || str.equals("#")) {
            this.refTokens = Collections.EMPTY_LIST;
            return;
        }
        if (str.startsWith("#/")) {
            try {
                strSubstring = URLDecoder.decode(str.substring(2), ENCODING);
            } catch (UnsupportedEncodingException e11) {
                throw new RuntimeException(e11);
            }
        } else {
            if (!str.startsWith("/")) {
                throw new IllegalArgumentException("a JSON pointer should start with '/' or '#/'");
            }
            strSubstring = str.substring(1);
        }
        this.refTokens = new ArrayList();
        int i11 = -1;
        while (true) {
            int i12 = i11 + 1;
            int iIndexOf = strSubstring.indexOf(47, i12);
            if (i12 == iIndexOf || i12 == strSubstring.length()) {
                this.refTokens.add("");
            } else if (iIndexOf >= 0) {
                this.refTokens.add(unescape(strSubstring.substring(i12, iIndexOf)));
            } else {
                this.refTokens.add(unescape(strSubstring.substring(i12)));
            }
            if (iIndexOf < 0) {
                return;
            } else {
                i11 = iIndexOf;
            }
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    private static String escape(String str) {
        return str.replace("~", "~0").replace("/", "~1");
    }

    private static Object readByIndexToken(Object obj, String str) throws JSONPointerException {
        try {
            int i11 = Integer.parseInt(str);
            JSONArray jSONArray = (JSONArray) obj;
            if (i11 >= jSONArray.length()) {
                throw new JSONPointerException(String.format("index %s is out of bounds - the array has %d elements", str, Integer.valueOf(jSONArray.length())));
            }
            try {
                return jSONArray.get(i11);
            } catch (JSONException e11) {
                throw new JSONPointerException("Error reading value at index position " + i11, e11);
            }
        } catch (NumberFormatException e12) {
            throw new JSONPointerException(String.format("%s is not an array index", str), e12);
        }
    }

    private static String unescape(String str) {
        return str.replace("~1", "/").replace("~0", "~");
    }

    public Object queryFrom(Object obj) throws JSONPointerException {
        if (this.refTokens.isEmpty()) {
            return obj;
        }
        for (String str : this.refTokens) {
            if (obj instanceof JSONObject) {
                obj = ((JSONObject) obj).opt(unescape(str));
            } else {
                if (!(obj instanceof JSONArray)) {
                    throw new JSONPointerException(String.format("value [%s] is not an array or object therefore its key %s cannot be resolved", obj, str));
                }
                obj = readByIndexToken(obj, str);
            }
        }
        return obj;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("");
        for (String str : this.refTokens) {
            sb2.append('/');
            sb2.append(escape(str));
        }
        return sb2.toString();
    }

    public String toURIFragment() {
        try {
            StringBuilder sb2 = new StringBuilder("#");
            for (String str : this.refTokens) {
                sb2.append('/');
                sb2.append(URLEncoder.encode(str, ENCODING));
            }
            return sb2.toString();
        } catch (UnsupportedEncodingException e11) {
            throw new RuntimeException(e11);
        }
    }

    public static class Builder {
        private final List<String> refTokens = new ArrayList();

        public Builder append(String str) {
            if (str == null) {
                throw new NullPointerException("token cannot be null");
            }
            this.refTokens.add(str);
            return this;
        }

        public JSONPointer build() {
            return new JSONPointer(this.refTokens);
        }

        public Builder append(int i11) {
            this.refTokens.add(String.valueOf(i11));
            return this;
        }
    }

    public JSONPointer(List<String> list) {
        this.refTokens = new ArrayList(list);
    }
}
