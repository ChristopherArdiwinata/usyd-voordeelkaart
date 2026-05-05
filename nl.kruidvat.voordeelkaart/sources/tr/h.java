package tr;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public class h extends lq.a {

    @NonNull
    public static final Parcelable.Creator<h> CREATOR = new v0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    PendingIntent f74105a;

    h() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.t(parcel, 1, this.f74105a, i11, false);
        lq.b.b(parcel, iA);
    }

    h(PendingIntent pendingIntent) {
        this.f74105a = pendingIntent;
    }
}
