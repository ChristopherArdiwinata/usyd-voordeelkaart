package yo;

import io.o0;

/* JADX INFO: compiled from: ObjectIdInfo.java */
/* JADX INFO: loaded from: classes4.dex */
public class e0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final e0 f90946f = new e0(ro.w.f66184e, Object.class, null, false, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final ro.w f90947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Class<? extends io.k0<?>> f90948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final Class<? extends o0> f90949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final Class<?> f90950d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final boolean f90951e;

    public e0(ro.w wVar, Class<?> cls, Class<? extends io.k0<?>> cls2, Class<? extends o0> cls3) {
        this(wVar, cls, cls2, false, cls3);
    }

    public static e0 a() {
        return f90946f;
    }

    public boolean b() {
        return this.f90951e;
    }

    public Class<? extends io.k0<?>> c() {
        return this.f90948b;
    }

    public ro.w d() {
        return this.f90947a;
    }

    public Class<? extends o0> e() {
        return this.f90949c;
    }

    public Class<?> f() {
        return this.f90950d;
    }

    public e0 g(boolean z11) {
        return this.f90951e == z11 ? this : new e0(this.f90947a, this.f90950d, this.f90948b, z11, this.f90949c);
    }

    public String toString() {
        return "ObjectIdInfo: propName=" + this.f90947a + ", scope=" + ip.h.Y(this.f90950d) + ", generatorType=" + ip.h.Y(this.f90948b) + ", alwaysAsId=" + this.f90951e;
    }

    /* JADX WARN: Incorrect type for immutable var: ssa=java.lang.Class<? extends io.o0>, code=java.lang.Class, for r5v0, types: [java.lang.Class<? extends io.o0>] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected e0(ro.w r1, java.lang.Class<?> r2, java.lang.Class<? extends io.k0<?>> r3, boolean r4, java.lang.Class r5) {
        /*
            r0 = this;
            r0.<init>()
            r0.f90947a = r1
            r0.f90950d = r2
            r0.f90948b = r3
            r0.f90951e = r4
            if (r5 != 0) goto Lf
            java.lang.Class<io.r0> r5 = io.r0.class
        Lf:
            r0.f90949c = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: yo.e0.<init>(ro.w, java.lang.Class, java.lang.Class, boolean, java.lang.Class):void");
    }
}
