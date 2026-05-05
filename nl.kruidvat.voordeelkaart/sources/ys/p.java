package ys;

import android.os.IBinder;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.2 */
/* JADX INFO: loaded from: classes4.dex */
final class p extends j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ IBinder f91187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ r f91188c;

    p(r rVar, IBinder iBinder) {
        this.f91187b = iBinder;
        this.f91188c = rVar;
    }

    @Override // ys.j
    public final void a() {
        this.f91188c.f91190a.f91204m = e.A(this.f91187b);
        t.q(this.f91188c.f91190a);
        this.f91188c.f91190a.f91198g = false;
        Iterator it = this.f91188c.f91190a.f91195d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.f91188c.f91190a.f91195d.clear();
    }
}
