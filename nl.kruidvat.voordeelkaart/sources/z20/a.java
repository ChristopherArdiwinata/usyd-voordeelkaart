package z20;

import f20.e;
import f20.f;
import f20.h;
import f20.i;
import f20.j;
import f20.k;
import f20.l;
import f20.m;
import f20.n;
import f20.o;
import f20.p;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.WeakHashMap;
import l20.g;
import o20.e0;
import o20.q;
import o20.r;

/* JADX INFO: compiled from: LegacyPDFStreamEngine.java */
/* JADX INFO: loaded from: classes5.dex */
class a extends d20.b {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final p20.d f91373n;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f91374j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private g f91375k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private a30.c f91376l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Map<g20.d, Float> f91377m = new WeakHashMap();

    static {
        InputStream resourceAsStream;
        try {
            if (c20.b.c()) {
                resourceAsStream = c20.b.a("com/tom_roush/pdfbox/resources/glyphlist/additional.txt");
            } else {
                resourceAsStream = p20.d.class.getResourceAsStream("/com/tom_roush/pdfbox/resources/glyphlist/additional.txt");
            }
            f91373n = new p20.d(p20.d.a(), resourceAsStream);
            resourceAsStream.close();
        } catch (IOException e11) {
            throw new RuntimeException(e11);
        }
    }

    a() throws IOException {
        a(new f20.a());
        a(new com.tom_roush.pdfbox.contentstream.operator.state.a());
        a(new e20.a());
        a(new f20.b());
        a(new com.tom_roush.pdfbox.contentstream.operator.state.d());
        a(new com.tom_roush.pdfbox.contentstream.operator.state.c());
        a(new com.tom_roush.pdfbox.contentstream.operator.state.b());
        a(new e());
        a(new f());
        a(new f20.c());
        a(new f20.d());
        a(new f20.g());
        a(new m());
        a(new n());
        a(new i());
        a(new com.tom_roush.pdfbox.contentstream.operator.state.e());
        a(new j());
        a(new k());
        a(new l());
        a(new h());
        a(new o());
        a(new p());
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0058  */
    @Override // d20.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void F(a30.c r18, o20.q r19, int r20, java.lang.String r21, a30.e r22) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z20.a.F(a30.c, o20.q, int, java.lang.String, a30.e):void");
    }

    protected float L(q qVar) throws IOException {
        z10.a aVarF = qVar.f();
        if (aVarF.c() < -32768.0f) {
            aVarF.g(-(aVarF.c() + 65536.0f));
        }
        float fA = aVarF.a() / 2.0f;
        r rVarD = qVar.d();
        if (rVarD != null) {
            float fC = rVarD.c();
            if (Float.compare(fC, 0.0f) != 0 && (fC < fA || Float.compare(fA, 0.0f) == 0)) {
                fA = fC;
            }
            float fA2 = rVarD.a();
            float fD = rVarD.d();
            if (fC > fA2 && fA2 > 0.0f && fD < 0.0f) {
                float f11 = (fA2 - fD) / 2.0f;
                if (f11 < fA || Float.compare(fA, 0.0f) == 0) {
                    fA = f11;
                }
            }
        }
        return qVar instanceof e0 ? qVar.e().w(0.0f, fA).y : fA / 1000.0f;
    }

    protected void M(c cVar) {
        throw null;
    }

    @Override // d20.b
    public void s(k20.d dVar) throws IOException {
        this.f91374j = dVar.i();
        g gVarG = dVar.g();
        this.f91375k = gVarG;
        if (gVarG.d() == 0.0f && this.f91375k.e() == 0.0f) {
            this.f91376l = null;
        } else {
            this.f91376l = a30.c.o(-this.f91375k.d(), -this.f91375k.e());
        }
        super.s(dVar);
    }
}
