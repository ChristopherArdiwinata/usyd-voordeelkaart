package kt;

import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;
import kt.v;
import rt.b;

/* JADX INFO: compiled from: AesGcmSivProtoSerialization.java */
/* JADX INFO: loaded from: classes4.dex */
final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final yt.a f45614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final rt.k<v, rt.p> f45615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final rt.j<rt.p> f45616c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final rt.c<t, rt.o> f45617d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final rt.b<rt.o> f45618e;

    /* JADX INFO: compiled from: AesGcmSivProtoSerialization.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f45619a;

        static {
            int[] iArr = new int[wt.i0.values().length];
            f45619a = iArr;
            try {
                iArr[wt.i0.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f45619a[wt.i0.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f45619a[wt.i0.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f45619a[wt.i0.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        yt.a aVarE = rt.s.e("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
        f45614a = aVarE;
        f45615b = rt.k.a(new j(), v.class, rt.p.class);
        f45616c = rt.j.a(new k(), aVarE, rt.p.class);
        f45617d = rt.c.a(new l(), t.class, rt.o.class);
        f45618e = rt.b.a(new b.InterfaceC1034b() { // from class: kt.w
            @Override // rt.b.InterfaceC1034b
            public final jt.g a(rt.q qVar, jt.y yVar) {
                return x.b((rt.o) qVar, yVar);
            }
        }, aVarE, rt.o.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static t b(rt.o oVar, jt.y yVar) throws GeneralSecurityException {
        if (!oVar.f().equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesGcmSivParameters.parseParameters");
        }
        try {
            wt.n nVarT = wt.n.T(oVar.g(), com.google.crypto.tink.shaded.protobuf.o.b());
            if (nVarT.R() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return t.a().e(v.a().b(nVarT.Q().size()).c(e(oVar.e())).a()).d(yt.b.a(nVarT.Q().t(), jt.y.b(yVar))).c(oVar.c()).a();
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("Parsing AesGcmSivKey failed");
        }
    }

    public static void c() throws GeneralSecurityException {
        d(rt.i.a());
    }

    public static void d(rt.i iVar) throws GeneralSecurityException {
        iVar.h(f45615b);
        iVar.g(f45616c);
        iVar.f(f45617d);
        iVar.e(f45618e);
    }

    private static v.c e(wt.i0 i0Var) throws GeneralSecurityException {
        int i11 = a.f45619a[i0Var.ordinal()];
        if (i11 == 1) {
            return v.c.f45610b;
        }
        if (i11 == 2 || i11 == 3) {
            return v.c.f45611c;
        }
        if (i11 == 4) {
            return v.c.f45612d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + i0Var.getNumber());
    }
}
