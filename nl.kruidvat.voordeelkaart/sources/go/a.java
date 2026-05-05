package go;

import android.util.Log;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: FactoryPools.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g<Object> f32802a = new C0459a();

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: FactoryPools.java */
    class b<T> implements d<List<T>> {
        b() {
        }

        @Override // go.a.d
        @NonNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public List<T> a() {
            return new ArrayList();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: FactoryPools.java */
    class c<T> implements g<List<T>> {
        c() {
        }

        @Override // go.a.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(@NonNull List<T> list) {
            list.clear();
        }
    }

    /* JADX INFO: compiled from: FactoryPools.java */
    public interface d<T> {
        T a();
    }

    /* JADX INFO: compiled from: FactoryPools.java */
    private static final class e<T> implements n7.d<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d<T> f32803a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g<T> f32804b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final n7.d<T> f32805c;

        e(@NonNull n7.d<T> dVar, @NonNull d<T> dVar2, @NonNull g<T> gVar) {
            this.f32805c = dVar;
            this.f32803a = dVar2;
            this.f32804b = gVar;
        }

        @Override // n7.d
        public boolean a(@NonNull T t11) {
            if (t11 instanceof f) {
                ((f) t11).c().b(true);
            }
            this.f32804b.a(t11);
            return this.f32805c.a(t11);
        }

        @Override // n7.d
        public T b() {
            T tB = this.f32805c.b();
            if (tB == null) {
                tB = this.f32803a.a();
                if (Log.isLoggable("FactoryPools", 2)) {
                    Log.v("FactoryPools", "Created new " + tB.getClass());
                }
            }
            if (tB instanceof f) {
                ((f) tB).c().b(false);
            }
            return tB;
        }
    }

    /* JADX INFO: compiled from: FactoryPools.java */
    public interface f {
        @NonNull
        go.c c();
    }

    /* JADX INFO: compiled from: FactoryPools.java */
    public interface g<T> {
        void a(@NonNull T t11);
    }

    @NonNull
    private static <T extends f> n7.d<T> a(@NonNull n7.d<T> dVar, @NonNull d<T> dVar2) {
        return b(dVar, dVar2, c());
    }

    @NonNull
    private static <T> n7.d<T> b(@NonNull n7.d<T> dVar, @NonNull d<T> dVar2, @NonNull g<T> gVar) {
        return new e(dVar, dVar2, gVar);
    }

    @NonNull
    private static <T> g<T> c() {
        return (g<T>) f32802a;
    }

    @NonNull
    public static <T extends f> n7.d<T> d(int i11, @NonNull d<T> dVar) {
        return a(new n7.f(i11), dVar);
    }

    @NonNull
    public static <T> n7.d<List<T>> e() {
        return f(20);
    }

    @NonNull
    public static <T> n7.d<List<T>> f(int i11) {
        return b(new n7.f(i11), new b(), new c());
    }

    /* JADX INFO: renamed from: go.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FactoryPools.java */
    class C0459a implements g<Object> {
        C0459a() {
        }

        @Override // go.a.g
        public void a(@NonNull Object obj) {
        }
    }
}
