package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class e0 extends lq.a implements Iterable<String> {
    public static final Parcelable.Creator<e0> CREATOR = new f0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bundle f16114a;

    e0(Bundle bundle) {
        this.f16114a = bundle;
    }

    public final Bundle A() {
        return new Bundle(this.f16114a);
    }

    final /* synthetic */ Bundle C() {
        return this.f16114a;
    }

    final Object f(String str) {
        return this.f16114a.get(str);
    }

    final Long g(String str) {
        return Long.valueOf(this.f16114a.getLong(str));
    }

    final Double i(String str) {
        return Double.valueOf(this.f16114a.getDouble("value"));
    }

    @Override // java.lang.Iterable
    public final Iterator<String> iterator() {
        return new d0(this);
    }

    public final String toString() {
        return this.f16114a.toString();
    }

    final String w(String str) {
        return this.f16114a.getString(str);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.e(parcel, 2, A(), false);
        lq.b.b(parcel, iA);
    }

    public final int y() {
        return this.f16114a.size();
    }
}
