package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class ud extends lq.a {
    public static final Parcelable.Creator<ud> CREATOR = new vd();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f16725b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f16726c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Long f16727d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f16728e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f16729f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Double f16730g;

    ud(int i11, String str, long j11, Long l11, Float f11, String str2, String str3, Double d11) {
        this.f16724a = i11;
        this.f16725b = str;
        this.f16726c = j11;
        this.f16727d = l11;
        this.f16730g = i11 == 1 ? f11 != null ? Double.valueOf(f11.doubleValue()) : null : d11;
        this.f16728e = str2;
        this.f16729f = str3;
    }

    public final Object f() {
        Long l11 = this.f16727d;
        if (l11 != null) {
            return l11;
        }
        Double d11 = this.f16730g;
        if (d11 != null) {
            return d11;
        }
        String str = this.f16728e;
        if (str != null) {
            return str;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        vd.a(this, parcel, i11);
    }

    ud(wd wdVar) {
        this(wdVar.f16856c, wdVar.f16857d, wdVar.f16858e, wdVar.f16855b);
    }

    ud(String str, long j11, Object obj, String str2) {
        kq.q.f(str);
        this.f16724a = 2;
        this.f16725b = str;
        this.f16726c = j11;
        this.f16729f = str2;
        if (obj == null) {
            this.f16727d = null;
            this.f16730g = null;
            this.f16728e = null;
            return;
        }
        if (obj instanceof Long) {
            this.f16727d = (Long) obj;
            this.f16730g = null;
            this.f16728e = null;
        } else if (obj instanceof String) {
            this.f16727d = null;
            this.f16730g = null;
            this.f16728e = (String) obj;
        } else {
            if (obj instanceof Double) {
                this.f16727d = null;
                this.f16730g = (Double) obj;
                this.f16728e = null;
                return;
            }
            throw new IllegalArgumentException("User attribute given of un-supported type");
        }
    }
}
