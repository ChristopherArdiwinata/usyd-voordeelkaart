package androidx.camera.core;

import android.graphics.Rect;
import android.util.Size;
import b1.r0;

/* JADX INFO: compiled from: SettableImageProxy.java */
/* JADX INFO: loaded from: classes.dex */
public final class s extends e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f4129d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final r0 f4130e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Rect f4131f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f4132g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f4133h;

    s(o oVar, r0 r0Var) {
        this(oVar, null, r0Var);
    }

    @Override // androidx.camera.core.e, androidx.camera.core.o
    public int b() {
        return this.f4133h;
    }

    @Override // androidx.camera.core.e, androidx.camera.core.o
    public int c() {
        return this.f4132g;
    }

    @Override // androidx.camera.core.e, androidx.camera.core.o
    public void m0(Rect rect) {
        if (rect != null) {
            Rect rect2 = new Rect(rect);
            if (!rect2.intersect(0, 0, c(), b())) {
                rect2.setEmpty();
            }
            rect = rect2;
        }
        synchronized (this.f4129d) {
            this.f4131f = rect;
        }
    }

    @Override // androidx.camera.core.e, androidx.camera.core.o
    public r0 v1() {
        return this.f4130e;
    }

    public s(o oVar, Size size, r0 r0Var) {
        super(oVar);
        this.f4129d = new Object();
        if (size == null) {
            this.f4132g = super.c();
            this.f4133h = super.b();
        } else {
            this.f4132g = size.getWidth();
            this.f4133h = size.getHeight();
        }
        this.f4130e = r0Var;
    }
}
