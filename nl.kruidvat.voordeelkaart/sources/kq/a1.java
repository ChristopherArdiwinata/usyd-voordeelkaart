package kq;

import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class a1 extends s1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f45292a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f45293f;

    public a1(@NonNull c cVar, int i11) {
        this.f45292a = cVar;
        this.f45293f = i11;
    }

    @Override // kq.l
    public final void I0(int i11, @NonNull IBinder iBinder, Bundle bundle) {
        q.m(this.f45292a, "onPostInitComplete can be called only once per call to getRemoteService");
        this.f45292a.N(i11, iBinder, bundle, this.f45293f);
        this.f45292a = null;
    }

    @Override // kq.l
    public final void d2(int i11, Bundle bundle) {
        Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
    }

    @Override // kq.l
    public final void p0(int i11, @NonNull IBinder iBinder, @NonNull e1 e1Var) {
        c cVar = this.f45292a;
        q.m(cVar, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
        q.l(e1Var);
        cVar.W(e1Var);
        I0(i11, iBinder, e1Var.f45340a);
    }
}
