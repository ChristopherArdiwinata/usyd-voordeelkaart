package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class dc extends LinkedHashMap {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final dc f15333b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f15334a;

    static {
        dc dcVar = new dc();
        f15333b = dcVar;
        dcVar.f15334a = false;
    }

    private dc() {
        this.f15334a = true;
    }

    public static dc b() {
        return f15333b;
    }

    private static int k(Object obj) {
        if (!(obj instanceof byte[])) {
            if (obj instanceof hb) {
                throw new UnsupportedOperationException();
            }
            return obj.hashCode();
        }
        byte[] bArr = (byte[]) obj;
        int length = bArr.length;
        int iC = nb.c(length, bArr, 0, length);
        if (iC == 0) {
            return 1;
        }
        return iC;
    }

    private final void l() {
        if (!this.f15334a) {
            throw new UnsupportedOperationException();
        }
    }

    public final void c(dc dcVar) {
        l();
        if (dcVar.isEmpty()) {
            return;
        }
        putAll(dcVar);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        l();
        super.clear();
    }

    public final dc d() {
        return isEmpty() ? new dc() : new dc(this);
    }

    public final void e() {
        this.f15334a = false;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return isEmpty() ? Collections.EMPTY_SET : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (this == map) {
            return true;
        }
        if (size() != map.size()) {
            return false;
        }
        Iterator it = entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!map.containsKey(entry.getKey())) {
                return false;
            }
            Object value = entry.getValue();
            Object obj2 = map.get(entry.getKey());
            if (!(((value instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) value, (byte[]) obj2) : value.equals(obj2))) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        Iterator it = entrySet().iterator();
        int iK = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            iK += k(entry.getValue()) ^ k(entry.getKey());
        }
        return iK;
    }

    public final boolean j() {
        return this.f15334a;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        l();
        byte[] bArr = nb.f15561b;
        obj.getClass();
        obj2.getClass();
        return super.put(obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        l();
        for (Object obj : map.keySet()) {
            byte[] bArr = nb.f15561b;
            obj.getClass();
            map.get(obj).getClass();
        }
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        l();
        return super.remove(obj);
    }

    private dc(Map map) {
        super(map);
        this.f15334a = true;
    }
}
