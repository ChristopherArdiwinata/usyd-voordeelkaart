package kt;

import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;
import kt.a0;
import rt.b;

/* JADX INFO: compiled from: ChaCha20Poly1305ProtoSerialization.java */
/* JADX INFO: loaded from: classes4.dex */
final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final yt.a f45512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final rt.k<a0, rt.p> f45513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final rt.j<rt.p> f45514c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final rt.c<y, rt.o> f45515d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final rt.b<rt.o> f45516e;

    /* JADX INFO: compiled from: ChaCha20Poly1305ProtoSerialization.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f45517a;

        static {
            int[] iArr = new int[wt.i0.values().length];
            f45517a = iArr;
            try {
                iArr[wt.i0.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f45517a[wt.i0.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f45517a[wt.i0.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f45517a[wt.i0.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        yt.a aVarE = rt.s.e("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
        f45512a = aVarE;
        f45513b = rt.k.a(new j(), a0.class, rt.p.class);
        f45514c = rt.j.a(new k(), aVarE, rt.p.class);
        f45515d = rt.c.a(new l(), y.class, rt.o.class);
        f45516e = rt.b.a(new b.InterfaceC1034b() { // from class: kt.b0
            @Override // rt.b.InterfaceC1034b
            public final jt.g a(rt.q qVar, jt.y yVar) {
                return c0.b((rt.o) qVar, yVar);
            }
        }, aVarE, rt.o.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static y b(rt.o oVar, jt.y yVar) throws GeneralSecurityException {
        if (!oVar.f().equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key")) {
            throw new IllegalArgumentException("Wrong type URL in call to ChaCha20Poly1305Parameters.parseParameters");
        }
        try {
            wt.r rVarT = wt.r.T(oVar.g(), com.google.crypto.tink.shaded.protobuf.o.b());
            if (rVarT.R() == 0) {
                return y.a(e(oVar.e()), yt.b.a(rVarT.Q().t(), jt.y.b(yVar)), oVar.c());
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("Parsing ChaCha20Poly1305Key failed");
        }
    }

    public static void c() throws GeneralSecurityException {
        d(rt.i.a());
    }

    public static void d(rt.i iVar) throws GeneralSecurityException {
        iVar.h(f45513b);
        iVar.g(f45514c);
        iVar.f(f45515d);
        iVar.e(f45516e);
    }

    private static a0.a e(wt.i0 i0Var) throws GeneralSecurityException {
        int i11 = a.f45517a[i0Var.ordinal()];
        if (i11 == 1) {
            return a0.a.f45508b;
        }
        if (i11 == 2 || i11 == 3) {
            return a0.a.f45509c;
        }
        if (i11 == 4) {
            return a0.a.f45510d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + i0Var.getNumber());
    }
}
