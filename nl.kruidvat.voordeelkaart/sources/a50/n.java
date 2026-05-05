package a50;

import java.util.List;
import java.util.ServiceLoader;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import o50.o;
import o50.r;
import o50.t;
import y40.p;
import y40.v;
import y40.w;
import y40.y;

/* JADX INFO: compiled from: MetadataExtensions.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f856a = a.f857a;

    /* JADX INFO: compiled from: MetadataExtensions.kt */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f857a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final l30.m<List<n>> f858b = l30.n.b(m.f855a);

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List a() {
            ServiceLoader serviceLoaderLoad = ServiceLoader.load(n.class, n.class.getClassLoader());
            s.h(serviceLoaderLoad, "load(...)");
            List listK1 = u.k1(serviceLoaderLoad);
            if (listK1.isEmpty()) {
                throw new IllegalStateException("No MetadataExtensions instances found in the classpath. Please ensure that the META-INF/services/ is not stripped from your application and that the Java virtual machine is not running under a security manager");
            }
            return listK1;
        }

        public final List<n> c() {
            return f858b.getValue();
        }
    }

    i a();

    d b();

    void c(p pVar, o50.h hVar, z40.e eVar);

    void d(w wVar, t tVar, z40.e eVar);

    b e();

    void f(y40.f fVar, o50.c cVar, z40.e eVar);

    c g();

    void h(y40.u uVar, r rVar, z40.e eVar);

    h i();

    j j();

    void k(y40.r rVar, o50.j jVar, z40.e eVar);

    void l(y40.s sVar, o oVar, z40.e eVar);

    g m();

    void n(y40.i iVar, o50.e eVar, z40.e eVar2);

    k o();

    void p(v vVar, o50.s sVar, z40.e eVar);

    l q();

    void r(y yVar, o50.v vVar, z40.e eVar);
}
