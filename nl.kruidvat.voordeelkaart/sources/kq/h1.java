package kq;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class h1 implements Parcelable.Creator {
    static void a(g gVar, Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 1, gVar.f45355a);
        lq.b.n(parcel, 2, gVar.f45356b);
        lq.b.n(parcel, 3, gVar.f45357c);
        lq.b.u(parcel, 4, gVar.f45358d, false);
        lq.b.m(parcel, 5, gVar.f45359e, false);
        lq.b.x(parcel, 6, gVar.f45360f, i11, false);
        lq.b.e(parcel, 7, gVar.f45361g, false);
        lq.b.t(parcel, 8, gVar.f45362h, i11, false);
        lq.b.x(parcel, 10, gVar.f45363i, i11, false);
        lq.b.x(parcel, 11, gVar.f45364j, i11, false);
        lq.b.c(parcel, 12, gVar.f45365k);
        lq.b.n(parcel, 13, gVar.f45366l);
        lq.b.c(parcel, 14, gVar.f45367m);
        lq.b.u(parcel, 15, gVar.f(), false);
        lq.b.b(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        Scope[] scopeArr = g.f45353o;
        Bundle bundle = new Bundle();
        hq.c[] cVarArr = g.f45354p;
        hq.c[] cVarArr2 = cVarArr;
        String strG = null;
        IBinder iBinderV = null;
        Account account = null;
        String strG2 = null;
        int iW = 0;
        int iW2 = 0;
        int iW3 = 0;
        boolean zN = false;
        int iW4 = 0;
        boolean zN2 = false;
        while (parcel.dataPosition() < iC) {
            int iU = SafeParcelReader.u(parcel);
            switch (SafeParcelReader.m(iU)) {
                case 1:
                    iW = SafeParcelReader.w(parcel, iU);
                    break;
                case 2:
                    iW2 = SafeParcelReader.w(parcel, iU);
                    break;
                case 3:
                    iW3 = SafeParcelReader.w(parcel, iU);
                    break;
                case 4:
                    strG = SafeParcelReader.g(parcel, iU);
                    break;
                case 5:
                    iBinderV = SafeParcelReader.v(parcel, iU);
                    break;
                case 6:
                    scopeArr = (Scope[]) SafeParcelReader.j(parcel, iU, Scope.CREATOR);
                    break;
                case 7:
                    bundle = SafeParcelReader.a(parcel, iU);
                    break;
                case 8:
                    account = (Account) SafeParcelReader.f(parcel, iU, Account.CREATOR);
                    break;
                case 9:
                default:
                    SafeParcelReader.B(parcel, iU);
                    break;
                case 10:
                    cVarArr = (hq.c[]) SafeParcelReader.j(parcel, iU, hq.c.CREATOR);
                    break;
                case 11:
                    cVarArr2 = (hq.c[]) SafeParcelReader.j(parcel, iU, hq.c.CREATOR);
                    break;
                case 12:
                    zN = SafeParcelReader.n(parcel, iU);
                    break;
                case 13:
                    iW4 = SafeParcelReader.w(parcel, iU);
                    break;
                case 14:
                    zN2 = SafeParcelReader.n(parcel, iU);
                    break;
                case 15:
                    strG2 = SafeParcelReader.g(parcel, iU);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new g(iW, iW2, iW3, strG, iBinderV, scopeArr, bundle, account, cVarArr, cVarArr2, zN, iW4, zN2, strG2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new g[i11];
    }
}
