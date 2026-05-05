package vo;

import java.io.Serializable;

/* JADX INFO: compiled from: NullsConstantProvider.java */
/* JADX INFO: loaded from: classes4.dex */
public class q implements uo.r, Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final q f81457c = new q(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final q f81458d = new q(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Object f81459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final ip.a f81460b;

    protected q(Object obj) {
        this.f81459a = obj;
        this.f81460b = obj == null ? ip.a.ALWAYS_NULL : ip.a.CONSTANT;
    }

    public static q a(Object obj) {
        return obj == null ? f81458d : new q(obj);
    }

    public static boolean c(uo.r rVar) {
        return rVar == f81457c;
    }

    public static q e() {
        return f81458d;
    }

    public static q f() {
        return f81457c;
    }

    @Override // uo.r
    public Object d(ro.g gVar) {
        return this.f81459a;
    }
}
