package bp;

import bp.c;
import java.io.Closeable;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;
import ro.k;
import to.q;

/* JADX INFO: compiled from: DefaultBaseTypeLimitingValidator.java */
/* JADX INFO: loaded from: classes4.dex */
public class a extends c implements Serializable {

    /* JADX INFO: renamed from: bp.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultBaseTypeLimitingValidator.java */
    private static final class C0169a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final C0169a f10627b = new C0169a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set<String> f10628a;

        private C0169a() {
            HashSet hashSet = new HashSet();
            this.f10628a = hashSet;
            hashSet.add(Object.class.getName());
            hashSet.add(Closeable.class.getName());
            hashSet.add(Serializable.class.getName());
            hashSet.add(AutoCloseable.class.getName());
            hashSet.add(Cloneable.class.getName());
            hashSet.add("java.util.logging.Handler");
            hashSet.add("javax.naming.Referenceable");
            hashSet.add("javax.sql.DataSource");
        }

        public boolean a(Class<?> cls) {
            return this.f10628a.contains(cls.getName());
        }
    }

    @Override // bp.c
    public c.b a(q<?> qVar, k kVar) {
        return e(qVar, kVar) ? c.b.DENIED : c.b.INDETERMINATE;
    }

    @Override // bp.c
    public c.b b(q<?> qVar, k kVar, String str) {
        return c.b.INDETERMINATE;
    }

    @Override // bp.c
    public c.b c(q<?> qVar, k kVar, k kVar2) {
        return d(qVar, kVar, kVar2) ? c.b.ALLOWED : c.b.DENIED;
    }

    protected boolean d(q<?> qVar, k kVar, k kVar2) {
        return true;
    }

    protected boolean e(q<?> qVar, k kVar) {
        return C0169a.f10627b.a(kVar.q());
    }
}
