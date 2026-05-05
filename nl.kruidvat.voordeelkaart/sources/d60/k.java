package d60;

import java.util.Collection;
import java.util.Set;
import kotlin.collections.a1;
import p40.f1;
import p40.y0;

/* JADX INFO: compiled from: MemberScope.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface k extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f23277a = a.f23278a;

    /* JADX INFO: compiled from: MemberScope.kt */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f23278a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final z30.l<t50.f, Boolean> f23279b = j.f23276a;

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean a(t50.f it) {
            kotlin.jvm.internal.s.i(it, "it");
            return true;
        }

        public final z30.l<t50.f, Boolean> c() {
            return f23279b;
        }
    }

    /* JADX INFO: compiled from: MemberScope.kt */
    public static final class b extends l {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f23280b = new b();

        private b() {
        }

        @Override // d60.l, d60.k
        public Set<t50.f> a() {
            return a1.d();
        }

        @Override // d60.l, d60.k
        public Set<t50.f> d() {
            return a1.d();
        }

        @Override // d60.l, d60.k
        public Set<t50.f> f() {
            return a1.d();
        }
    }

    Set<t50.f> a();

    Collection<? extends f1> b(t50.f fVar, x40.b bVar);

    Collection<? extends y0> c(t50.f fVar, x40.b bVar);

    Set<t50.f> d();

    Set<t50.f> f();
}
