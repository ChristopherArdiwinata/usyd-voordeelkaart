package u40;

import java.io.InputStream;
import kotlin.jvm.internal.s;
import m40.p;
import m50.v;

/* JADX INFO: compiled from: ReflectKotlinClassFinder.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class g implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ClassLoader f75090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h60.d f75091b;

    public g(ClassLoader classLoader) {
        s.i(classLoader, "classLoader");
        this.f75090a = classLoader;
        this.f75091b = new h60.d();
    }

    private final v.a d(String str) {
        f fVarA;
        Class<?> clsA = e.a(this.f75090a, str);
        if (clsA == null || (fVarA = f.f75087c.a(clsA)) == null) {
            return null;
        }
        return new v.a.b(fVarA, null, 2, null);
    }

    @Override // m50.v
    public v.a a(t50.b classId, q50.c metadataVersion) {
        s.i(classId, "classId");
        s.i(metadataVersion, "metadataVersion");
        return d(h.b(classId));
    }

    @Override // m50.v
    public v.a b(k50.g javaClass, q50.c metadataVersion) {
        String strA;
        s.i(javaClass, "javaClass");
        s.i(metadataVersion, "metadataVersion");
        t50.c cVarE = javaClass.e();
        if (cVarE == null || (strA = cVarE.a()) == null) {
            return null;
        }
        return d(strA);
    }

    @Override // g60.a0
    public InputStream c(t50.c packageFqName) {
        s.i(packageFqName, "packageFqName");
        if (packageFqName.h(p.A)) {
            return this.f75091b.a(h60.a.f34657r.r(packageFqName));
        }
        return null;
    }
}
