package st;

import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;
import jt.y;
import rt.b;
import rt.s;
import st.l;
import wt.i0;
import wt.u;
import wt.v;

/* JADX INFO: compiled from: HmacProtoSerialization.java */
/* JADX INFO: loaded from: classes4.dex */
final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final yt.a f69433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final rt.k<l, rt.p> f69434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final rt.j<rt.p> f69435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final rt.c<i, rt.o> f69436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final rt.b<rt.o> f69437e;

    /* JADX INFO: compiled from: HmacProtoSerialization.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f69438a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f69439b;

        static {
            int[] iArr = new int[i0.values().length];
            f69439b = iArr;
            try {
                iArr[i0.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f69439b[i0.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f69439b[i0.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f69439b[i0.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[u.values().length];
            f69438a = iArr2;
            try {
                iArr2[u.SHA1.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f69438a[u.SHA224.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f69438a[u.SHA256.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f69438a[u.SHA384.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f69438a[u.SHA512.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    static {
        yt.a aVarE = s.e("type.googleapis.com/google.crypto.tink.HmacKey");
        f69433a = aVarE;
        f69434b = rt.k.a(new kt.j(), l.class, rt.p.class);
        f69435c = rt.j.a(new kt.k(), aVarE, rt.p.class);
        f69436d = rt.c.a(new kt.l(), i.class, rt.o.class);
        f69437e = rt.b.a(new b.InterfaceC1034b() { // from class: st.m
            @Override // rt.b.InterfaceC1034b
            public final jt.g a(rt.q qVar, y yVar) {
                return n.b((rt.o) qVar, yVar);
            }
        }, aVarE, rt.o.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static i b(rt.o oVar, y yVar) throws GeneralSecurityException {
        if (!oVar.f().equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to HmacProtoSerialization.parseKey");
        }
        try {
            v vVarW = v.W(oVar.g(), com.google.crypto.tink.shaded.protobuf.o.b());
            if (vVarW.U() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return i.c().e(l.a().c(vVarW.S().size()).d(vVarW.T().S()).b(e(vVarW.T().R())).e(f(oVar.e())).a()).d(yt.b.a(vVarW.S().t(), y.b(yVar))).c(oVar.c()).a();
        } catch (InvalidProtocolBufferException | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing HmacKey failed");
        }
    }

    public static void c() throws GeneralSecurityException {
        d(rt.i.a());
    }

    public static void d(rt.i iVar) throws GeneralSecurityException {
        iVar.h(f69434b);
        iVar.g(f69435c);
        iVar.f(f69436d);
        iVar.e(f69437e);
    }

    private static l.c e(u uVar) throws GeneralSecurityException {
        int i11 = a.f69438a[uVar.ordinal()];
        if (i11 == 1) {
            return l.c.f69422b;
        }
        if (i11 == 2) {
            return l.c.f69423c;
        }
        if (i11 == 3) {
            return l.c.f69424d;
        }
        if (i11 == 4) {
            return l.c.f69425e;
        }
        if (i11 == 5) {
            return l.c.f69426f;
        }
        throw new GeneralSecurityException("Unable to parse HashType: " + uVar.getNumber());
    }

    private static l.d f(i0 i0Var) throws GeneralSecurityException {
        int i11 = a.f69439b[i0Var.ordinal()];
        if (i11 == 1) {
            return l.d.f69428b;
        }
        if (i11 == 2) {
            return l.d.f69429c;
        }
        if (i11 == 3) {
            return l.d.f69430d;
        }
        if (i11 == 4) {
            return l.d.f69431e;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + i0Var.getNumber());
    }
}
