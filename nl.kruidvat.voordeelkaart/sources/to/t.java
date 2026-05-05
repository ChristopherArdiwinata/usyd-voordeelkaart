package to;

import java.io.Serializable;

/* JADX INFO: compiled from: SerializerFactoryConfig.java */
/* JADX INFO: loaded from: classes4.dex */
public final class t implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected static final ep.r[] f74047d = new ep.r[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected static final ep.g[] f74048e = new ep.g[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final ep.r[] f74049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final ep.r[] f74050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final ep.g[] f74051c;

    public t() {
        this(null, null, null);
    }

    public boolean a() {
        return this.f74050b.length > 0;
    }

    public boolean b() {
        return this.f74051c.length > 0;
    }

    public Iterable<ep.r> c() {
        return new ip.d(this.f74050b);
    }

    public Iterable<ep.g> d() {
        return new ip.d(this.f74051c);
    }

    public Iterable<ep.r> e() {
        return new ip.d(this.f74049a);
    }

    protected t(ep.r[] rVarArr, ep.r[] rVarArr2, ep.g[] gVarArr) {
        this.f74049a = rVarArr == null ? f74047d : rVarArr;
        this.f74050b = rVarArr2 == null ? f74047d : rVarArr2;
        this.f74051c = gVarArr == null ? f74048e : gVarArr;
    }
}
