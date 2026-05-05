package xn;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: TargetTracker.java */
/* JADX INFO: loaded from: classes3.dex */
public final class s implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<bo.h<?>> f87701a = Collections.newSetFromMap(new WeakHashMap());

    public void a() {
        this.f87701a.clear();
    }

    @NonNull
    public List<bo.h<?>> h() {
        return fo.l.k(this.f87701a);
    }

    public void j(@NonNull bo.h<?> hVar) {
        this.f87701a.add(hVar);
    }

    @Override // xn.l
    public void k() {
        Iterator it = fo.l.k(this.f87701a).iterator();
        while (it.hasNext()) {
            ((bo.h) it.next()).k();
        }
    }

    @Override // xn.l
    public void l() {
        Iterator it = fo.l.k(this.f87701a).iterator();
        while (it.hasNext()) {
            ((bo.h) it.next()).l();
        }
    }

    public void n(@NonNull bo.h<?> hVar) {
        this.f87701a.remove(hVar);
    }

    @Override // xn.l
    public void onDestroy() {
        Iterator it = fo.l.k(this.f87701a).iterator();
        while (it.hasNext()) {
            ((bo.h) it.next()).onDestroy();
        }
    }
}
