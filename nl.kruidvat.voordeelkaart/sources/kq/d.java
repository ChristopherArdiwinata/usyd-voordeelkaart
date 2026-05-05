package kq;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public class d extends lq.a {

    @NonNull
    public static final Parcelable.Creator<d> CREATOR = new y();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f45319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f45320b;

    public d(int i11, String str) {
        this.f45319a = i11;
        this.f45320b = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return dVar.f45319a == this.f45319a && p.a(dVar.f45320b, this.f45320b);
    }

    public final int hashCode() {
        return this.f45319a;
    }

    @NonNull
    public final String toString() {
        int i11 = this.f45319a;
        int length = String.valueOf(i11).length();
        String str = this.f45320b;
        StringBuilder sb2 = new StringBuilder(length + 1 + String.valueOf(str).length());
        sb2.append(i11);
        sb2.append(":");
        sb2.append(str);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i11) {
        int i12 = this.f45319a;
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 1, i12);
        lq.b.u(parcel, 2, this.f45320b, false);
        lq.b.b(parcel, iA);
    }
}
