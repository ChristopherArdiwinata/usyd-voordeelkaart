package yq;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class j0 extends lq.a {
    public static final Parcelable.Creator<j0> CREATOR = new k0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f91116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h0 f91117b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final hr.z f91118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final hr.w f91119d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final PendingIntent f91120e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d1 f91121f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f91122g;

    j0(int i11, h0 h0Var, IBinder iBinder, IBinder iBinder2, PendingIntent pendingIntent, IBinder iBinder3, String str) {
        this.f91116a = i11;
        this.f91117b = h0Var;
        d1 b1Var = null;
        this.f91118c = iBinder != null ? hr.y.A(iBinder) : null;
        this.f91120e = pendingIntent;
        this.f91119d = iBinder2 != null ? hr.v.A(iBinder2) : null;
        if (iBinder3 != null) {
            IInterface iInterfaceQueryLocalInterface = iBinder3.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            b1Var = iInterfaceQueryLocalInterface instanceof d1 ? (d1) iInterfaceQueryLocalInterface : new b1(iBinder3);
        }
        this.f91121f = b1Var;
        this.f91122g = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int i12 = this.f91116a;
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 1, i12);
        lq.b.t(parcel, 2, this.f91117b, i11, false);
        hr.z zVar = this.f91118c;
        lq.b.m(parcel, 3, zVar == null ? null : zVar.asBinder(), false);
        lq.b.t(parcel, 4, this.f91120e, i11, false);
        hr.w wVar = this.f91119d;
        lq.b.m(parcel, 5, wVar == null ? null : wVar.asBinder(), false);
        d1 d1Var = this.f91121f;
        lq.b.m(parcel, 6, d1Var != null ? d1Var.asBinder() : null, false);
        lq.b.u(parcel, 8, this.f91122g, false);
        lq.b.b(parcel, iA);
    }
}
