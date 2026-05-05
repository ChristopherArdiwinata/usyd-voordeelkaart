package jq;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class m1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ h f42601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f42602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ n1 f42603c;

    m1(n1 n1Var, h hVar, String str) {
        this.f42601a = hVar;
        this.f42602b = str;
        Objects.requireNonNull(n1Var);
        this.f42603c = n1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle;
        n1 n1Var = this.f42603c;
        if (n1Var.k() > 0) {
            h hVar = this.f42601a;
            if (n1Var.l() != null) {
                bundle = n1Var.l().getBundle(this.f42602b);
            } else {
                bundle = null;
            }
            hVar.f(bundle);
        }
        if (n1Var.k() >= 2) {
            this.f42601a.j();
        }
        if (n1Var.k() >= 3) {
            this.f42601a.h();
        }
        if (n1Var.k() >= 4) {
            this.f42601a.k();
        }
        if (n1Var.k() >= 5) {
            this.f42601a.g();
        }
    }
}
