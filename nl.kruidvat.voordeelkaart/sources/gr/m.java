package gr;

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends lq.a {
    public static final Parcelable.Creator<m> CREATOR = new n();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String[] f32968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int[] f32969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    RemoteViews f32970c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    byte[] f32971d;

    private m() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.v(parcel, 1, this.f32968a, false);
        lq.b.o(parcel, 2, this.f32969b, false);
        lq.b.t(parcel, 3, this.f32970c, i11, false);
        lq.b.g(parcel, 4, this.f32971d, false);
        lq.b.b(parcel, iA);
    }

    public m(String[] strArr, int[] iArr, RemoteViews remoteViews, byte[] bArr) {
        this.f32968a = strArr;
        this.f32969b = iArr;
        this.f32970c = remoteViews;
        this.f32971d = bArr;
    }
}
