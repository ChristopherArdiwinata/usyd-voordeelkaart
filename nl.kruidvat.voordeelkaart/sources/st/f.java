package st;

import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;
import jt.y;
import rt.b;
import rt.s;
import st.d;
import wt.i0;

/* JADX INFO: compiled from: AesCmacProtoSerialization.java */
/* JADX INFO: loaded from: classes4.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final yt.a f69396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final rt.k<d, rt.p> f69397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final rt.j<rt.p> f69398c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final rt.c<st.a, rt.o> f69399d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final rt.b<rt.o> f69400e;

    /* JADX INFO: compiled from: AesCmacProtoSerialization.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f69401a;

        static {
            int[] iArr = new int[i0.values().length];
            f69401a = iArr;
            try {
                iArr[i0.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f69401a[i0.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f69401a[i0.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f69401a[i0.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        yt.a aVarE = s.e("type.googleapis.com/google.crypto.tink.AesCmacKey");
        f69396a = aVarE;
        f69397b = rt.k.a(new kt.j(), d.class, rt.p.class);
        f69398c = rt.j.a(new kt.k(), aVarE, rt.p.class);
        f69399d = rt.c.a(new kt.l(), st.a.class, rt.o.class);
        f69400e = rt.b.a(new b.InterfaceC1034b() { // from class: st.e
            @Override // rt.b.InterfaceC1034b
            public final jt.g a(rt.q qVar, y yVar) {
                return f.b((rt.o) qVar, yVar);
            }
        }, aVarE, rt.o.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static st.a b(rt.o oVar, y yVar) throws GeneralSecurityException {
        if (!oVar.f().equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesCmacParameters.parseParameters");
        }
        try {
            wt.a aVarV = wt.a.V(oVar.g(), com.google.crypto.tink.shaded.protobuf.o.b());
            if (aVarV.T() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return st.a.c().e(d.a().b(aVarV.R().size()).c(aVarV.S().Q()).d(e(oVar.e())).a()).c(yt.b.a(aVarV.R().t(), y.b(yVar))).d(oVar.c()).a();
        } catch (InvalidProtocolBufferException | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing AesCmacKey failed");
        }
    }

    public static void c() throws GeneralSecurityException {
        d(rt.i.a());
    }

    public static void d(rt.i iVar) throws GeneralSecurityException {
        iVar.h(f69397b);
        iVar.g(f69398c);
        iVar.f(f69399d);
        iVar.e(f69400e);
    }

    private static d.c e(i0 i0Var) throws GeneralSecurityException {
        int i11 = a.f69401a[i0Var.ordinal()];
        if (i11 == 1) {
            return d.c.f69391b;
        }
        if (i11 == 2) {
            return d.c.f69392c;
        }
        if (i11 == 3) {
            return d.c.f69393d;
        }
        if (i11 == 4) {
            return d.c.f69394e;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + i0Var.getNumber());
    }
}
