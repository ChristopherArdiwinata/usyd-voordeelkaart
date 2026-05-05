package xn;

import android.util.Log;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: RequestTracker.java */
/* JADX INFO: loaded from: classes3.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<ao.e> f87684a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<ao.e> f87685b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f87686c;

    public boolean a(ao.e eVar) {
        boolean z11 = true;
        if (eVar == null) {
            return true;
        }
        boolean zRemove = this.f87684a.remove(eVar);
        if (!this.f87685b.remove(eVar) && !zRemove) {
            z11 = false;
        }
        if (z11) {
            eVar.clear();
        }
        return z11;
    }

    public void b() {
        Iterator it = fo.l.k(this.f87684a).iterator();
        while (it.hasNext()) {
            a((ao.e) it.next());
        }
        this.f87685b.clear();
    }

    public void c() {
        this.f87686c = true;
        for (ao.e eVar : fo.l.k(this.f87684a)) {
            if (eVar.isRunning() || eVar.a()) {
                eVar.clear();
                this.f87685b.add(eVar);
            }
        }
    }

    public void d() {
        this.f87686c = true;
        for (ao.e eVar : fo.l.k(this.f87684a)) {
            if (eVar.isRunning()) {
                eVar.c();
                this.f87685b.add(eVar);
            }
        }
    }

    public void e() {
        for (ao.e eVar : fo.l.k(this.f87684a)) {
            if (!eVar.a() && !eVar.g()) {
                eVar.clear();
                if (this.f87686c) {
                    this.f87685b.add(eVar);
                } else {
                    eVar.i();
                }
            }
        }
    }

    public void f() {
        this.f87686c = false;
        for (ao.e eVar : fo.l.k(this.f87684a)) {
            if (!eVar.a() && !eVar.isRunning()) {
                eVar.i();
            }
        }
        this.f87685b.clear();
    }

    public void g(@NonNull ao.e eVar) {
        this.f87684a.add(eVar);
        if (!this.f87686c) {
            eVar.i();
            return;
        }
        eVar.clear();
        if (Log.isLoggable("RequestTracker", 2)) {
            Log.v("RequestTracker", "Paused, delaying request");
        }
        this.f87685b.add(eVar);
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.f87684a.size() + ", isPaused=" + this.f87686c + "}";
    }
}
