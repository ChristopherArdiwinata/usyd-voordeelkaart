package kt;

import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;
import kt.i;
import rt.b;

/* JADX INFO: compiled from: AesEaxProtoSerialization.java */
/* JADX INFO: loaded from: classes4.dex */
final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final yt.a f45566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final rt.k<i, rt.p> f45567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final rt.j<rt.p> f45568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final rt.c<g, rt.o> f45569d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final rt.b<rt.o> f45570e;

    /* JADX INFO: compiled from: AesEaxProtoSerialization.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f45571a;

        static {
            int[] iArr = new int[wt.i0.values().length];
            f45571a = iArr;
            try {
                iArr[wt.i0.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f45571a[wt.i0.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f45571a[wt.i0.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f45571a[wt.i0.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        yt.a aVarE = rt.s.e("type.googleapis.com/google.crypto.tink.AesEaxKey");
        f45566a = aVarE;
        f45567b = rt.k.a(new j(), i.class, rt.p.class);
        f45568c = rt.j.a(new k(), aVarE, rt.p.class);
        f45569d = rt.c.a(new l(), g.class, rt.o.class);
        f45570e = rt.b.a(new b.InterfaceC1034b() { // from class: kt.m
            @Override // rt.b.InterfaceC1034b
            public final jt.g a(rt.q qVar, jt.y yVar) {
                return n.b((rt.o) qVar, yVar);
            }
        }, aVarE, rt.o.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static g b(rt.o oVar, jt.y yVar) throws GeneralSecurityException {
        if (!oVar.f().equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesEaxParameters.parseParameters");
        }
        try {
            wt.i iVarV = wt.i.V(oVar.g(), com.google.crypto.tink.shaded.protobuf.o.b());
            if (iVarV.T() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return g.a().e(i.a().c(iVarV.R().size()).b(iVarV.S().Q()).d(16).e(e(oVar.e())).a()).d(yt.b.a(iVarV.R().t(), jt.y.b(yVar))).c(oVar.c()).a();
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("Parsing AesEaxcKey failed");
        }
    }

    public static void c() throws GeneralSecurityException {
        d(rt.i.a());
    }

    public static void d(rt.i iVar) throws GeneralSecurityException {
        iVar.h(f45567b);
        iVar.g(f45568c);
        iVar.f(f45569d);
        iVar.e(f45570e);
    }

    private static i.c e(wt.i0 i0Var) throws GeneralSecurityException {
        int i11 = a.f45571a[i0Var.ordinal()];
        if (i11 == 1) {
            return i.c.f45551b;
        }
        if (i11 == 2 || i11 == 3) {
            return i.c.f45552c;
        }
        if (i11 == 4) {
            return i.c.f45553d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + i0Var.getNumber());
    }
}
