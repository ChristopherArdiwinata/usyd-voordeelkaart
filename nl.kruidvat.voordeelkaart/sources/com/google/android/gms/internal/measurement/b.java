package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final dt.m f15225d = dt.m.q("_syn", "_err", "_el");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f15226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f15227b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f15228c;

    public b(String str, long j11, Map map) {
        this.f15226a = str;
        this.f15227b = j11;
        HashMap map2 = new HashMap();
        this.f15228c = map2;
        if (map != null) {
            map2.putAll(map);
        }
    }

    public static Object h(String str, Object obj, Object obj2) {
        if (f15225d.contains(str) && (obj2 instanceof Double)) {
            return Long.valueOf(Math.round(((Double) obj2).doubleValue()));
        }
        if (str.startsWith("_")) {
            if (!(obj instanceof String) && obj != null) {
                return obj;
            }
        } else if (!(obj instanceof Double)) {
            if (obj instanceof Long) {
                return Long.valueOf(Math.round(((Double) obj2).doubleValue()));
            }
            if (obj instanceof String) {
                return obj2.toString();
            }
        }
        return obj2;
    }

    public final long a() {
        return this.f15227b;
    }

    public final String b() {
        return this.f15226a;
    }

    public final void c(String str) {
        this.f15226a = str;
    }

    public final void d(String str, Object obj) {
        if (obj == null) {
            this.f15228c.remove(str);
        } else {
            Map map = this.f15228c;
            map.put(str, h(str, map.get(str), obj));
        }
    }

    public final Object e(String str) {
        Map map = this.f15228c;
        if (map.containsKey(str)) {
            return map.get(str);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f15227b == bVar.f15227b && this.f15226a.equals(bVar.f15226a)) {
            return this.f15228c.equals(bVar.f15228c);
        }
        return false;
    }

    public final Map f() {
        return this.f15228c;
    }

    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final b clone() {
        return new b(this.f15226a, this.f15227b, new HashMap(this.f15228c));
    }

    public final int hashCode() {
        int iHashCode = this.f15226a.hashCode() * 31;
        long j11 = this.f15227b;
        return ((iHashCode + ((int) (j11 ^ (j11 >>> 32)))) * 31) + this.f15228c.hashCode();
    }

    public final String toString() {
        String str = this.f15226a;
        String string = this.f15228c.toString();
        int length = String.valueOf(str).length();
        long j11 = this.f15227b;
        StringBuilder sb2 = new StringBuilder(length + 25 + String.valueOf(j11).length() + 9 + string.length() + 1);
        sb2.append("Event{name='");
        sb2.append(str);
        sb2.append("', timestamp=");
        sb2.append(j11);
        sb2.append(", params=");
        sb2.append(string);
        sb2.append("}");
        return sb2.toString();
    }
}
