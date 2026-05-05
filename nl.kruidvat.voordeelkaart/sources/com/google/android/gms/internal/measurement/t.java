package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class t implements Iterable, p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f15665a;

    public t(String str) {
        if (str == null) {
            throw new IllegalArgumentException("StringValue cannot be null.");
        }
        this.f15665a = str;
    }

    final /* synthetic */ String a() {
        return this.f15665a;
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final String e() {
        return this.f15665a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof t) {
            return this.f15665a.equals(((t) obj).f15665a);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final Boolean f() {
        return Boolean.valueOf(!this.f15665a.isEmpty());
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final Double g() {
        String str = this.f15665a;
        if (str.isEmpty()) {
            return Double.valueOf(0.0d);
        }
        try {
            return Double.valueOf(str);
        } catch (NumberFormatException unused) {
            return Double.valueOf(Double.NaN);
        }
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final Iterator h() {
        return new r(this);
    }

    public final int hashCode() {
        return this.f15665a.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new s(this);
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final p l() {
        return new t(this.f15665a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02d8 A[PHI: r10
      0x02d8: PHI (r10v6 boolean) = (r10v12 boolean), (r10v13 boolean), (r10v16 boolean) binds: [B:100:0x02c4, B:101:0x02c6, B:103:0x02d6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02e2 A[LOOP:0: B:108:0x02e0->B:109:0x02e2, LOOP_END] */
    @Override // com.google.android.gms.internal.measurement.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.internal.measurement.p m(java.lang.String r26, com.google.android.gms.internal.measurement.t4 r27, java.util.List r28) {
        /*
            Method dump skipped, instruction units count: 1608
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.t.m(java.lang.String, com.google.android.gms.internal.measurement.t4, java.util.List):com.google.android.gms.internal.measurement.p");
    }

    public final String toString() {
        String str = this.f15665a;
        StringBuilder sb2 = new StringBuilder(str.length() + 2);
        sb2.append("\"");
        sb2.append(str);
        sb2.append("\"");
        return sb2.toString();
    }
}
