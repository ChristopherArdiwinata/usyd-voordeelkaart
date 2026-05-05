package yq;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class z0 extends lq.a implements iq.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Status f91152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final z0 f91151b = new z0(Status.f15050f);
    public static final Parcelable.Creator<z0> CREATOR = new a1();

    public z0(Status status) {
        this.f91152a = status;
    }

    @Override // iq.f
    public final Status a() {
        return this.f91152a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.t(parcel, 1, this.f91152a, i11, false);
        lq.b.b(parcel, iA);
    }
}
