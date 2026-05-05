package zx;

import com.adjust.sdk.Constants;
import com.google.re2j.PatternSyntaxException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayDeque;
import java.util.Map;
import java.util.Queue;
import zx.i;

/* JADX INFO: compiled from: RE2.java */
/* JADX INFO: loaded from: classes4.dex */
class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f93777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final l f93778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f93779c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f93780d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f93781e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f93782f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    byte[] f93783g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f93784h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f93785i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Queue<f> f93786j = new ArrayDeque();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<String, Integer> f93787k;

    private m(String str, l lVar, int i11, boolean z11) {
        this.f93777a = str;
        this.f93778b = lVar;
        this.f93780d = i11;
        this.f93779c = lVar.i();
        this.f93781e = z11;
    }

    static m a(String str, int i11, boolean z11) throws PatternSyntaxException {
        n nVarS = j.s(str, i11);
        int iB = nVarS.b();
        n nVarA = o.a(nVarS);
        l lVarE = d.e(nVarA);
        m mVar = new m(str, lVarE, iB, z11);
        StringBuilder sb2 = new StringBuilder();
        mVar.f93784h = lVarE.g(sb2);
        String string = sb2.toString();
        mVar.f93782f = string;
        try {
            mVar.f93783g = string.getBytes(Constants.ENCODING);
            if (!mVar.f93782f.isEmpty()) {
                mVar.f93785i = mVar.f93782f.codePointAt(0);
            }
            mVar.f93787k = nVarA.f93797i;
            return mVar;
        } catch (UnsupportedEncodingException unused) {
            throw new IllegalStateException("can't happen");
        }
    }

    private int[] b(g gVar, int i11, int i12, int i13) {
        f fVarC = c();
        fVarC.f(i13);
        int[] iArrK = fVarC.h(gVar, i11, i12) ? fVarC.k() : null;
        f(fVarC);
        return iArrK;
    }

    f c() {
        synchronized (this) {
            try {
                if (this.f93786j.isEmpty()) {
                    return new f(this);
                }
                return this.f93786j.remove();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    boolean d(i iVar, int i11, int i12, int i13, int[] iArr, int i14) {
        if (i11 > i12) {
            return false;
        }
        int[] iArrB = b(iVar.c() == i.a.UTF_16 ? g.d(iVar.b(), 0, i12) : g.e(iVar.a(), 0, i12), i11, i13, i14 * 2);
        if (iArrB == null) {
            return false;
        }
        if (iArr == null) {
            return true;
        }
        System.arraycopy(iArrB, 0, iArr, 0, iArrB.length);
        return true;
    }

    int e() {
        return this.f93780d;
    }

    synchronized void f(f fVar) {
        this.f93786j.add(fVar);
    }

    public String toString() {
        return this.f93777a;
    }
}
