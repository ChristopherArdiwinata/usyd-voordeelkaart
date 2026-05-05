package ko;

import com.fasterxml.jackson.core.n;
import qo.m;
import qo.p;

/* JADX INFO: compiled from: IOContext.java */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final e f45000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    protected final Object f45001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final boolean f45002c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final qo.a f45003d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final n f45004e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected byte[] f45005f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected char[] f45006g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected char[] f45007h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected char[] f45008i;

    public f(n nVar, qo.a aVar, e eVar, boolean z11) {
        this.f45004e = nVar == null ? n.a() : nVar;
        this.f45003d = aVar;
        this.f45000a = eVar;
        this.f45001b = eVar.l();
        this.f45002c = z11;
    }

    private IllegalArgumentException q() {
        return new IllegalArgumentException("Trying to release buffer smaller than original");
    }

    protected final void a(Object obj) {
        if (obj != null) {
            throw new IllegalStateException("Trying to call same allocXxx() method second time");
        }
    }

    protected final void b(byte[] bArr, byte[] bArr2) {
        if (bArr != bArr2 && bArr.length < bArr2.length) {
            throw q();
        }
    }

    protected final void c(char[] cArr, char[] cArr2) {
        if (cArr != cArr2 && cArr.length < cArr2.length) {
            throw q();
        }
    }

    public byte[] d() {
        a(this.f45005f);
        byte[] bArrA = this.f45003d.a(3);
        this.f45005f = bArrA;
        return bArrA;
    }

    public char[] e() {
        a(this.f45007h);
        char[] cArrC = this.f45003d.c(1);
        this.f45007h = cArrC;
        return cArrC;
    }

    public char[] f(int i11) {
        a(this.f45008i);
        char[] cArrD = this.f45003d.d(3, i11);
        this.f45008i = cArrD;
        return cArrD;
    }

    public char[] g() {
        a(this.f45006g);
        char[] cArrC = this.f45003d.c(0);
        this.f45006g = cArrC;
        return cArrC;
    }

    public char[] h(int i11) {
        a(this.f45006g);
        char[] cArrD = this.f45003d.d(0, i11);
        this.f45006g = cArrD;
        return cArrD;
    }

    public p i() {
        return new m(this.f45004e, this.f45003d);
    }

    public e j() {
        return this.f45000a;
    }

    public boolean k() {
        return this.f45002c;
    }

    public void l(byte[] bArr) {
        if (bArr != null) {
            b(bArr, this.f45005f);
            this.f45005f = null;
            this.f45003d.i(3, bArr);
        }
    }

    public void m(char[] cArr) {
        if (cArr != null) {
            c(cArr, this.f45007h);
            this.f45007h = null;
            this.f45003d.j(1, cArr);
        }
    }

    public void n(char[] cArr) {
        if (cArr != null) {
            c(cArr, this.f45008i);
            this.f45008i = null;
            this.f45003d.j(3, cArr);
        }
    }

    public void o(char[] cArr) {
        if (cArr != null) {
            c(cArr, this.f45006g);
            this.f45006g = null;
            this.f45003d.j(0, cArr);
        }
    }

    public n p() {
        return this.f45004e;
    }
}
