package com.google.android.gms.internal.measurement;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zc implements Map.Entry, Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Comparable f15785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f15786b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ cd f15787c;

    zc(cd cdVar, Comparable comparable, Object obj) {
        Objects.requireNonNull(cdVar);
        this.f15787c = cdVar;
        this.f15785a = comparable;
        this.f15786b = obj;
    }

    private static final boolean b(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    public final Comparable a() {
        return this.f15785a;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f15785a.compareTo(((zc) obj).f15785a);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return b(this.f15785a, entry.getKey()) && b(this.f15786b, entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.f15785a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f15786b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f15785a;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f15786b;
        return iHashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f15787c.j();
        Object obj2 = this.f15786b;
        this.f15786b = obj;
        return obj2;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f15785a);
        String strValueOf2 = String.valueOf(this.f15786b);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 1 + strValueOf2.length());
        sb2.append(strValueOf);
        sb2.append("=");
        sb2.append(strValueOf2);
        return sb2.toString();
    }
}
