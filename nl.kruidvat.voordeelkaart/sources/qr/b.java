package qr;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends lq.a implements iq.f {
    public static final Parcelable.Creator<b> CREATOR = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f63594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f63595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Intent f63596c;

    public b() {
        this(2, 0, null);
    }

    @Override // iq.f
    public final Status a() {
        return this.f63595b == 0 ? Status.f15050f : Status.f15054j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int i12 = this.f63594a;
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 1, i12);
        lq.b.n(parcel, 2, this.f63595b);
        lq.b.t(parcel, 3, this.f63596c, i11, false);
        lq.b.b(parcel, iA);
    }

    b(int i11, int i12, Intent intent) {
        this.f63594a = i11;
        this.f63595b = i12;
        this.f63596c = intent;
    }
}
