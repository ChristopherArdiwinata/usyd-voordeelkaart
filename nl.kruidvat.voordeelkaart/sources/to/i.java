package to;

import java.io.Serializable;

/* JADX INFO: compiled from: ConstructorDetector.java */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i f74006d = new i(a.HEURISTIC);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i f74007e = new i(a.PROPERTIES);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final i f74008f = new i(a.DELEGATING);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final i f74009g = new i(a.REQUIRE_MODE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final a f74010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final boolean f74011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final boolean f74012c;

    /* JADX INFO: compiled from: ConstructorDetector.java */
    public enum a {
        DELEGATING,
        PROPERTIES,
        HEURISTIC,
        REQUIRE_MODE
    }

    protected i(a aVar, boolean z11, boolean z12) {
        this.f74010a = aVar;
        this.f74011b = z11;
        this.f74012c = z12;
    }

    public boolean a() {
        return this.f74011b;
    }

    public boolean b(Class<?> cls) {
        if (this.f74011b) {
            return false;
        }
        return this.f74012c || !ip.h.N(cls) || Throwable.class.isAssignableFrom(cls);
    }

    public boolean c() {
        return this.f74010a == a.DELEGATING;
    }

    public boolean d() {
        return this.f74010a == a.PROPERTIES;
    }

    public a e() {
        return this.f74010a;
    }

    protected i(a aVar) {
        this(aVar, false, false);
    }
}
