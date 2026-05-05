package rt;

import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.List;
import jt.v;
import ut.b;
import ut.c;
import wt.z;

/* JADX INFO: compiled from: MonitoringUtil.java */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b.a f66258a = new b(null);

    /* JADX INFO: compiled from: MonitoringUtil.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f66259a;

        static {
            int[] iArr = new int[z.values().length];
            f66259a = iArr;
            try {
                iArr[z.ENABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f66259a[z.DISABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f66259a[z.DESTROYED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: MonitoringUtil.java */
    private static class b implements b.a {
        private b() {
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // ut.b.a
        public void b() {
        }

        @Override // ut.b.a
        public void a(int i11, long j11) {
        }
    }

    public static <P> ut.c a(v<P> vVar) {
        c.b bVarA = ut.c.a();
        bVarA.d(vVar.d());
        Iterator<List<v.c<P>>> it = vVar.c().iterator();
        while (it.hasNext()) {
            for (v.c<P> cVar : it.next()) {
                bVarA.a(c(cVar.h()), cVar.d(), b(cVar.e()), cVar.f().name());
            }
        }
        if (vVar.e() != null) {
            bVarA.e(vVar.e().d());
        }
        try {
            return bVarA.b();
        } catch (GeneralSecurityException e11) {
            throw new IllegalStateException(e11);
        }
    }

    private static String b(String str) {
        return !str.startsWith("type.googleapis.com/google.crypto.") ? str : str.substring(34);
    }

    private static jt.k c(z zVar) {
        int i11 = a.f66259a[zVar.ordinal()];
        if (i11 == 1) {
            return jt.k.f42686b;
        }
        if (i11 == 2) {
            return jt.k.f42687c;
        }
        if (i11 == 3) {
            return jt.k.f42688d;
        }
        throw new IllegalStateException("Unknown key status");
    }
}
