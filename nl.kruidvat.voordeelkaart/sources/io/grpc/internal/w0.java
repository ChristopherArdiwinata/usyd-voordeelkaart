package io.grpc.internal;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

/* JADX INFO: compiled from: InUseStateAggregator.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class w0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<T> f39574a = Collections.newSetFromMap(new IdentityHashMap());

    public final boolean a(Object... objArr) {
        for (Object obj : objArr) {
            if (this.f39574a.contains(obj)) {
                return true;
            }
        }
        return false;
    }

    protected abstract void b();

    protected abstract void c();

    public final boolean d() {
        return !this.f39574a.isEmpty();
    }

    public final void e(T t11, boolean z11) {
        int size = this.f39574a.size();
        if (z11) {
            this.f39574a.add(t11);
            if (size == 0) {
                b();
                return;
            }
            return;
        }
        if (this.f39574a.remove(t11) && size == 1) {
            c();
        }
    }
}
