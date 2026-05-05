package h50;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: DeclaredMemberIndex.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface c {

    /* JADX INFO: compiled from: DeclaredMemberIndex.kt */
    public static final class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f34505a = new a();

        private a() {
        }

        @Override // h50.c
        public Set<t50.f> a() {
            return kotlin.collections.a1.d();
        }

        @Override // h50.c
        public k50.w c(t50.f name) {
            kotlin.jvm.internal.s.i(name, "name");
            return null;
        }

        @Override // h50.c
        public Set<t50.f> d() {
            return kotlin.collections.a1.d();
        }

        @Override // h50.c
        public Set<t50.f> e() {
            return kotlin.collections.a1.d();
        }

        @Override // h50.c
        public k50.n f(t50.f name) {
            kotlin.jvm.internal.s.i(name, "name");
            return null;
        }

        @Override // h50.c
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public List<k50.r> b(t50.f name) {
            kotlin.jvm.internal.s.i(name, "name");
            return kotlin.collections.u.n();
        }
    }

    Set<t50.f> a();

    Collection<k50.r> b(t50.f fVar);

    k50.w c(t50.f fVar);

    Set<t50.f> d();

    Set<t50.f> e();

    k50.n f(t50.f fVar);
}
