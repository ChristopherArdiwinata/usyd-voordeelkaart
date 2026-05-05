package x10;

import java.io.IOException;

/* JADX INFO: compiled from: TTFTable.java */
/* JADX INFO: loaded from: classes5.dex */
public class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f85110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f85111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f85112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f85113d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected volatile boolean f85114e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final g0 f85115f;

    e0(g0 g0Var) {
        this.f85115f = g0Var;
    }

    public boolean a() {
        return this.f85114e;
    }

    public long b() {
        return this.f85113d;
    }

    public long c() {
        return this.f85112c;
    }

    public String d() {
        return this.f85110a;
    }

    void f(long j11) {
        this.f85111b = j11;
    }

    void g(long j11) {
        this.f85113d = j11;
    }

    void h(long j11) {
        this.f85112c = j11;
    }

    void i(String str) {
        this.f85110a = str;
    }

    void e(g0 g0Var, c0 c0Var) throws IOException {
    }
}
