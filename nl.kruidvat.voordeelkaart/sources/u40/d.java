package u40;

import d50.u;
import java.util.Set;
import kotlin.jvm.internal.s;
import v40.b0;
import v40.q;
import x60.r;

/* JADX INFO: compiled from: ReflectJavaClassFinder.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ClassLoader f75086a;

    public d(ClassLoader classLoader) {
        s.i(classLoader, "classLoader");
        this.f75086a = classLoader;
    }

    @Override // d50.u
    public k50.u a(t50.c fqName, boolean z11) {
        s.i(fqName, "fqName");
        return new b0(fqName);
    }

    @Override // d50.u
    public k50.g b(u.a request) {
        s.i(request, "request");
        t50.b bVarA = request.a();
        t50.c cVarF = bVarA.f();
        String strO = r.O(bVarA.g().a(), com.modiface.mfecommon.utils.h.f20778d, '$', false, 4, null);
        if (!cVarF.c()) {
            strO = cVarF.a() + com.modiface.mfecommon.utils.h.f20778d + strO;
        }
        Class<?> clsA = e.a(this.f75086a, strO);
        if (clsA != null) {
            return new q(clsA);
        }
        return null;
    }

    @Override // d50.u
    public Set<String> c(t50.c packageFqName) {
        s.i(packageFqName, "packageFqName");
        return null;
    }
}
