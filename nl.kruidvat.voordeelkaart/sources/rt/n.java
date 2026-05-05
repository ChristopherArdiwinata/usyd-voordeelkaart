package rt;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import jt.v;
import jt.w;

/* JADX INFO: compiled from: PrimitiveRegistry.java */
/* JADX INFO: loaded from: classes4.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<c, l<?, ?>> f66277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<?>, w<?, ?>> f66278b;

    /* JADX INFO: compiled from: PrimitiveRegistry.java */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<?> f66281a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class<?> f66282b;

        public boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return cVar.f66281a.equals(this.f66281a) && cVar.f66282b.equals(this.f66282b);
        }

        public int hashCode() {
            return Objects.hash(this.f66281a, this.f66282b);
        }

        public String toString() {
            return this.f66281a.getSimpleName() + " with primitive type: " + this.f66282b.getSimpleName();
        }

        private c(Class<?> cls, Class<?> cls2) {
            this.f66281a = cls;
            this.f66282b = cls2;
        }
    }

    public Class<?> c(Class<?> cls) throws GeneralSecurityException {
        if (this.f66278b.containsKey(cls)) {
            return this.f66278b.get(cls).a();
        }
        throw new GeneralSecurityException("No input primitive class for " + cls + " available");
    }

    public <KeyT extends jt.g, PrimitiveT> PrimitiveT d(KeyT keyt, Class<PrimitiveT> cls) throws GeneralSecurityException {
        c cVar = new c(keyt.getClass(), cls);
        if (this.f66277a.containsKey(cVar)) {
            return (PrimitiveT) this.f66277a.get(cVar).a(keyt);
        }
        throw new GeneralSecurityException("No PrimitiveConstructor for " + cVar + " available");
    }

    public <InputPrimitiveT, WrapperPrimitiveT> WrapperPrimitiveT e(v<InputPrimitiveT> vVar, Class<WrapperPrimitiveT> cls) throws GeneralSecurityException {
        if (!this.f66278b.containsKey(cls)) {
            throw new GeneralSecurityException("No wrapper found for " + cls);
        }
        w<?, ?> wVar = this.f66278b.get(cls);
        if (vVar.g().equals(wVar.a()) && wVar.a().equals(vVar.g())) {
            return (WrapperPrimitiveT) wVar.b(vVar);
        }
        throw new GeneralSecurityException("Input primitive type of the wrapper doesn't match the type of primitives in the provided PrimitiveSet");
    }

    private n(b bVar) {
        this.f66277a = new HashMap(bVar.f66279a);
        this.f66278b = new HashMap(bVar.f66280b);
    }

    /* JADX INFO: compiled from: PrimitiveRegistry.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<c, l<?, ?>> f66279a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map<Class<?>, w<?, ?>> f66280b;

        public b() {
            this.f66279a = new HashMap();
            this.f66280b = new HashMap();
        }

        n c() {
            return new n(this);
        }

        public <KeyT extends jt.g, PrimitiveT> b d(l<KeyT, PrimitiveT> lVar) throws GeneralSecurityException {
            if (lVar == null) {
                throw new NullPointerException("primitive constructor must be non-null");
            }
            c cVar = new c(lVar.c(), lVar.d());
            if (!this.f66279a.containsKey(cVar)) {
                this.f66279a.put(cVar, lVar);
                return this;
            }
            l<?, ?> lVar2 = this.f66279a.get(cVar);
            if (lVar2.equals(lVar) && lVar.equals(lVar2)) {
                return this;
            }
            throw new GeneralSecurityException("Attempt to register non-equal PrimitiveConstructor object for already existing object of type: " + cVar);
        }

        public <InputPrimitiveT, WrapperPrimitiveT> b e(w<InputPrimitiveT, WrapperPrimitiveT> wVar) throws GeneralSecurityException {
            if (wVar == null) {
                throw new NullPointerException("wrapper must be non-null");
            }
            Class<WrapperPrimitiveT> clsC = wVar.c();
            if (!this.f66280b.containsKey(clsC)) {
                this.f66280b.put(clsC, wVar);
                return this;
            }
            w<?, ?> wVar2 = this.f66280b.get(clsC);
            if (wVar2.equals(wVar) && wVar.equals(wVar2)) {
                return this;
            }
            throw new GeneralSecurityException("Attempt to register non-equal PrimitiveWrapper object or input class object for already existing object of type" + clsC);
        }

        public b(n nVar) {
            this.f66279a = new HashMap(nVar.f66277a);
            this.f66280b = new HashMap(nVar.f66278b);
        }
    }
}
