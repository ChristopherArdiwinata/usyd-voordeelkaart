package org.json;

import com.adyen.checkout.components.core.Address;
import java.io.IOException;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class JSONWriter {
    private static final int maxdepth = 200;
    private boolean comma = false;
    protected char mode = 'i';
    private final JSONObject[] stack = new JSONObject[maxdepth];
    private int top = 0;
    protected Appendable writer;

    public JSONWriter(Appendable appendable) {
        this.writer = appendable;
    }

    private JSONWriter append(String str) throws JSONException {
        if (str == null) {
            throw new JSONException("Null pointer");
        }
        char c11 = this.mode;
        if (c11 != 'o' && c11 != 'a') {
            throw new JSONException("Value out of sequence.");
        }
        try {
            if (this.comma && c11 == 'a') {
                this.writer.append(',');
            }
            this.writer.append(str);
            if (this.mode == 'o') {
                this.mode = 'k';
            }
            this.comma = true;
            return this;
        } catch (IOException e11) {
            throw new JSONException(e11);
        }
    }

    private JSONWriter end(char c11, char c12) throws JSONException {
        if (this.mode != c11) {
            throw new JSONException(c11 == 'a' ? "Misplaced endArray." : "Misplaced endObject.");
        }
        pop(c11);
        try {
            this.writer.append(c12);
            this.comma = true;
            return this;
        } catch (IOException e11) {
            throw new JSONException(e11);
        }
    }

    private void pop(char c11) throws JSONException {
        int i11 = this.top;
        if (i11 <= 0) {
            throw new JSONException("Nesting error.");
        }
        JSONObject[] jSONObjectArr = this.stack;
        char c12 = 'k';
        if ((jSONObjectArr[i11 + (-1)] == null ? 'a' : 'k') != c11) {
            throw new JSONException("Nesting error.");
        }
        int i12 = i11 - 1;
        this.top = i12;
        if (i12 == 0) {
            c12 = 'd';
        } else if (jSONObjectArr[i11 - 2] == null) {
            c12 = 'a';
        }
        this.mode = c12;
    }

    private void push(JSONObject jSONObject) throws JSONException {
        int i11 = this.top;
        if (i11 >= maxdepth) {
            throw new JSONException("Nesting too deep.");
        }
        this.stack[i11] = jSONObject;
        this.mode = jSONObject == null ? 'a' : 'k';
        this.top = i11 + 1;
    }

    public static String valueToString(Object obj) throws JSONException {
        if (obj == null || obj.equals(null)) {
            return Address.ADDRESS_NULL_PLACEHOLDER;
        }
        if (!(obj instanceof JSONString)) {
            if (!(obj instanceof Number)) {
                return ((obj instanceof Boolean) || (obj instanceof JSONObject) || (obj instanceof JSONArray)) ? obj.toString() : obj instanceof Map ? new JSONObject((Map<?, ?>) obj).toString() : obj instanceof Collection ? new JSONArray((Collection<?>) obj).toString() : obj.getClass().isArray() ? new JSONArray(obj).toString() : obj instanceof Enum ? JSONObject.quote(((Enum) obj).name()) : JSONObject.quote(obj.toString());
            }
            String strNumberToString = JSONObject.numberToString((Number) obj);
            return JSONObject.NUMBER_PATTERN.matcher(strNumberToString).matches() ? strNumberToString : JSONObject.quote(strNumberToString);
        }
        try {
            String jSONString = ((JSONString) obj).toJSONString();
            if (jSONString != null) {
                return jSONString;
            }
            throw new JSONException("Bad value from toJSONString: " + jSONString);
        } catch (Exception e11) {
            throw new JSONException(e11);
        }
    }

    public JSONWriter array() throws JSONException {
        char c11 = this.mode;
        if (c11 != 'i' && c11 != 'o' && c11 != 'a') {
            throw new JSONException("Misplaced array.");
        }
        push(null);
        append("[");
        this.comma = false;
        return this;
    }

    public JSONWriter endArray() throws JSONException {
        return end('a', ']');
    }

    public JSONWriter endObject() throws JSONException {
        return end('k', '}');
    }

    public JSONWriter key(String str) throws JSONException {
        if (str == null) {
            throw new JSONException("Null key.");
        }
        if (this.mode != 'k') {
            throw new JSONException("Misplaced key.");
        }
        try {
            JSONObject jSONObject = this.stack[this.top - 1];
            if (jSONObject.has(str)) {
                throw new JSONException("Duplicate key \"" + str + "\"");
            }
            jSONObject.put(str, true);
            if (this.comma) {
                this.writer.append(',');
            }
            this.writer.append(JSONObject.quote(str));
            this.writer.append(':');
            this.comma = false;
            this.mode = 'o';
            return this;
        } catch (IOException e11) {
            throw new JSONException(e11);
        }
    }

    public JSONWriter object() throws JSONException {
        if (this.mode == 'i') {
            this.mode = 'o';
        }
        char c11 = this.mode;
        if (c11 != 'o' && c11 != 'a') {
            throw new JSONException("Misplaced object.");
        }
        append("{");
        push(new JSONObject());
        this.comma = false;
        return this;
    }

    public JSONWriter value(boolean z11) throws JSONException {
        return append(z11 ? "true" : "false");
    }

    public JSONWriter value(double d11) throws JSONException {
        return value(Double.valueOf(d11));
    }

    public JSONWriter value(long j11) throws JSONException {
        return append(Long.toString(j11));
    }

    public JSONWriter value(Object obj) throws JSONException {
        return append(valueToString(obj));
    }
}
