package gr;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends lq.a {
    public static final Parcelable.Creator<i> CREATOR = new j();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final byte[] f32966a;

    public i(byte[] bArr) {
        this.f32966a = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        byte[] bArr = this.f32966a;
        int iA = lq.b.a(parcel);
        lq.b.g(parcel, 1, bArr, false);
        lq.b.b(parcel, iA);
    }
}
