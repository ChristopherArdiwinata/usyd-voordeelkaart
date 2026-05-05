package v40;

import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: ReflectJavaPackage.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class b0 extends u implements k50.u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t50.c f80053a;

    public b0(t50.c fqName) {
        kotlin.jvm.internal.s.i(fqName, "fqName");
        this.f80053a = fqName;
    }

    @Override // k50.d
    public boolean C() {
        return false;
    }

    @Override // k50.u
    public Collection<k50.g> G(z30.l<? super t50.f, Boolean> nameFilter) {
        kotlin.jvm.internal.s.i(nameFilter, "nameFilter");
        return kotlin.collections.u.n();
    }

    @Override // k50.u
    public t50.c e() {
        return this.f80053a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof b0) && kotlin.jvm.internal.s.e(e(), ((b0) obj).e());
    }

    public int hashCode() {
        return e().hashCode();
    }

    @Override // k50.d
    public k50.a k(t50.c fqName) {
        kotlin.jvm.internal.s.i(fqName, "fqName");
        return null;
    }

    public String toString() {
        return b0.class.getName() + ": " + e();
    }

    @Override // k50.u
    public Collection<k50.u> v() {
        return kotlin.collections.u.n();
    }

    @Override // k50.d
    public List<k50.a> getAnnotations() {
        return kotlin.collections.u.n();
    }
}
