package mr;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends lq.a {
    public static final Parcelable.Creator<a> CREATOR = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f50003a;

    public a(Bundle bundle) {
        this.f50003a = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        Bundle bundle = this.f50003a;
        int iA = lq.b.a(parcel);
        lq.b.e(parcel, 1, bundle, false);
        lq.b.b(parcel, iA);
    }
}
