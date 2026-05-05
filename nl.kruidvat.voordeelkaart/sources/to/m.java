package to;

import java.io.Serializable;
import uo.x;
import wo.f0;

/* JADX INFO: compiled from: DeserializerFactoryConfig.java */
/* JADX INFO: loaded from: classes4.dex */
public class m implements Serializable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected static final uo.p[] f74022f = new uo.p[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected static final uo.g[] f74023g = new uo.g[0];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected static final ro.a[] f74024h = new ro.a[0];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected static final x[] f74025i = new x[0];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected static final uo.q[] f74026j = {new f0()};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final uo.p[] f74027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final uo.q[] f74028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final uo.g[] f74029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final ro.a[] f74030d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final x[] f74031e;

    public m() {
        this(null, null, null, null, null);
    }

    public Iterable<ro.a> a() {
        return new ip.d(this.f74030d);
    }

    public Iterable<uo.g> b() {
        return new ip.d(this.f74029c);
    }

    public Iterable<uo.p> c() {
        return new ip.d(this.f74027a);
    }

    public boolean d() {
        return this.f74030d.length > 0;
    }

    public boolean e() {
        return this.f74029c.length > 0;
    }

    public boolean f() {
        return this.f74028b.length > 0;
    }

    public boolean g() {
        return this.f74031e.length > 0;
    }

    public Iterable<uo.q> h() {
        return new ip.d(this.f74028b);
    }

    public Iterable<x> i() {
        return new ip.d(this.f74031e);
    }

    protected m(uo.p[] pVarArr, uo.q[] qVarArr, uo.g[] gVarArr, ro.a[] aVarArr, x[] xVarArr) {
        this.f74027a = pVarArr == null ? f74022f : pVarArr;
        this.f74028b = qVarArr == null ? f74026j : qVarArr;
        this.f74029c = gVarArr == null ? f74023g : gVarArr;
        this.f74030d = aVarArr == null ? f74024h : aVarArr;
        this.f74031e = xVarArr == null ? f74025i : xVarArr;
    }
}
