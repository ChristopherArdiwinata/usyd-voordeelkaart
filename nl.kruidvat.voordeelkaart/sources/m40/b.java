package m40;

import java.util.ServiceLoader;
import kotlin.collections.u;
import p40.h0;
import p40.o0;

/* JADX INFO: compiled from: BuiltInsLoader.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f49194a = a.f49195a;

    /* JADX INFO: compiled from: BuiltInsLoader.kt */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f49195a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final l30.m<b> f49196b = l30.n.a(l30.q.PUBLICATION, m40.a.f49193a);

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final b a() {
            ServiceLoader serviceLoaderLoad = ServiceLoader.load(b.class, b.class.getClassLoader());
            kotlin.jvm.internal.s.f(serviceLoaderLoad);
            b bVar = (b) u.t0(serviceLoaderLoad);
            if (bVar != null) {
                return bVar;
            }
            throw new IllegalStateException("No BuiltInsLoader implementation was found. Please ensure that the META-INF/services/ is not stripped from your application and that the Java virtual machine is not running under a security manager");
        }

        public final b c() {
            return f49196b.getValue();
        }
    }

    o0 a(j60.n nVar, h0 h0Var, Iterable<? extends r40.b> iterable, r40.c cVar, r40.a aVar, boolean z11);
}
