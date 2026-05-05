package to;

import java.io.Serializable;

/* JADX INFO: compiled from: DatatypeFeatures.java */
/* JADX INFO: loaded from: classes4.dex */
public class l implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f74017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f74018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f74019c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f74020d;

    /* JADX INFO: compiled from: DatatypeFeatures.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final l f74021a = new l(a(n.values()), 0, a(p.values()), 0);

        /* JADX WARN: Incorrect types in method signature: <F:Ljava/lang/Enum<TF;>;:Lqo/h;>([TF;)I */
        /* JADX WARN: Multi-variable type inference failed */
        private static int a(Enum[] enumArr) {
            int iB = 0;
            for (p pVar : enumArr) {
                if (pVar.a()) {
                    iB |= pVar.b();
                }
            }
            return iB;
        }

        public static l b() {
            return f74021a;
        }
    }

    protected l(int i11, int i12, int i13, int i14) {
        this.f74017a = i11;
        this.f74019c = i12;
        this.f74018b = i13;
        this.f74020d = i14;
    }

    public static l a() {
        return a.b();
    }

    public boolean b(k kVar) {
        int iD = kVar.d();
        if (iD == 0) {
            return kVar.c(this.f74017a);
        }
        if (iD == 1) {
            return kVar.c(this.f74018b);
        }
        qo.r.a();
        return false;
    }

    public boolean c(k kVar) {
        int iD = kVar.d();
        if (iD == 0) {
            return kVar.c(this.f74019c);
        }
        if (iD == 1) {
            return kVar.c(this.f74020d);
        }
        qo.r.a();
        return false;
    }
}
