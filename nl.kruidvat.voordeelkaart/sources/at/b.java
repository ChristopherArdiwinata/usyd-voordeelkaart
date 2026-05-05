package at;

import android.os.IBinder;
import android.os.IInterface;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.4.0 */
/* JADX INFO: loaded from: classes4.dex */
final class b extends a0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ IBinder f9076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ e f9077c;

    b(e eVar, IBinder iBinder) {
        this.f9076b = iBinder;
        this.f9077c = eVar;
    }

    @Override // at.a0
    public final void b() {
        this.f9077c.f9085a.f9101n = (IInterface) this.f9077c.f9085a.f9096i.a(this.f9076b);
        f.r(this.f9077c.f9085a);
        this.f9077c.f9085a.f9094g = false;
        Iterator it = this.f9077c.f9085a.f9091d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.f9077c.f9085a.f9091d.clear();
    }
}
