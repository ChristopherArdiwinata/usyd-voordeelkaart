package kt;

import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;
import kt.i0;
import rt.b;

/* JADX INFO: compiled from: XChaCha20Poly1305ProtoSerialization.java */
/* JADX INFO: loaded from: classes4.dex */
final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final yt.a f45560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final rt.k<i0, rt.p> f45561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final rt.j<rt.p> f45562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final rt.c<g0, rt.o> f45563d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final rt.b<rt.o> f45564e;

    /* JADX INFO: compiled from: XChaCha20Poly1305ProtoSerialization.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f45565a;

        static {
            int[] iArr = new int[wt.i0.values().length];
            f45565a = iArr;
            try {
                iArr[wt.i0.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f45565a[wt.i0.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f45565a[wt.i0.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f45565a[wt.i0.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        yt.a aVarE = rt.s.e("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
        f45560a = aVarE;
        f45561b = rt.k.a(new j(), i0.class, rt.p.class);
        f45562c = rt.j.a(new k(), aVarE, rt.p.class);
        f45563d = rt.c.a(new l(), g0.class, rt.o.class);
        f45564e = rt.b.a(new b.InterfaceC1034b() { // from class: kt.j0
            @Override // rt.b.InterfaceC1034b
            public final jt.g a(rt.q qVar, jt.y yVar) {
                return k0.b((rt.o) qVar, yVar);
            }
        }, aVarE, rt.o.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static g0 b(rt.o oVar, jt.y yVar) throws GeneralSecurityException {
        if (!oVar.f().equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
            throw new IllegalArgumentException("Wrong type URL in call to XChaCha20Poly1305Parameters.parseParameters");
        }
        try {
            wt.k0 k0VarT = wt.k0.T(oVar.g(), com.google.crypto.tink.shaded.protobuf.o.b());
            if (k0VarT.R() == 0) {
                return g0.a(e(oVar.e()), yt.b.a(k0VarT.Q().t(), jt.y.b(yVar)), oVar.c());
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("Parsing XChaCha20Poly1305Key failed");
        }
    }

    public static void c() throws GeneralSecurityException {
        d(rt.i.a());
    }

    public static void d(rt.i iVar) throws GeneralSecurityException {
        iVar.h(f45561b);
        iVar.g(f45562c);
        iVar.f(f45563d);
        iVar.e(f45564e);
    }

    private static i0.a e(wt.i0 i0Var) throws GeneralSecurityException {
        int i11 = a.f45565a[i0Var.ordinal()];
        if (i11 == 1) {
            return i0.a.f45556b;
        }
        if (i11 == 2 || i11 == 3) {
            return i0.a.f45557c;
        }
        if (i11 == 4) {
            return i0.a.f45558d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + i0Var.getNumber());
    }
}
