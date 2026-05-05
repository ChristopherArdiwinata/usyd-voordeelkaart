package x10;

import java.io.IOException;

/* JADX INFO: compiled from: NameRecord.java */
/* JADX INFO: loaded from: classes5.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f85254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f85255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f85256c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f85257d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f85258e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f85259f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f85260g;

    public int a() {
        return this.f85256c;
    }

    public int b() {
        return this.f85257d;
    }

    public int c() {
        return this.f85255b;
    }

    public int d() {
        return this.f85254a;
    }

    public String e() {
        return this.f85260g;
    }

    public int f() {
        return this.f85258e;
    }

    public int g() {
        return this.f85259f;
    }

    void h(g0 g0Var, c0 c0Var) throws IOException {
        this.f85254a = c0Var.d0();
        this.f85255b = c0Var.d0();
        this.f85256c = c0Var.d0();
        this.f85257d = c0Var.d0();
        this.f85258e = c0Var.d0();
        this.f85259f = c0Var.d0();
    }

    public void i(String str) {
        this.f85260g = str;
    }

    public String toString() {
        return "platform=" + this.f85254a + " pEncoding=" + this.f85255b + " language=" + this.f85256c + " name=" + this.f85257d + " " + this.f85260g;
    }
}
