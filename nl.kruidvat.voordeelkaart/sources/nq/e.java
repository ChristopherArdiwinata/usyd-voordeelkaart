package nq;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public class e extends lq.a {

    @NonNull
    public static final Parcelable.Creator<e> CREATOR = new j();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PendingIntent f55004a;

    public e(PendingIntent pendingIntent) {
        this.f55004a = pendingIntent;
    }

    public PendingIntent f() {
        return this.f55004a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.t(parcel, 1, f(), i11, false);
        lq.b.b(parcel, iA);
    }
}
