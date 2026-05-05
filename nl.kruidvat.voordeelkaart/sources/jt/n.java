package jt;

import com.google.crypto.tink.internal.TinkBugException;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import jt.v;
import wt.c0;
import wt.d0;
import wt.i0;

/* JADX INFO: compiled from: KeysetHandle.java */
/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c0 f42693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<b> f42694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ut.a f42695c = ut.a.f76478b;

    /* JADX INFO: compiled from: KeysetHandle.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f42696a;

        static {
            int[] iArr = new int[wt.z.values().length];
            f42696a = iArr;
            try {
                iArr[wt.z.ENABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f42696a[wt.z.DISABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f42696a[wt.z.DESTROYED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: KeysetHandle.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final g f42697a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final k f42698b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f42699c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f42700d;

        /* synthetic */ b(g gVar, k kVar, int i11, boolean z11, a aVar) {
            this(gVar, kVar, i11, z11);
        }

        public g a() {
            return this.f42697a;
        }

        private b(g gVar, k kVar, int i11, boolean z11) {
            this.f42697a = gVar;
            this.f42698b = kVar;
            this.f42699c = i11;
            this.f42700d = z11;
        }
    }

    private n(c0 c0Var, List<b> list) {
        this.f42693a = c0Var;
        this.f42694b = list;
    }

    private static void a(wt.t tVar) throws GeneralSecurityException {
        if (tVar == null || tVar.Q().size() == 0) {
            throw new GeneralSecurityException("empty keyset");
        }
    }

    private static void b(c0 c0Var) throws GeneralSecurityException {
        if (c0Var == null || c0Var.T() <= 0) {
            throw new GeneralSecurityException("empty keyset");
        }
    }

    private static c0 c(wt.t tVar, jt.a aVar, byte[] bArr) throws GeneralSecurityException {
        try {
            c0 c0VarY = c0.Y(aVar.b(tVar.Q().t(), bArr), com.google.crypto.tink.shaded.protobuf.o.b());
            b(c0VarY);
            return c0VarY;
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("invalid keyset, corrupted key material");
        }
    }

    private static wt.t d(c0 c0Var, jt.a aVar, byte[] bArr) throws GeneralSecurityException {
        byte[] bArrA = aVar.a(c0Var.toByteArray(), bArr);
        try {
            if (c0.Y(aVar.b(bArrA, bArr), com.google.crypto.tink.shaded.protobuf.o.b()).equals(c0Var)) {
                return wt.t.R().s(com.google.crypto.tink.shaded.protobuf.h.f(bArrA)).t(z.b(c0Var)).build();
            }
            throw new GeneralSecurityException("cannot encrypt keyset");
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("invalid keyset, corrupted key material");
        }
    }

    static final n e(c0 c0Var) throws GeneralSecurityException {
        b(c0Var);
        return new n(c0Var, f(c0Var));
    }

    private static List<b> f(c0 c0Var) {
        ArrayList arrayList = new ArrayList(c0Var.T());
        for (c0.c cVar : c0Var.U()) {
            int iT = cVar.T();
            try {
                arrayList.add(new b(rt.i.a().d(q(cVar), f.a()), m(cVar.V()), iT, iT == c0Var.V(), null));
            } catch (GeneralSecurityException unused) {
                arrayList.add(null);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    private <B> B g(g gVar, Class<B> cls) throws GeneralSecurityException {
        try {
            return (B) x.c(gVar, cls);
        } catch (GeneralSecurityException unused) {
            return null;
        }
    }

    private static <B> B j(c0.c cVar, Class<B> cls) throws GeneralSecurityException {
        try {
            return (B) x.g(cVar.S(), cls);
        } catch (GeneralSecurityException e11) {
            if (e11.getMessage().contains("No key manager found for key type ") || e11.getMessage().contains(" not supported by key manager of type ")) {
                return null;
            }
            throw e11;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <B, P> P l(Class<P> cls, Class<B> cls2) throws GeneralSecurityException {
        z.d(this.f42693a);
        v.b bVarJ = v.j(cls2);
        bVarJ.e(this.f42695c);
        for (int i11 = 0; i11 < p(); i11++) {
            c0.c cVarS = this.f42693a.S(i11);
            if (cVarS.V().equals(wt.z.ENABLED)) {
                Object objJ = j(cVarS, cls2);
                Object objG = this.f42694b.get(i11) != null ? g(this.f42694b.get(i11).a(), cls2) : null;
                if (cVarS.T() == this.f42693a.V()) {
                    bVarJ.b(objG, objJ, cVarS);
                } else {
                    bVarJ.a(objG, objJ, cVarS);
                }
            }
        }
        return (P) x.o(bVarJ.d(), cls);
    }

    private static k m(wt.z zVar) throws GeneralSecurityException {
        int i11 = a.f42696a[zVar.ordinal()];
        if (i11 == 1) {
            return k.f42686b;
        }
        if (i11 == 2) {
            return k.f42687c;
        }
        if (i11 == 3) {
            return k.f42688d;
        }
        throw new GeneralSecurityException("Unknown key status");
    }

    public static final n n(p pVar, jt.a aVar) throws GeneralSecurityException, IOException {
        return o(pVar, aVar, new byte[0]);
    }

    public static final n o(p pVar, jt.a aVar, byte[] bArr) throws GeneralSecurityException, IOException {
        wt.t tVarA = pVar.a();
        a(tVarA);
        return e(c(tVarA, aVar, bArr));
    }

    private static rt.o q(c0.c cVar) {
        try {
            return rt.o.b(cVar.S().T(), cVar.S().U(), cVar.S().S(), cVar.U(), cVar.U() == i0.RAW ? null : Integer.valueOf(cVar.T()));
        } catch (GeneralSecurityException e11) {
            throw new TinkBugException("Creating a protokey serialization failed", e11);
        }
    }

    c0 h() {
        return this.f42693a;
    }

    public d0 i() {
        return z.b(this.f42693a);
    }

    public <P> P k(Class<P> cls) throws GeneralSecurityException {
        Class<?> clsD = x.d(cls);
        if (clsD != null) {
            return (P) l(cls, clsD);
        }
        throw new GeneralSecurityException("No wrapper found for " + cls.getName());
    }

    public int p() {
        return this.f42693a.T();
    }

    public void r(q qVar, jt.a aVar) throws GeneralSecurityException, IOException {
        s(qVar, aVar, new byte[0]);
    }

    public void s(q qVar, jt.a aVar, byte[] bArr) throws GeneralSecurityException, IOException {
        qVar.b(d(this.f42693a, aVar, bArr));
    }

    public String toString() {
        return i().toString();
    }
}
