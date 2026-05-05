package gr;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends lq.a {
    public static final Parcelable.Creator<k> CREATOR = new l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final PendingIntent f32967a;

    public k(PendingIntent pendingIntent) {
        this.f32967a = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.t(parcel, 1, this.f32967a, i11, false);
        lq.b.b(parcel, iA);
    }
}
