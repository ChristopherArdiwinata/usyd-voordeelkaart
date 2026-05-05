package br;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends lq.a {
    public static final Parcelable.Creator<i> CREATOR = new j();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10820b;

    public i() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f10819a == iVar.f10819a && kq.p.a(Boolean.valueOf(this.f10820b), Boolean.valueOf(iVar.f10820b));
    }

    public final int hashCode() {
        return kq.p.b(Integer.valueOf(this.f10819a), Boolean.valueOf(this.f10820b));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 2, this.f10819a);
        lq.b.c(parcel, 3, this.f10820b);
        lq.b.b(parcel, iA);
    }

    public i(int i11, boolean z11) {
        this.f10819a = i11;
        this.f10820b = z11;
    }
}
