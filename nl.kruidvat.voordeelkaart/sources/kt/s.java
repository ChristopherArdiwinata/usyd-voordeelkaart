package kt;

import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;
import kt.q;
import rt.b;

/* JADX INFO: compiled from: AesGcmProtoSerialization.java */
/* JADX INFO: loaded from: classes4.dex */
final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final yt.a f45592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final rt.k<q, rt.p> f45593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final rt.j<rt.p> f45594c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final rt.c<o, rt.o> f45595d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final rt.b<rt.o> f45596e;

    /* JADX INFO: compiled from: AesGcmProtoSerialization.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f45597a;

        static {
            int[] iArr = new int[wt.i0.values().length];
            f45597a = iArr;
            try {
                iArr[wt.i0.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f45597a[wt.i0.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f45597a[wt.i0.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f45597a[wt.i0.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        yt.a aVarE = rt.s.e("type.googleapis.com/google.crypto.tink.AesGcmKey");
        f45592a = aVarE;
        f45593b = rt.k.a(new j(), q.class, rt.p.class);
        f45594c = rt.j.a(new k(), aVarE, rt.p.class);
        f45595d = rt.c.a(new l(), o.class, rt.o.class);
        f45596e = rt.b.a(new b.InterfaceC1034b() { // from class: kt.r
            @Override // rt.b.InterfaceC1034b
            public final jt.g a(rt.q qVar, jt.y yVar) {
                return s.b((rt.o) qVar, yVar);
            }
        }, aVarE, rt.o.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static o b(rt.o oVar, jt.y yVar) throws GeneralSecurityException {
        if (!oVar.f().equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesGcmParameters.parseParameters");
        }
        try {
            wt.l lVarT = wt.l.T(oVar.g(), com.google.crypto.tink.shaded.protobuf.o.b());
            if (lVarT.R() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return o.a().e(q.a().c(lVarT.Q().size()).b(12).d(16).e(e(oVar.e())).a()).d(yt.b.a(lVarT.Q().t(), jt.y.b(yVar))).c(oVar.c()).a();
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("Parsing AesGcmKey failed");
        }
    }

    public static void c() throws GeneralSecurityException {
        d(rt.i.a());
    }

    public static void d(rt.i iVar) throws GeneralSecurityException {
        iVar.h(f45593b);
        iVar.g(f45594c);
        iVar.f(f45595d);
        iVar.e(f45596e);
    }

    private static q.c e(wt.i0 i0Var) throws GeneralSecurityException {
        int i11 = a.f45597a[i0Var.ordinal()];
        if (i11 == 1) {
            return q.c.f45588b;
        }
        if (i11 == 2 || i11 == 3) {
            return q.c.f45589c;
        }
        if (i11 == 4) {
            return q.c.f45590d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + i0Var.getNumber());
    }
}
