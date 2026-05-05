package jq;

import android.os.DeadObjectException;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class c1 extends p0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r f42521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final sr.k f42522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q f42523d;

    public c1(int i11, r rVar, sr.k kVar, q qVar) {
        super(i11);
        this.f42522c = kVar;
        this.f42521b = rVar;
        this.f42523d = qVar;
        if (i11 == 2 && rVar.c()) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // jq.e1
    public final void a(@NonNull Status status) {
        this.f42522c.d(this.f42523d.a(status));
    }

    @Override // jq.e1
    public final void b(@NonNull Exception exc) {
        this.f42522c.d(exc);
    }

    @Override // jq.e1
    public final void c(@NonNull u uVar, boolean z11) {
        uVar.a(this.f42522c, z11);
    }

    @Override // jq.e1
    public final void d(d0 d0Var) throws DeadObjectException {
        try {
            this.f42521b.b(d0Var.t(), this.f42522c);
        } catch (DeadObjectException e11) {
            throw e11;
        } catch (RemoteException e12) {
            a(e1.e(e12));
        } catch (RuntimeException e13) {
            this.f42522c.d(e13);
        }
    }

    @Override // jq.p0
    public final hq.c[] f(d0 d0Var) {
        return this.f42521b.d();
    }

    @Override // jq.p0
    public final boolean g(d0 d0Var) {
        return this.f42521b.c();
    }

    @Override // jq.p0
    public final int h(d0 d0Var) {
        return this.f42521b.e();
    }
}
