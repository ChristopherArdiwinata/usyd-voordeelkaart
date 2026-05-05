package i1;

import i1.v1;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: StateObservable.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class j2<T> implements v1<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference<Object> f35888b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f35887a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f35889c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f35890d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<v1.a<? super T>, b<T>> f35891e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final CopyOnWriteArraySet<b<T>> f35892f = new CopyOnWriteArraySet<>();

    /* JADX INFO: compiled from: StateObservable.java */
    static abstract class a {
        a() {
        }

        static a b(Throwable th2) {
            return new j(th2);
        }

        public abstract Throwable a();
    }

    /* JADX INFO: compiled from: StateObservable.java */
    private static final class b<T> implements Runnable {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final Object f35893h = new Object();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Executor f35894a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final v1.a<? super T> f35895b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final AtomicReference<Object> f35897d;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final AtomicBoolean f35896c = new AtomicBoolean(true);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Object f35898e = f35893h;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f35899f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f35900g = false;

        b(AtomicReference<Object> atomicReference, Executor executor, v1.a<? super T> aVar) {
            this.f35897d = atomicReference;
            this.f35894a = executor;
            this.f35895b = aVar;
        }

        void a() {
            this.f35896c.set(false);
        }

        void b(int i11) {
            synchronized (this) {
                try {
                    if (this.f35896c.get()) {
                        if (i11 <= this.f35899f) {
                            return;
                        }
                        this.f35899f = i11;
                        if (this.f35900g) {
                            return;
                        }
                        this.f35900g = true;
                        try {
                            this.f35894a.execute(this);
                        } catch (Throwable unused) {
                            synchronized (this) {
                                this.f35900g = false;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this) {
                try {
                    if (!this.f35896c.get()) {
                        this.f35900g = false;
                        return;
                    }
                    Object obj = this.f35897d.get();
                    int i11 = this.f35899f;
                    while (true) {
                        if (!Objects.equals(this.f35898e, obj)) {
                            this.f35898e = obj;
                            if (obj instanceof a) {
                                this.f35895b.onError(((a) obj).a());
                            } else {
                                this.f35895b.a(obj);
                            }
                        }
                        synchronized (this) {
                            try {
                                if (i11 == this.f35899f || !this.f35896c.get()) {
                                    break;
                                }
                                obj = this.f35897d.get();
                                i11 = this.f35899f;
                            } finally {
                            }
                        }
                    }
                    this.f35900g = false;
                } finally {
                }
            }
        }
    }

    j2(Object obj, boolean z11) {
        if (!z11) {
            this.f35888b = new AtomicReference<>(obj);
        } else {
            n7.g.b(obj instanceof Throwable, "Initial errors must be Throwable");
            this.f35888b = new AtomicReference<>(a.b((Throwable) obj));
        }
    }

    private void d(v1.a<? super T> aVar) {
        b<T> bVarRemove = this.f35891e.remove(aVar);
        if (bVarRemove != null) {
            bVarRemove.a();
            this.f35892f.remove(bVarRemove);
        }
    }

    private void f(Object obj) {
        Iterator<b<T>> it;
        int i11;
        synchronized (this.f35887a) {
            try {
                if (Objects.equals(this.f35888b.getAndSet(obj), obj)) {
                    return;
                }
                int i12 = this.f35889c + 1;
                this.f35889c = i12;
                if (this.f35890d) {
                    return;
                }
                this.f35890d = true;
                Iterator<b<T>> it2 = this.f35892f.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        it2.next().b(i12);
                    } else {
                        synchronized (this.f35887a) {
                            try {
                                if (this.f35889c == i12) {
                                    this.f35890d = false;
                                    return;
                                } else {
                                    it = this.f35892f.iterator();
                                    i11 = this.f35889c;
                                }
                            } finally {
                            }
                        }
                        it2 = it;
                        i12 = i11;
                    }
                }
            } finally {
            }
        }
    }

    @Override // i1.v1
    public void a(Executor executor, v1.a<? super T> aVar) {
        b<T> bVar;
        synchronized (this.f35887a) {
            d(aVar);
            bVar = new b<>(this.f35888b, executor, aVar);
            this.f35891e.put(aVar, bVar);
            this.f35892f.add(bVar);
        }
        bVar.b(0);
    }

    @Override // i1.v1
    public com.google.common.util.concurrent.f<T> b() {
        Object obj = this.f35888b.get();
        return obj instanceof a ? l1.n.n(((a) obj).a()) : l1.n.p(obj);
    }

    @Override // i1.v1
    public void c(v1.a<? super T> aVar) {
        synchronized (this.f35887a) {
            d(aVar);
        }
    }

    void e(T t11) {
        f(t11);
    }
}
