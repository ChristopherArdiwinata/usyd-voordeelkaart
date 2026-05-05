package jq;

import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class j1 extends h implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected volatile boolean f42589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final AtomicReference f42590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f42591d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final com.google.android.gms.common.a f42592e;

    j1(i iVar, com.google.android.gms.common.a aVar) {
        super(iVar);
        this.f42590c = new AtomicReference(null);
        this.f42591d = new vq.f(Looper.getMainLooper());
        this.f42592e = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final void r() {
        this.f42590c.set(null);
        p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final void s(ConnectionResult connectionResult, int i11) {
        this.f42590c.set(null);
        o(connectionResult, i11);
    }

    private static final int n(g1 g1Var) {
        if (g1Var == null) {
            return -1;
        }
        return g1Var.a();
    }

    @Override // jq.h
    public final void e(int i11, int i12, Intent intent) {
        g1 g1Var = (g1) this.f42590c.get();
        if (i11 != 1) {
            if (i11 == 2) {
                int iG = this.f42592e.g(b());
                if (iG == 0) {
                    r();
                    return;
                } else {
                    if (g1Var == null) {
                        return;
                    }
                    if (g1Var.b().g() == 18 && iG == 18) {
                        return;
                    }
                }
            }
        } else if (i12 == -1) {
            r();
            return;
        } else if (i12 == 0) {
            if (g1Var != null) {
                s(new ConnectionResult(intent != null ? intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13) : 13, null, g1Var.b().toString()), n(g1Var));
                return;
            }
            return;
        }
        if (g1Var != null) {
            s(g1Var.b(), g1Var.a());
        }
    }

    @Override // jq.h
    public final void f(Bundle bundle) {
        super.f(bundle);
        if (bundle != null) {
            this.f42590c.set(bundle.getBoolean("resolving_error", false) ? new g1(new ConnectionResult(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution")), bundle.getInt("failed_client_id", -1)) : null);
        }
    }

    @Override // jq.h
    public final void i(Bundle bundle) {
        super.i(bundle);
        g1 g1Var = (g1) this.f42590c.get();
        if (g1Var == null) {
            return;
        }
        bundle.putBoolean("resolving_error", true);
        bundle.putInt("failed_client_id", g1Var.a());
        bundle.putInt("failed_status", g1Var.b().g());
        bundle.putParcelable("failed_resolution", g1Var.b().w());
    }

    @Override // jq.h
    public void j() {
        super.j();
        this.f42589b = true;
    }

    @Override // jq.h
    public void k() {
        super.k();
        this.f42589b = false;
    }

    protected abstract void o(ConnectionResult connectionResult, int i11);

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        s(new ConnectionResult(13, null), n((g1) this.f42590c.get()));
    }

    protected abstract void p();

    public final void q(ConnectionResult connectionResult, int i11) {
        g1 g1Var = new g1(connectionResult, i11);
        if (androidx.camera.view.i.a(this.f42590c, null, g1Var)) {
            this.f42591d.post(new i1(this, g1Var));
        }
    }
}
