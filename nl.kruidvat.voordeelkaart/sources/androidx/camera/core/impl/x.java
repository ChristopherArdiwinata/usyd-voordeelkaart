package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;
import androidx.camera.core.impl.e;
import b1.f0;

/* JADX INFO: compiled from: StreamSpec.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Range<Integer> f4032a = new Range<>(0, 0);

    /* JADX INFO: compiled from: StreamSpec.java */
    public static abstract class a {
        a() {
        }

        public abstract x a();

        public abstract a b(f0 f0Var);

        public abstract a c(Range<Integer> range);

        public abstract a d(k kVar);

        public abstract a e(Size size);

        public abstract a f(Size size);

        public abstract a g(int i11);

        public abstract a h(boolean z11);
    }

    public static a a(Size size) {
        return new e.b().f(size).e(size).g(0).c(f4032a).b(f0.f9409d).h(false);
    }

    public abstract f0 b();

    public abstract Range<Integer> c();

    public abstract k d();

    public abstract Size e();

    public abstract Size f();

    public abstract int g();

    public abstract boolean h();

    public abstract a i();
}
