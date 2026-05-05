package com.adyen.checkout.core.internal.data.model;

import com.adyen.threeds2.R;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: JsonUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\u001a\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001d\u0010\t\u001a\u0004\u0018\u00010\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u001d\u0010\f\u001a\u0004\u0018\u00010\u000b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u000e\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a#\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0010*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a#\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0010*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0013\u0010\u0012\u001a\u0013\u0010\u0015\u001a\u00020\u0001*\u00020\u0014H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a)\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0017*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001f\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0017*\u00020\u0000H\u0002¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lorg/json/JSONObject;", "", "key", "e", "(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;", "", "a", "(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/Boolean;", "", "b", "(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/Integer;", "", "c", "(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/Long;", "j", "(Lorg/json/JSONObject;)Ljava/lang/String;", "", "g", "(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/util/List;", "f", "Lorg/json/JSONArray;", "i", "(Lorg/json/JSONArray;)Ljava/lang/String;", "", "d", "(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/util/Map;", "h", "(Lorg/json/JSONObject;)Ljava/util/Map;", "checkout-core_release"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {
    public static final Boolean a(JSONObject jSONObject, String key) {
        s.i(jSONObject, "<this>");
        s.i(key, "key");
        if (jSONObject.isNull(key)) {
            return null;
        }
        return Boolean.valueOf(jSONObject.getBoolean(key));
    }

    public static final Integer b(JSONObject jSONObject, String key) {
        s.i(jSONObject, "<this>");
        s.i(key, "key");
        if (jSONObject.isNull(key)) {
            return null;
        }
        return Integer.valueOf(jSONObject.getInt(key));
    }

    public static final Long c(JSONObject jSONObject, String key) {
        s.i(jSONObject, "<this>");
        s.i(key, "key");
        if (jSONObject.isNull(key)) {
            return null;
        }
        return Long.valueOf(jSONObject.getLong(key));
    }

    public static final Map<String, String> d(JSONObject jSONObject, String key) {
        s.i(jSONObject, "<this>");
        s.i(key, "key");
        if (jSONObject.isNull(key)) {
            return null;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject(key);
        s.h(jSONObject2, "getJSONObject(...)");
        return h(jSONObject2);
    }

    public static final String e(JSONObject jSONObject, String key) {
        s.i(jSONObject, "<this>");
        s.i(key, "key");
        if (jSONObject.isNull(key)) {
            return null;
        }
        return jSONObject.getString(key);
    }

    public static final List<Integer> f(JSONObject jSONObject, String key) {
        s.i(jSONObject, "<this>");
        s.i(key, "key");
        return uf.a.a(jSONObject.optJSONArray(key));
    }

    public static final List<String> g(JSONObject jSONObject, String key) {
        s.i(jSONObject, "<this>");
        s.i(key, "key");
        return uf.a.b(jSONObject.optJSONArray(key));
    }

    private static final Map<String, String> h(JSONObject jSONObject) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = jSONObject.get(next);
            if (obj instanceof String) {
                s.f(next);
                linkedHashMap.put(next, obj);
            }
        }
        return linkedHashMap;
    }

    public static final String i(JSONArray jSONArray) {
        s.i(jSONArray, "<this>");
        try {
            String string = jSONArray.toString(4);
            s.f(string);
            return string;
        } catch (JSONException unused) {
            return "PARSING_ERROR";
        }
    }

    public static final String j(JSONObject jSONObject) {
        s.i(jSONObject, "<this>");
        try {
            String string = jSONObject.toString(4);
            s.f(string);
            return string;
        } catch (JSONException unused) {
            return "PARSING_ERROR";
        }
    }
}
