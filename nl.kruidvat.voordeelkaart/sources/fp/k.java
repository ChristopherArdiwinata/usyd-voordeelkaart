package fp;

import com.fasterxml.jackson.databind.JsonMappingException;
import java.util.Arrays;
import ro.a0;

/* JADX INFO: compiled from: PropertySerializerMap.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final boolean f30587a;

    /* JADX INFO: compiled from: PropertySerializerMap.java */
    private static final class a extends k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class<?> f30588b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Class<?> f30589c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ro.o<Object> f30590d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final ro.o<Object> f30591e;

        public a(k kVar, Class<?> cls, ro.o<Object> oVar, Class<?> cls2, ro.o<Object> oVar2) {
            super(kVar);
            this.f30588b = cls;
            this.f30590d = oVar;
            this.f30589c = cls2;
            this.f30591e = oVar2;
        }

        @Override // fp.k
        public k i(Class<?> cls, ro.o<Object> oVar) {
            return new c(this, new f[]{new f(this.f30588b, this.f30590d), new f(this.f30589c, this.f30591e), new f(cls, oVar)});
        }

        @Override // fp.k
        public ro.o<Object> j(Class<?> cls) {
            if (cls == this.f30588b) {
                return this.f30590d;
            }
            if (cls == this.f30589c) {
                return this.f30591e;
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: PropertySerializerMap.java */
    private static final class b extends k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f30592b = new b(false);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f30593c = new b(true);

        protected b(boolean z11) {
            super(z11);
        }

        @Override // fp.k
        public k i(Class<?> cls, ro.o<Object> oVar) {
            return new e(this, cls, oVar);
        }

        @Override // fp.k
        public ro.o<Object> j(Class<?> cls) {
            return null;
        }
    }

    /* JADX INFO: compiled from: PropertySerializerMap.java */
    private static final class c extends k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final f[] f30594b;

        public c(k kVar, f[] fVarArr) {
            super(kVar);
            this.f30594b = fVarArr;
        }

        @Override // fp.k
        public k i(Class<?> cls, ro.o<Object> oVar) {
            f[] fVarArr = this.f30594b;
            int length = fVarArr.length;
            if (length == 8) {
                return this.f30587a ? new e(this, cls, oVar) : this;
            }
            f[] fVarArr2 = (f[]) Arrays.copyOf(fVarArr, length + 1);
            fVarArr2[length] = new f(cls, oVar);
            return new c(this, fVarArr2);
        }

        @Override // fp.k
        public ro.o<Object> j(Class<?> cls) {
            f[] fVarArr = this.f30594b;
            f fVar = fVarArr[0];
            if (fVar.f30599a == cls) {
                return fVar.f30600b;
            }
            f fVar2 = fVarArr[1];
            if (fVar2.f30599a == cls) {
                return fVar2.f30600b;
            }
            f fVar3 = fVarArr[2];
            if (fVar3.f30599a == cls) {
                return fVar3.f30600b;
            }
            switch (fVarArr.length) {
                case 8:
                    f fVar4 = fVarArr[7];
                    if (fVar4.f30599a == cls) {
                        return fVar4.f30600b;
                    }
                case 7:
                    f fVar5 = fVarArr[6];
                    if (fVar5.f30599a == cls) {
                        return fVar5.f30600b;
                    }
                case 6:
                    f fVar6 = fVarArr[5];
                    if (fVar6.f30599a == cls) {
                        return fVar6.f30600b;
                    }
                case 5:
                    f fVar7 = fVarArr[4];
                    if (fVar7.f30599a == cls) {
                        return fVar7.f30600b;
                    }
                case 4:
                    f fVar8 = fVarArr[3];
                    if (fVar8.f30599a == cls) {
                        return fVar8.f30600b;
                    }
                    return null;
                default:
                    return null;
            }
        }
    }

    /* JADX INFO: compiled from: PropertySerializerMap.java */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ro.o<Object> f30595a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final k f30596b;

        public d(ro.o<Object> oVar, k kVar) {
            this.f30595a = oVar;
            this.f30596b = kVar;
        }
    }

    /* JADX INFO: compiled from: PropertySerializerMap.java */
    private static final class e extends k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class<?> f30597b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ro.o<Object> f30598c;

        public e(k kVar, Class<?> cls, ro.o<Object> oVar) {
            super(kVar);
            this.f30597b = cls;
            this.f30598c = oVar;
        }

        @Override // fp.k
        public k i(Class<?> cls, ro.o<Object> oVar) {
            return new a(this, this.f30597b, this.f30598c, cls, oVar);
        }

        @Override // fp.k
        public ro.o<Object> j(Class<?> cls) {
            if (cls == this.f30597b) {
                return this.f30598c;
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: PropertySerializerMap.java */
    private static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<?> f30599a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ro.o<Object> f30600b;

        public f(Class<?> cls, ro.o<Object> oVar) {
            this.f30599a = cls;
            this.f30600b = oVar;
        }
    }

    protected k(boolean z11) {
        this.f30587a = z11;
    }

    public static k c() {
        return b.f30592b;
    }

    public final d a(Class<?> cls, ro.o<Object> oVar) {
        return new d(oVar, i(cls, oVar));
    }

    public final d b(ro.k kVar, ro.o<Object> oVar) {
        return new d(oVar, i(kVar.q(), oVar));
    }

    public final d d(Class<?> cls, a0 a0Var, ro.d dVar) throws JsonMappingException {
        ro.o<Object> oVarJ = a0Var.J(cls, dVar);
        return new d(oVarJ, i(cls, oVarJ));
    }

    public final d e(Class<?> cls, a0 a0Var, ro.d dVar) throws JsonMappingException {
        ro.o<Object> oVarO = a0Var.O(cls, dVar);
        return new d(oVarO, i(cls, oVarO));
    }

    public final d f(ro.k kVar, a0 a0Var, ro.d dVar) throws JsonMappingException {
        ro.o<Object> oVarP = a0Var.P(kVar, dVar);
        return new d(oVarP, i(kVar.q(), oVarP));
    }

    public final d g(Class<?> cls, a0 a0Var, ro.d dVar) throws JsonMappingException {
        ro.o<Object> oVarH = a0Var.H(cls, dVar);
        return new d(oVarH, i(cls, oVarH));
    }

    public final d h(ro.k kVar, a0 a0Var, ro.d dVar) throws JsonMappingException {
        ro.o<Object> oVarI = a0Var.I(kVar, dVar);
        return new d(oVarI, i(kVar.q(), oVarI));
    }

    public abstract k i(Class<?> cls, ro.o<Object> oVar);

    public abstract ro.o<Object> j(Class<?> cls);

    protected k(k kVar) {
        this.f30587a = kVar.f30587a;
    }
}
