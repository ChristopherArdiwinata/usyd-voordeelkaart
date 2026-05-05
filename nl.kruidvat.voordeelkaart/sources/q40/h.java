package q40;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.u;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Annotations.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface h extends Iterable<c>, a40.a {

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public static final a f62446x0 = a.f62447a;

    /* JADX INFO: compiled from: Annotations.kt */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f62447a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final h f62448b = new C0968a();

        /* JADX INFO: renamed from: q40.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Annotations.kt */
        public static final class C0968a implements h {
            C0968a() {
            }

            public Void b(t50.c fqName) {
                s.i(fqName, "fqName");
                return null;
            }

            @Override // q40.h
            public boolean isEmpty() {
                return true;
            }

            @Override // java.lang.Iterable
            public Iterator<c> iterator() {
                return u.n().iterator();
            }

            @Override // q40.h
            public /* bridge */ /* synthetic */ c k(t50.c cVar) {
                return (c) b(cVar);
            }

            public String toString() {
                return "EMPTY";
            }

            @Override // q40.h
            public /* bridge */ boolean v0(t50.c cVar) {
                return b.b(this, cVar);
            }
        }

        private a() {
        }

        public final h a(List<? extends c> annotations) {
            s.i(annotations, "annotations");
            return annotations.isEmpty() ? f62448b : new i(annotations);
        }

        public final h b() {
            return f62448b;
        }
    }

    /* JADX INFO: compiled from: Annotations.kt */
    public static final class b {
        public static c a(h hVar, t50.c fqName) {
            c next;
            s.i(fqName, "fqName");
            Iterator<c> it = hVar.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (s.e(next.e(), fqName)) {
                    break;
                }
            }
            return next;
        }

        public static boolean b(h hVar, t50.c fqName) {
            s.i(fqName, "fqName");
            return hVar.k(fqName) != null;
        }
    }

    boolean isEmpty();

    c k(t50.c cVar);

    boolean v0(t50.c cVar);
}
