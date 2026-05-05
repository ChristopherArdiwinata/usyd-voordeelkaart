package dr;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import nr.b2;
import nr.d2;
import nr.f0;
import nr.f2;
import nr.g1;
import nr.h2;
import nr.i1;
import nr.n0;
import nr.o;
import nr.q;
import nr.u;
import nr.v1;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class g extends d implements h {
    public g() {
        super("com.google.android.gms.pay.internal.IPayServiceCallbacks");
    }

    @Override // dr.d
    protected final boolean w(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
        switch (i11) {
            case 2:
                Status status = (Status) e.a(parcel, Status.CREATOR);
                e.b(parcel);
                o1(status);
                return true;
            case 3:
                Status status2 = (Status) e.a(parcel, Status.CREATOR);
                nr.g gVar = (nr.g) e.a(parcel, nr.g.CREATOR);
                e.b(parcel);
                N1(status2, gVar);
                return true;
            case 4:
                Status status3 = (Status) e.a(parcel, Status.CREATOR);
                PendingIntent pendingIntent = (PendingIntent) e.a(parcel, PendingIntent.CREATOR);
                e.b(parcel);
                D0(status3, pendingIntent);
                return true;
            case 5:
                Status status4 = (Status) e.a(parcel, Status.CREATOR);
                n0 n0Var = (n0) e.a(parcel, n0.CREATOR);
                e.b(parcel);
                U2(status4, n0Var);
                return true;
            case 6:
                v1 v1Var = (v1) e.a(parcel, v1.CREATOR);
                e.b(parcel);
                h0(v1Var);
                return true;
            case 7:
                Status status5 = (Status) e.a(parcel, Status.CREATOR);
                nr.k kVar = (nr.k) e.a(parcel, nr.k.CREATOR);
                e.b(parcel);
                d1(status5, kVar);
                return true;
            case 8:
                Status status6 = (Status) e.a(parcel, Status.CREATOR);
                boolean z11 = parcel.readInt() != 0;
                e.b(parcel);
                f1(status6, z11);
                return true;
            case 9:
                Status status7 = (Status) e.a(parcel, Status.CREATOR);
                nr.m mVar = (nr.m) e.a(parcel, nr.m.CREATOR);
                e.b(parcel);
                P1(status7, mVar);
                return true;
            case 10:
                f0 f0Var = (f0) e.a(parcel, f0.CREATOR);
                e.b(parcel);
                S2(f0Var);
                return true;
            case 11:
                Status status8 = (Status) e.a(parcel, Status.CREATOR);
                f2 f2Var = (f2) e.a(parcel, f2.CREATOR);
                e.b(parcel);
                O0(status8, f2Var);
                return true;
            case 12:
                Status status9 = (Status) e.a(parcel, Status.CREATOR);
                b2 b2Var = (b2) e.a(parcel, b2.CREATOR);
                e.b(parcel);
                m3(status9, b2Var);
                return true;
            case 13:
                Status status10 = (Status) e.a(parcel, Status.CREATOR);
                nr.e eVar = (nr.e) e.a(parcel, nr.e.CREATOR);
                e.b(parcel);
                t2(status10, eVar);
                return true;
            case 14:
                Status status11 = (Status) e.a(parcel, Status.CREATOR);
                i1 i1Var = (i1) e.a(parcel, i1.CREATOR);
                e.b(parcel);
                k3(status11, i1Var);
                return true;
            case 15:
                Status status12 = (Status) e.a(parcel, Status.CREATOR);
                byte[] bArrCreateByteArray = parcel.createByteArray();
                e.b(parcel);
                e1(status12, bArrCreateByteArray);
                return true;
            case 16:
                Status status13 = (Status) e.a(parcel, Status.CREATOR);
                h2 h2Var = (h2) e.a(parcel, h2.CREATOR);
                e.b(parcel);
                Q1(status13, h2Var);
                return true;
            case 17:
                Status status14 = (Status) e.a(parcel, Status.CREATOR);
                long j11 = parcel.readLong();
                e.b(parcel);
                f3(status14, j11);
                return true;
            case 18:
                Status status15 = (Status) e.a(parcel, Status.CREATOR);
                e.b(parcel);
                n2(status15);
                return true;
            case 19:
                Status status16 = (Status) e.a(parcel, Status.CREATOR);
                u uVar = (u) e.a(parcel, u.CREATOR);
                e.b(parcel);
                p1(status16, uVar);
                return true;
            case 20:
                Status status17 = (Status) e.a(parcel, Status.CREATOR);
                int i13 = parcel.readInt();
                e.b(parcel);
                C1(status17, i13);
                return true;
            case 21:
                Status status18 = (Status) e.a(parcel, Status.CREATOR);
                o oVar = (o) e.a(parcel, o.CREATOR);
                e.b(parcel);
                J2(status18, oVar);
                return true;
            case 22:
                Status status19 = (Status) e.a(parcel, Status.CREATOR);
                q qVar = (q) e.a(parcel, q.CREATOR);
                e.b(parcel);
                c0(status19, qVar);
                return true;
            case 23:
                Status status20 = (Status) e.a(parcel, Status.CREATOR);
                nr.i iVar = (nr.i) e.a(parcel, nr.i.CREATOR);
                e.b(parcel);
                h1(status20, iVar);
                return true;
            case 24:
                Status status21 = (Status) e.a(parcel, Status.CREATOR);
                g1 g1Var = (g1) e.a(parcel, g1.CREATOR);
                e.b(parcel);
                l2(status21, g1Var);
                return true;
            case 25:
                Status status22 = (Status) e.a(parcel, Status.CREATOR);
                d2 d2Var = (d2) e.a(parcel, d2.CREATOR);
                e.b(parcel);
                U(status22, d2Var);
                return true;
            case 26:
                Status status23 = (Status) e.a(parcel, Status.CREATOR);
                nr.a aVar = (nr.a) e.a(parcel, nr.a.CREATOR);
                e.b(parcel);
                E1(status23, aVar);
                return true;
            default:
                return false;
        }
    }
}
