package yq;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class f0 extends lq.a {
    public static final Parcelable.Creator<f0> CREATOR = new g0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f91101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final IBinder f91102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final IBinder f91103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final PendingIntent f91104d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f91105e;

    f0(int i11, IBinder iBinder, IBinder iBinder2, PendingIntent pendingIntent, String str) {
        this.f91101a = i11;
        this.f91102b = iBinder;
        this.f91103c = iBinder2;
        this.f91104d = pendingIntent;
        this.f91105e = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.os.IBinder] */
    /* JADX WARN: Type inference failed for: r7v0, types: [android.os.IBinder, hr.z] */
    public static f0 f(IInterface iInterface, hr.z zVar, String str) {
        if (iInterface == null) {
            iInterface = null;
        }
        return new f0(1, iInterface, zVar, null, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static f0 g(h1 h1Var) {
        return new f0(4, null, h1Var, null, null);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int i12 = this.f91101a;
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 1, i12);
        lq.b.m(parcel, 2, this.f91102b, false);
        lq.b.m(parcel, 3, this.f91103c, false);
        lq.b.t(parcel, 4, this.f91104d, i11, false);
        lq.b.u(parcel, 6, this.f91105e, false);
        lq.b.b(parcel, iA);
    }
}
