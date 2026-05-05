package gr;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends lq.a {
    public static final Parcelable.Creator<g> CREATOR = new h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final byte[] f32965a;

    g() {
        this.f32965a = new byte[0];
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        byte[] bArr = this.f32965a;
        int iA = lq.b.a(parcel);
        lq.b.g(parcel, 2, bArr, false);
        lq.b.b(parcel, iA);
    }

    public g(byte[] bArr) {
        this.f32965a = bArr;
    }
}
