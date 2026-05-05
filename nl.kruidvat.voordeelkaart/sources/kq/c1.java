package kq;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import java.util.Objects;
import kq.c;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class c1 extends q0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IBinder f45317g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ c f45318h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(c cVar, int i11, IBinder iBinder, Bundle bundle) {
        super(cVar, i11, bundle);
        Objects.requireNonNull(cVar);
        this.f45318h = cVar;
        this.f45317g = iBinder;
    }

    @Override // kq.q0
    protected final boolean e() {
        try {
            IBinder iBinder = this.f45317g;
            q.l(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            c cVar = this.f45318h;
            if (!cVar.E().equals(interfaceDescriptor)) {
                String strE = cVar.E();
                StringBuilder sb2 = new StringBuilder(String.valueOf(strE).length() + 34 + String.valueOf(interfaceDescriptor).length());
                sb2.append("service descriptor mismatch: ");
                sb2.append(strE);
                sb2.append(" vs. ");
                sb2.append(interfaceDescriptor);
                Log.w("GmsClient", sb2.toString());
                return false;
            }
            IInterface iInterfaceS = cVar.s(this.f45317g);
            if (iInterfaceS == null || !(cVar.Y(2, 4, iInterfaceS) || cVar.Y(3, 4, iInterfaceS))) {
                return false;
            }
            cVar.h0(null);
            c.a aVarE0 = cVar.e0();
            Bundle bundleX = cVar.x();
            if (aVarE0 == null) {
                return true;
            }
            cVar.e0().w(bundleX);
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override // kq.q0
    protected final void f(ConnectionResult connectionResult) {
        c cVar = this.f45318h;
        if (cVar.f0() != null) {
            cVar.f0().C(connectionResult);
        }
        cVar.L(connectionResult);
    }
}
