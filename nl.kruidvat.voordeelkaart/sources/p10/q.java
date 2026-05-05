package p10;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p10.f;

/* JADX INFO: compiled from: Moshi.java */
/* JADX INFO: loaded from: classes5.dex */
public final class q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final List<f.a> f59332e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<f.a> f59333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f59334b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ThreadLocal<d> f59335c = new ThreadLocal<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Object, f<?>> f59336d = new LinkedHashMap();

    /* JADX INFO: compiled from: Moshi.java */
    class a implements f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Type f59337a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f59338b;

        a(Type type, f fVar) {
            this.f59337a = type;
            this.f59338b = fVar;
        }

        @Override // p10.f.a
        public f<?> a(Type type, Set<? extends Annotation> set, q qVar) {
            if (set.isEmpty() && q10.c.v(this.f59337a, type)) {
                return this.f59338b;
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: Moshi.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List<f.a> f59339a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f59340b = 0;

        public <T> b a(Type type, f<T> fVar) {
            return b(q.h(type, fVar));
        }

        public b b(f.a aVar) {
            if (aVar == null) {
                throw new IllegalArgumentException("factory == null");
            }
            List<f.a> list = this.f59339a;
            int i11 = this.f59340b;
            this.f59340b = i11 + 1;
            list.add(i11, aVar);
            return this;
        }

        public q c() {
            return new q(this);
        }
    }

    /* JADX INFO: compiled from: Moshi.java */
    static final class c<T> extends f<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Type f59341a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f59342b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Object f59343c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        f<T> f59344d;

        c(Type type, String str, Object obj) {
            this.f59341a = type;
            this.f59342b = str;
            this.f59343c = obj;
        }

        @Override // p10.f
        public T b(i iVar) throws IOException {
            f<T> fVar = this.f59344d;
            if (fVar != null) {
                return fVar.b(iVar);
            }
            throw new IllegalStateException("JsonAdapter isn't ready");
        }

        @Override // p10.f
        public void h(n nVar, T t11) throws IOException {
            f<T> fVar = this.f59344d;
            if (fVar == null) {
                throw new IllegalStateException("JsonAdapter isn't ready");
            }
            fVar.h(nVar, t11);
        }

        public String toString() {
            f<T> fVar = this.f59344d;
            return fVar != null ? fVar.toString() : super.toString();
        }
    }

    /* JADX INFO: compiled from: Moshi.java */
    final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List<c<?>> f59345a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Deque<c<?>> f59346b = new ArrayDeque();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f59347c;

        d() {
        }

        <T> void a(f<T> fVar) {
            this.f59346b.getLast().f59344d = fVar;
        }

        IllegalArgumentException b(IllegalArgumentException illegalArgumentException) {
            if (!this.f59347c) {
                this.f59347c = true;
                if (this.f59346b.size() != 1 || this.f59346b.getFirst().f59342b != null) {
                    StringBuilder sb2 = new StringBuilder(illegalArgumentException.getMessage());
                    Iterator<c<?>> itDescendingIterator = this.f59346b.descendingIterator();
                    while (itDescendingIterator.hasNext()) {
                        c<?> next = itDescendingIterator.next();
                        sb2.append("\nfor ");
                        sb2.append(next.f59341a);
                        if (next.f59342b != null) {
                            sb2.append(' ');
                            sb2.append(next.f59342b);
                        }
                    }
                    return new IllegalArgumentException(sb2.toString(), illegalArgumentException);
                }
            }
            return illegalArgumentException;
        }

        void c(boolean z11) {
            this.f59346b.removeLast();
            if (this.f59346b.isEmpty()) {
                q.this.f59335c.remove();
                if (z11) {
                    synchronized (q.this.f59336d) {
                        try {
                            int size = this.f59345a.size();
                            for (int i11 = 0; i11 < size; i11++) {
                                c<?> cVar = this.f59345a.get(i11);
                                f<T> fVar = (f) q.this.f59336d.put(cVar.f59343c, cVar.f59344d);
                                if (fVar != 0) {
                                    cVar.f59344d = fVar;
                                    q.this.f59336d.put(cVar.f59343c, fVar);
                                }
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            }
        }

        <T> f<T> d(Type type, String str, Object obj) {
            int size = this.f59345a.size();
            for (int i11 = 0; i11 < size; i11++) {
                c<?> cVar = this.f59345a.get(i11);
                if (cVar.f59343c.equals(obj)) {
                    this.f59346b.add(cVar);
                    f<T> fVar = (f<T>) cVar.f59344d;
                    return fVar != null ? fVar : cVar;
                }
            }
            c<?> cVar2 = new c<>(type, str, obj);
            this.f59345a.add(cVar2);
            this.f59346b.add(cVar2);
            return null;
        }
    }

    static {
        ArrayList arrayList = new ArrayList(5);
        f59332e = arrayList;
        arrayList.add(s.f59350a);
        arrayList.add(p10.d.f59263b);
        arrayList.add(p.f59329c);
        arrayList.add(p10.a.f59243c);
        arrayList.add(r.f59349a);
        arrayList.add(p10.c.f59256d);
    }

    q(b bVar) {
        int size = bVar.f59339a.size();
        List<f.a> list = f59332e;
        ArrayList arrayList = new ArrayList(size + list.size());
        arrayList.addAll(bVar.f59339a);
        arrayList.addAll(list);
        this.f59333a = Collections.unmodifiableList(arrayList);
        this.f59334b = bVar.f59340b;
    }

    private Object g(Type type, Set<? extends Annotation> set) {
        return set.isEmpty() ? type : Arrays.asList(type, set);
    }

    static <T> f.a h(Type type, f<T> fVar) {
        if (type == null) {
            throw new IllegalArgumentException("type == null");
        }
        if (fVar != null) {
            return new a(type, fVar);
        }
        throw new IllegalArgumentException("jsonAdapter == null");
    }

    public <T> f<T> c(Class<T> cls) {
        return e(cls, q10.c.f62318a);
    }

    public <T> f<T> d(Type type) {
        return e(type, q10.c.f62318a);
    }

    public <T> f<T> e(Type type, Set<? extends Annotation> set) {
        return f(type, set, null);
    }

    public <T> f<T> f(Type type, Set<? extends Annotation> set, String str) {
        if (type == null) {
            throw new NullPointerException("type == null");
        }
        if (set == null) {
            throw new NullPointerException("annotations == null");
        }
        Type typeO = q10.c.o(q10.c.a(type));
        Object objG = g(typeO, set);
        synchronized (this.f59336d) {
            try {
                f<T> fVar = (f) this.f59336d.get(objG);
                if (fVar != null) {
                    return fVar;
                }
                d dVar = this.f59335c.get();
                if (dVar == null) {
                    dVar = new d();
                    this.f59335c.set(dVar);
                }
                f<T> fVarD = dVar.d(typeO, str, objG);
                try {
                    if (fVarD != null) {
                        return fVarD;
                    }
                    try {
                        int size = this.f59333a.size();
                        for (int i11 = 0; i11 < size; i11++) {
                            f<T> fVar2 = (f<T>) this.f59333a.get(i11).a(typeO, set, this);
                            if (fVar2 != null) {
                                dVar.a(fVar2);
                                dVar.c(true);
                                return fVar2;
                            }
                        }
                        throw new IllegalArgumentException("No JsonAdapter for " + q10.c.t(typeO, set));
                    } catch (IllegalArgumentException e11) {
                        throw dVar.b(e11);
                    }
                } finally {
                    dVar.c(false);
                }
            } finally {
            }
        }
    }
}
