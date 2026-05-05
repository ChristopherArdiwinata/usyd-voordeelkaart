package ag0;

import org.bouncycastle.asn1.j1;
import org.bouncycastle.cms.CMSException;

/* JADX INFO: loaded from: classes6.dex */
public interface v extends y {

    public static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f2301c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f2302d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f2303e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final a f2304f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final a f2305g;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f2306a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final wf0.a f2307b;

        static {
            org.bouncycastle.asn1.t tVar = rf0.a.L;
            j1 j1Var = j1.f58577b;
            f2301c = new a("HMacSHA1", new wf0.a(tVar, j1Var));
            f2302d = new a("HMacSHA224", new wf0.a(rf0.a.M, j1Var));
            f2303e = new a("HMacSHA256", new wf0.a(rf0.a.N, j1Var));
            f2304f = new a("HMacSHA384", new wf0.a(rf0.a.O, j1Var));
            f2305g = new a("HMacSHA512", new wf0.a(rf0.a.P, j1Var));
        }

        private a(String str, wf0.a aVar) {
            this.f2306a = str;
            this.f2307b = aVar;
        }

        public wf0.a a() {
            return this.f2307b;
        }
    }

    byte[] b(int i11, wf0.a aVar, int i12) throws CMSException;

    int d();

    c0 f(wf0.a aVar, wf0.a aVar2, byte[] bArr, byte[] bArr2) throws CMSException;
}
