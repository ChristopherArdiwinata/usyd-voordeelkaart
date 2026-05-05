package pn;

import androidx.annotation.NonNull;
import com.bumptech.glide.Registry;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import pn.o;

/* JADX INFO: compiled from: MultiModelLoaderFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final c f61738e = new c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final o<Object, Object> f61739f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<b<?, ?>> f61740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f61741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<b<?, ?>> f61742c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n7.d<List<Throwable>> f61743d;

    /* JADX INFO: compiled from: MultiModelLoaderFactory.java */
    private static class a implements o<Object, Object> {
        a() {
        }

        @Override // pn.o
        public boolean a(@NonNull Object obj) {
            return false;
        }

        @Override // pn.o
        public o.a<Object> b(@NonNull Object obj, int i11, int i12, @NonNull jn.g gVar) {
            return null;
        }
    }

    /* JADX INFO: compiled from: MultiModelLoaderFactory.java */
    private static class b<Model, Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<Model> f61744a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Class<Data> f61745b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final p<? extends Model, ? extends Data> f61746c;

        public b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull p<? extends Model, ? extends Data> pVar) {
            this.f61744a = cls;
            this.f61745b = cls2;
            this.f61746c = pVar;
        }

        public boolean a(@NonNull Class<?> cls) {
            return this.f61744a.isAssignableFrom(cls);
        }

        public boolean b(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            return a(cls) && this.f61745b.isAssignableFrom(cls2);
        }
    }

    /* JADX INFO: compiled from: MultiModelLoaderFactory.java */
    static class c {
        c() {
        }

        @NonNull
        public <Model, Data> r<Model, Data> a(@NonNull List<o<Model, Data>> list, @NonNull n7.d<List<Throwable>> dVar) {
            return new r<>(list, dVar);
        }
    }

    public s(@NonNull n7.d<List<Throwable>> dVar) {
        this(dVar, f61738e);
    }

    private <Model, Data> void a(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull p<? extends Model, ? extends Data> pVar, boolean z11) {
        b<?, ?> bVar = new b<>(cls, cls2, pVar);
        List<b<?, ?>> list = this.f61740a;
        list.add(z11 ? list.size() : 0, bVar);
    }

    @NonNull
    private <Model, Data> o<Model, Data> e(@NonNull b<?, ?> bVar) {
        return (o) fo.k.e(bVar.f61746c.c(this));
    }

    @NonNull
    private static <Model, Data> o<Model, Data> f() {
        return (o<Model, Data>) f61739f;
    }

    @NonNull
    private <Model, Data> p<Model, Data> h(@NonNull b<?, ?> bVar) {
        return (p<Model, Data>) bVar.f61746c;
    }

    synchronized <Model, Data> void b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull p<? extends Model, ? extends Data> pVar) {
        a(cls, cls2, pVar, true);
    }

    @NonNull
    synchronized <Model> List<o<Model, ?>> c(@NonNull Class<Model> cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (b<?, ?> bVar : this.f61740a) {
                if (!this.f61742c.contains(bVar) && bVar.a(cls)) {
                    this.f61742c.add(bVar);
                    arrayList.add(e(bVar));
                    this.f61742c.remove(bVar);
                }
            }
        } finally {
        }
        return arrayList;
    }

    @NonNull
    public synchronized <Model, Data> o<Model, Data> d(@NonNull Class<Model> cls, @NonNull Class<Data> cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z11 = false;
            for (b<?, ?> bVar : this.f61740a) {
                if (this.f61742c.contains(bVar)) {
                    z11 = true;
                } else if (bVar.b(cls, cls2)) {
                    this.f61742c.add(bVar);
                    arrayList.add(e(bVar));
                    this.f61742c.remove(bVar);
                }
            }
            if (arrayList.size() > 1) {
                return this.f61741b.a(arrayList, this.f61743d);
            }
            if (arrayList.size() == 1) {
                return (o) arrayList.get(0);
            }
            if (!z11) {
                throw new Registry.NoModelLoaderAvailableException((Class<?>) cls, (Class<?>) cls2);
            }
            return f();
        } catch (Throwable th2) {
            this.f61742c.clear();
            throw th2;
        }
    }

    @NonNull
    synchronized List<Class<?>> g(@NonNull Class<?> cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (b<?, ?> bVar : this.f61740a) {
            if (!arrayList.contains(bVar.f61745b) && bVar.a(cls)) {
                arrayList.add(bVar.f61745b);
            }
        }
        return arrayList;
    }

    @NonNull
    synchronized <Model, Data> List<p<? extends Model, ? extends Data>> i(@NonNull Class<Model> cls, @NonNull Class<Data> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<b<?, ?>> it = this.f61740a.iterator();
        while (it.hasNext()) {
            b<?, ?> next = it.next();
            if (next.b(cls, cls2)) {
                it.remove();
                arrayList.add(h(next));
            }
        }
        return arrayList;
    }

    @NonNull
    synchronized <Model, Data> List<p<? extends Model, ? extends Data>> j(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull p<? extends Model, ? extends Data> pVar) {
        List<p<? extends Model, ? extends Data>> listI;
        listI = i(cls, cls2);
        b(cls, cls2, pVar);
        return listI;
    }

    s(@NonNull n7.d<List<Throwable>> dVar, @NonNull c cVar) {
        this.f61740a = new ArrayList();
        this.f61742c = new HashSet();
        this.f61743d = dVar;
        this.f61741b = cVar;
    }
}
