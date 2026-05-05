package com.google.android.gms.internal.measurement;

import android.net.Uri;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class d9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Uri f15328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f15329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final String f15330c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f15331d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f15332e;

    private d9(String str, Uri uri, String str2, String str3, boolean z11, boolean z12, boolean z13, boolean z14, ct.g gVar) {
        this.f15328a = uri;
        this.f15329b = "";
        this.f15330c = "";
        this.f15331d = z11;
        this.f15332e = z13;
    }

    public final d9 a() {
        String str = this.f15329b;
        if (str.isEmpty()) {
            return new d9(null, this.f15328a, str, this.f15330c, true, false, this.f15332e, false, null);
        }
        throw new IllegalStateException("Cannot set GServices prefix and skip GServices");
    }

    public final d9 b() {
        return new d9(null, this.f15328a, this.f15329b, this.f15330c, this.f15331d, false, true, false, null);
    }

    public final j9 c(String str, long j11) {
        Long lValueOf = Long.valueOf(j11);
        int i11 = j9.f15455j;
        return new z8(this, str, lValueOf, true);
    }

    public final j9 d(String str, boolean z11) {
        Boolean boolValueOf = Boolean.valueOf(z11);
        int i11 = j9.f15455j;
        return new a9(this, str, boolValueOf, true);
    }

    public final j9 e(String str, double d11) {
        Double dValueOf = Double.valueOf(-3.0d);
        int i11 = j9.f15455j;
        return new b9(this, "measurement.test.double_flag", dValueOf, true);
    }

    public final j9 f(String str, String str2) {
        int i11 = j9.f15455j;
        return new c9(this, str, str2, true);
    }

    public d9(Uri uri) {
        this(null, uri, "", "", false, false, false, false, null);
    }
}
