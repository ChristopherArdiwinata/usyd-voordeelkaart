package xn;

import android.content.Context;
import androidx.annotation.NonNull;
import xn.b;

/* JADX INFO: compiled from: DefaultConnectivityMonitor.java */
/* JADX INFO: loaded from: classes3.dex */
final class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f87662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final b.a f87663b;

    d(@NonNull Context context, @NonNull b.a aVar) {
        this.f87662a = context.getApplicationContext();
        this.f87663b = aVar;
    }

    private void a() {
        r.a(this.f87662a).d(this.f87663b);
    }

    private void h() {
        r.a(this.f87662a).e(this.f87663b);
    }

    @Override // xn.l
    public void k() {
        h();
    }

    @Override // xn.l
    public void l() {
        a();
    }

    @Override // xn.l
    public void onDestroy() {
    }
}
