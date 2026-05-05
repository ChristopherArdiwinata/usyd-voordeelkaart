package u40;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import m50.x;
import x60.r;

/* JADX INFO: compiled from: ReflectKotlinClass.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class f implements x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f75087c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<?> f75088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n50.a f75089b;

    /* JADX INFO: compiled from: ReflectKotlinClass.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final f a(Class<?> klass) {
            s.i(klass, "klass");
            n50.b bVar = new n50.b();
            c.f75085a.b(klass, bVar);
            n50.a aVarN = bVar.n();
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (aVarN == null) {
                return null;
            }
            return new f(klass, aVarN, defaultConstructorMarker);
        }

        private a() {
        }
    }

    public /* synthetic */ f(Class cls, n50.a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(cls, aVar);
    }

    @Override // m50.x
    public t50.b a() {
        return v40.f.e(this.f75088a);
    }

    @Override // m50.x
    public String b() {
        StringBuilder sb2 = new StringBuilder();
        String name = this.f75088a.getName();
        s.h(name, "getName(...)");
        sb2.append(r.O(name, com.modiface.mfecommon.utils.h.f20778d, '/', false, 4, null));
        sb2.append(".class");
        return sb2.toString();
    }

    @Override // m50.x
    public void c(x.c visitor, byte[] bArr) {
        s.i(visitor, "visitor");
        c.f75085a.b(this.f75088a, visitor);
    }

    @Override // m50.x
    public void d(x.d visitor, byte[] bArr) {
        s.i(visitor, "visitor");
        c.f75085a.i(this.f75088a, visitor);
    }

    @Override // m50.x
    public n50.a e() {
        return this.f75089b;
    }

    public boolean equals(Object obj) {
        return (obj instanceof f) && s.e(this.f75088a, ((f) obj).f75088a);
    }

    public final Class<?> f() {
        return this.f75088a;
    }

    public int hashCode() {
        return this.f75088a.hashCode();
    }

    public String toString() {
        return f.class.getName() + ": " + this.f75088a;
    }

    private f(Class<?> cls, n50.a aVar) {
        this.f75088a = cls;
        this.f75089b = aVar;
    }
}
