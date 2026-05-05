package mr;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.o0;
import com.google.android.gms.internal.measurement.p0;
import com.google.android.gms.measurement.internal.ae;
import com.google.android.gms.measurement.internal.ud;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c extends o0 implements d {
    public c() {
        super("com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // com.google.android.gms.internal.measurement.o0
    protected final boolean w(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
        j hVar = null;
        g eVar = null;
        switch (i11) {
            case 1:
                com.google.android.gms.measurement.internal.g0 g0Var = (com.google.android.gms.measurement.internal.g0) p0.b(parcel, com.google.android.gms.measurement.internal.g0.CREATOR);
                ae aeVar = (ae) p0.b(parcel, ae.CREATOR);
                p0.f(parcel);
                F0(g0Var, aeVar);
                parcel2.writeNoException();
                return true;
            case 2:
                ud udVar = (ud) p0.b(parcel, ud.CREATOR);
                ae aeVar2 = (ae) p0.b(parcel, ae.CREATOR);
                p0.f(parcel);
                T0(udVar, aeVar2);
                parcel2.writeNoException();
                return true;
            case 3:
            case 8:
            case 22:
            case 23:
            case 28:
            default:
                return false;
            case 4:
                ae aeVar3 = (ae) p0.b(parcel, ae.CREATOR);
                p0.f(parcel);
                Q2(aeVar3);
                parcel2.writeNoException();
                return true;
            case 5:
                com.google.android.gms.measurement.internal.g0 g0Var2 = (com.google.android.gms.measurement.internal.g0) p0.b(parcel, com.google.android.gms.measurement.internal.g0.CREATOR);
                String string = parcel.readString();
                String string2 = parcel.readString();
                p0.f(parcel);
                M1(g0Var2, string, string2);
                parcel2.writeNoException();
                return true;
            case 6:
                ae aeVar4 = (ae) p0.b(parcel, ae.CREATOR);
                p0.f(parcel);
                G0(aeVar4);
                parcel2.writeNoException();
                return true;
            case 7:
                ae aeVar5 = (ae) p0.b(parcel, ae.CREATOR);
                boolean zA = p0.a(parcel);
                p0.f(parcel);
                List listR1 = r1(aeVar5, zA);
                parcel2.writeNoException();
                parcel2.writeTypedList(listR1);
                return true;
            case 9:
                com.google.android.gms.measurement.internal.g0 g0Var3 = (com.google.android.gms.measurement.internal.g0) p0.b(parcel, com.google.android.gms.measurement.internal.g0.CREATOR);
                String string3 = parcel.readString();
                p0.f(parcel);
                byte[] bArrM0 = M0(g0Var3, string3);
                parcel2.writeNoException();
                parcel2.writeByteArray(bArrM0);
                return true;
            case 10:
                long j11 = parcel.readLong();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                p0.f(parcel);
                S1(j11, string4, string5, string6);
                parcel2.writeNoException();
                return true;
            case 11:
                ae aeVar6 = (ae) p0.b(parcel, ae.CREATOR);
                p0.f(parcel);
                String strL1 = l1(aeVar6);
                parcel2.writeNoException();
                parcel2.writeString(strL1);
                return true;
            case 12:
                com.google.android.gms.measurement.internal.i iVar = (com.google.android.gms.measurement.internal.i) p0.b(parcel, com.google.android.gms.measurement.internal.i.CREATOR);
                ae aeVar7 = (ae) p0.b(parcel, ae.CREATOR);
                p0.f(parcel);
                I(iVar, aeVar7);
                parcel2.writeNoException();
                return true;
            case 13:
                com.google.android.gms.measurement.internal.i iVar2 = (com.google.android.gms.measurement.internal.i) p0.b(parcel, com.google.android.gms.measurement.internal.i.CREATOR);
                p0.f(parcel);
                N0(iVar2);
                parcel2.writeNoException();
                return true;
            case 14:
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                boolean zA2 = p0.a(parcel);
                ae aeVar8 = (ae) p0.b(parcel, ae.CREATOR);
                p0.f(parcel);
                List listX2 = X2(string7, string8, zA2, aeVar8);
                parcel2.writeNoException();
                parcel2.writeTypedList(listX2);
                return true;
            case 15:
                String string9 = parcel.readString();
                String string10 = parcel.readString();
                String string11 = parcel.readString();
                boolean zA3 = p0.a(parcel);
                p0.f(parcel);
                List listF = F(string9, string10, string11, zA3);
                parcel2.writeNoException();
                parcel2.writeTypedList(listF);
                return true;
            case 16:
                String string12 = parcel.readString();
                String string13 = parcel.readString();
                ae aeVar9 = (ae) p0.b(parcel, ae.CREATOR);
                p0.f(parcel);
                List listG3 = g3(string12, string13, aeVar9);
                parcel2.writeNoException();
                parcel2.writeTypedList(listG3);
                return true;
            case 17:
                String string14 = parcel.readString();
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                p0.f(parcel);
                List listN0 = n0(string14, string15, string16);
                parcel2.writeNoException();
                parcel2.writeTypedList(listN0);
                return true;
            case 18:
                ae aeVar10 = (ae) p0.b(parcel, ae.CREATOR);
                p0.f(parcel);
                T1(aeVar10);
                parcel2.writeNoException();
                return true;
            case 19:
                Bundle bundle = (Bundle) p0.b(parcel, Bundle.CREATOR);
                ae aeVar11 = (ae) p0.b(parcel, ae.CREATOR);
                p0.f(parcel);
                H2(bundle, aeVar11);
                parcel2.writeNoException();
                return true;
            case 20:
                ae aeVar12 = (ae) p0.b(parcel, ae.CREATOR);
                p0.f(parcel);
                o3(aeVar12);
                parcel2.writeNoException();
                return true;
            case 21:
                ae aeVar13 = (ae) p0.b(parcel, ae.CREATOR);
                p0.f(parcel);
                a aVarD2 = D2(aeVar13);
                parcel2.writeNoException();
                if (aVarD2 == null) {
                    parcel2.writeInt(0);
                } else {
                    parcel2.writeInt(1);
                    aVarD2.writeToParcel(parcel2, 1);
                }
                return true;
            case 24:
                ae aeVar14 = (ae) p0.b(parcel, ae.CREATOR);
                Bundle bundle2 = (Bundle) p0.b(parcel, Bundle.CREATOR);
                p0.f(parcel);
                List listC0 = C0(aeVar14, bundle2);
                parcel2.writeNoException();
                parcel2.writeTypedList(listC0);
                return true;
            case 25:
                ae aeVar15 = (ae) p0.b(parcel, ae.CREATOR);
                p0.f(parcel);
                u0(aeVar15);
                parcel2.writeNoException();
                return true;
            case 26:
                ae aeVar16 = (ae) p0.b(parcel, ae.CREATOR);
                p0.f(parcel);
                H0(aeVar16);
                parcel2.writeNoException();
                return true;
            case 27:
                ae aeVar17 = (ae) p0.b(parcel, ae.CREATOR);
                p0.f(parcel);
                V2(aeVar17);
                parcel2.writeNoException();
                return true;
            case 29:
                ae aeVar18 = (ae) p0.b(parcel, ae.CREATOR);
                e0 e0Var = (e0) p0.b(parcel, e0.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IUploadBatchesCallback");
                    hVar = iInterfaceQueryLocalInterface instanceof j ? (j) iInterfaceQueryLocalInterface : new h(strongBinder);
                }
                p0.f(parcel);
                y0(aeVar18, e0Var, hVar);
                parcel2.writeNoException();
                return true;
            case 30:
                ae aeVar19 = (ae) p0.b(parcel, ae.CREATOR);
                com.google.android.gms.measurement.internal.g gVar = (com.google.android.gms.measurement.internal.g) p0.b(parcel, com.google.android.gms.measurement.internal.g.CREATOR);
                p0.f(parcel);
                w2(aeVar19, gVar);
                parcel2.writeNoException();
                return true;
            case 31:
                ae aeVar20 = (ae) p0.b(parcel, ae.CREATOR);
                Bundle bundle3 = (Bundle) p0.b(parcel, Bundle.CREATOR);
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.measurement.internal.ITriggerUrisCallback");
                    eVar = iInterfaceQueryLocalInterface2 instanceof g ? (g) iInterfaceQueryLocalInterface2 : new e(strongBinder2);
                }
                p0.f(parcel);
                e2(aeVar20, bundle3, eVar);
                parcel2.writeNoException();
                return true;
        }
    }
}
