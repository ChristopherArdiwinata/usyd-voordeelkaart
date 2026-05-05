package rt;

import java.security.GeneralSecurityException;
import jt.g;

/* JADX INFO: compiled from: PrimitiveConstructor.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class l<KeyT extends jt.g, PrimitiveT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<KeyT> f66273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class<PrimitiveT> f66274b;

    /* JADX INFO: compiled from: PrimitiveConstructor.java */
    class a extends l<KeyT, PrimitiveT> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b f66275c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Class cls, Class cls2, b bVar) {
            super(cls, cls2, null);
            this.f66275c = bVar;
        }

        @Override // rt.l
        public PrimitiveT a(KeyT keyt) throws GeneralSecurityException {
            return (PrimitiveT) this.f66275c.a(keyt);
        }
    }

    /* JADX INFO: compiled from: PrimitiveConstructor.java */
    public interface b<KeyT extends jt.g, PrimitiveT> {
        PrimitiveT a(KeyT keyt) throws GeneralSecurityException;
    }

    /* synthetic */ l(Class cls, Class cls2, a aVar) {
        this(cls, cls2);
    }

    public static <KeyT extends jt.g, PrimitiveT> l<KeyT, PrimitiveT> b(b<KeyT, PrimitiveT> bVar, Class<KeyT> cls, Class<PrimitiveT> cls2) {
        return new a(cls, cls2, bVar);
    }

    public abstract PrimitiveT a(KeyT keyt) throws GeneralSecurityException;

    public Class<KeyT> c() {
        return this.f66273a;
    }

    public Class<PrimitiveT> d() {
        return this.f66274b;
    }

    private l(Class<KeyT> cls, Class<PrimitiveT> cls2) {
        this.f66273a = cls;
        this.f66274b = cls2;
    }
}
