package tr;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class e0 extends lq.a {
    public static final Parcelable.Creator<e0> CREATOR = new f0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f74077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f74078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f74079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f74080d;

    public e0(String str, String str2, int i11, int i12) {
        this.f74077a = str;
        this.f74078b = str2;
        this.f74079c = i11;
        this.f74080d = i12;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        String str = this.f74077a;
        int iA = lq.b.a(parcel);
        lq.b.u(parcel, 2, str, false);
        lq.b.u(parcel, 3, this.f74078b, false);
        lq.b.n(parcel, 4, this.f74079c);
        lq.b.n(parcel, 5, this.f74080d);
        lq.b.b(parcel, iA);
    }
}
