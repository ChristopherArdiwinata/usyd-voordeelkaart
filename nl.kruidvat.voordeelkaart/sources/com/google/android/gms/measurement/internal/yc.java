package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class yc extends lq.a {
    public static final Parcelable.Creator<yc> CREATOR = new zc();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f16928a;

    yc(List list) {
        this.f16928a = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        List list = this.f16928a;
        int iA = lq.b.a(parcel);
        lq.b.y(parcel, 1, list, false);
        lq.b.b(parcel, iA);
    }
}
