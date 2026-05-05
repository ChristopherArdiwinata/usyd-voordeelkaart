package uu;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: KeysMap.java */
/* JADX INFO: loaded from: classes4.dex */
class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, String> f76506a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f76507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f76508c;

    public e(int i11, int i12) {
        this.f76507b = i11;
        this.f76508c = i12;
    }

    private String b(String str) {
        if (str != null) {
            return c(str, this.f76508c);
        }
        throw new IllegalArgumentException("Custom attribute key must not be null.");
    }

    public static String c(String str, int i11) {
        if (str == null) {
            return str;
        }
        String strTrim = str.trim();
        return strTrim.length() > i11 ? strTrim.substring(0, i11) : strTrim;
    }

    @NonNull
    public synchronized Map<String, String> a() {
        return Collections.unmodifiableMap(new HashMap(this.f76506a));
    }

    public synchronized boolean d(String str, String str2) {
        String strB = b(str);
        if (this.f76506a.size() >= this.f76507b && !this.f76506a.containsKey(strB)) {
            pu.g.f().k("Ignored entry \"" + str + "\" when adding custom keys. Maximum allowable: " + this.f76507b);
            return false;
        }
        String strC = c(str2, this.f76508c);
        if (su.i.z(this.f76506a.get(strB), strC)) {
            return false;
        }
        Map<String, String> map = this.f76506a;
        if (str2 == null) {
            strC = "";
        }
        map.put(strB, strC);
        return true;
    }

    public synchronized void e(Map<String, String> map) {
        try {
            int i11 = 0;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String strB = b(entry.getKey());
                if (this.f76506a.size() < this.f76507b || this.f76506a.containsKey(strB)) {
                    String value = entry.getValue();
                    this.f76506a.put(strB, value == null ? "" : c(value, this.f76508c));
                } else {
                    i11++;
                }
            }
            if (i11 > 0) {
                pu.g.f().k("Ignored " + i11 + " entries when adding custom keys. Maximum allowable: " + this.f76507b);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
