package p10;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p10.f;

/* JADX INFO: compiled from: CollectionJsonAdapter.java */
/* JADX INFO: loaded from: classes5.dex */
abstract class d<C extends Collection<T>, T> extends f<C> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f.a f59263b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f<T> f59264a;

    /* JADX INFO: compiled from: CollectionJsonAdapter.java */
    class a implements f.a {
        a() {
        }

        @Override // p10.f.a
        public f<?> a(Type type, Set<? extends Annotation> set, q qVar) {
            Class<?> clsG = t.g(type);
            if (!set.isEmpty()) {
                return null;
            }
            if (clsG == List.class || clsG == Collection.class) {
                return d.j(type, qVar).e();
            }
            if (clsG == Set.class) {
                return d.l(type, qVar).e();
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: CollectionJsonAdapter.java */
    class b extends d<Collection<T>, T> {
        b(f fVar) {
            super(fVar, null);
        }

        @Override // p10.f
        public /* bridge */ /* synthetic */ Object b(i iVar) throws IOException {
            return super.i(iVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p10.f
        public /* bridge */ /* synthetic */ void h(n nVar, Object obj) throws IOException {
            super.m(nVar, (Collection) obj);
        }

        @Override // p10.d
        Collection<T> k() {
            return new ArrayList();
        }
    }

    /* JADX INFO: compiled from: CollectionJsonAdapter.java */
    class c extends d<Set<T>, T> {
        c(f fVar) {
            super(fVar, null);
        }

        @Override // p10.f
        public /* bridge */ /* synthetic */ Object b(i iVar) throws IOException {
            return super.i(iVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p10.f
        public /* bridge */ /* synthetic */ void h(n nVar, Object obj) throws IOException {
            super.m(nVar, (Collection) obj);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p10.d
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public Set<T> k() {
            return new LinkedHashSet();
        }
    }

    /* synthetic */ d(f fVar, a aVar) {
        this(fVar);
    }

    static <T> f<Collection<T>> j(Type type, q qVar) {
        return new b(qVar.d(t.c(type, Collection.class)));
    }

    static <T> f<Set<T>> l(Type type, q qVar) {
        return new c(qVar.d(t.c(type, Collection.class)));
    }

    public C i(i iVar) throws IOException {
        C c11 = (C) k();
        iVar.e();
        while (iVar.s()) {
            c11.add(this.f59264a.b(iVar));
        }
        iVar.g();
        return c11;
    }

    abstract C k();

    public void m(n nVar, C c11) throws IOException {
        nVar.e();
        Iterator it = c11.iterator();
        while (it.hasNext()) {
            this.f59264a.h(nVar, (T) it.next());
        }
        nVar.k();
    }

    public String toString() {
        return this.f59264a + ".collection()";
    }

    private d(f<T> fVar) {
        this.f59264a = fVar;
    }
}
