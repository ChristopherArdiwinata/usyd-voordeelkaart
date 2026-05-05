package androidx.camera.core;

import android.graphics.Rect;
import android.media.Image;
import androidx.camera.core.o;
import b1.r0;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: ForwardingImageProxy.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class e implements o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final o f3844b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f3843a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<a> f3845c = new HashSet();

    /* JADX INFO: compiled from: ForwardingImageProxy.java */
    public interface a {
        void d(o oVar);
    }

    protected e(o oVar) {
        this.f3844b = oVar;
    }

    @Override // androidx.camera.core.o
    public o.a[] O0() {
        return this.f3844b.O0();
    }

    @Override // androidx.camera.core.o
    public int b() {
        return this.f3844b.b();
    }

    @Override // androidx.camera.core.o
    public int c() {
        return this.f3844b.c();
    }

    @Override // androidx.camera.core.o, java.lang.AutoCloseable
    public void close() {
        this.f3844b.close();
        f();
    }

    public void e(a aVar) {
        synchronized (this.f3843a) {
            this.f3845c.add(aVar);
        }
    }

    protected void f() {
        HashSet hashSet;
        synchronized (this.f3843a) {
            hashSet = new HashSet(this.f3845c);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((a) it.next()).d(this);
        }
    }

    @Override // androidx.camera.core.o
    public int getFormat() {
        return this.f3844b.getFormat();
    }

    @Override // androidx.camera.core.o
    public void m0(Rect rect) {
        this.f3844b.m0(rect);
    }

    @Override // androidx.camera.core.o
    public r0 v1() {
        return this.f3844b.v1();
    }

    @Override // androidx.camera.core.o
    public Image y() {
        return this.f3844b.y();
    }
}
