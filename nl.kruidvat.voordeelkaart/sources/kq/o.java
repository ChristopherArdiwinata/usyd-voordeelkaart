package kq;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public class o extends lq.a {

    @NonNull
    public static final Parcelable.Creator<o> CREATOR = new l0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f45416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f45417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f45418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f45419d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f45420e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f45421f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f45422g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f45423h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f45424i;

    public o(int i11, int i12, int i13, long j11, long j12, String str, String str2, int i14, int i15) {
        this.f45416a = i11;
        this.f45417b = i12;
        this.f45418c = i13;
        this.f45419d = j11;
        this.f45420e = j12;
        this.f45421f = str;
        this.f45422g = str2;
        this.f45423h = i14;
        this.f45424i = i15;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i11) {
        int i12 = this.f45416a;
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 1, i12);
        lq.b.n(parcel, 2, this.f45417b);
        lq.b.n(parcel, 3, this.f45418c);
        lq.b.r(parcel, 4, this.f45419d);
        lq.b.r(parcel, 5, this.f45420e);
        lq.b.u(parcel, 6, this.f45421f, false);
        lq.b.u(parcel, 7, this.f45422g, false);
        lq.b.n(parcel, 8, this.f45423h);
        lq.b.n(parcel, 9, this.f45424i);
        lq.b.b(parcel, iA);
    }
}
