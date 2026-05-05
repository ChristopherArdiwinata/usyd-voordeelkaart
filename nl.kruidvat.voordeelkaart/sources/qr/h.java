package qr;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends lq.a implements iq.f {
    public static final Parcelable.Creator<h> CREATOR = new i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f63597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f63598b;

    public h(List list, String str) {
        this.f63597a = list;
        this.f63598b = str;
    }

    @Override // iq.f
    public final Status a() {
        return this.f63598b != null ? Status.f15050f : Status.f15054j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        List list = this.f63597a;
        int iA = lq.b.a(parcel);
        lq.b.w(parcel, 1, list, false);
        lq.b.u(parcel, 2, this.f63598b, false);
        lq.b.b(parcel, iA);
    }
}
