package l1;

import androidx.concurrent.futures.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: ListFuture.java */
/* JADX INFO: loaded from: classes.dex */
class p<V> implements com.google.common.util.concurrent.f<List<V>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    List<? extends com.google.common.util.concurrent.f<? extends V>> f45714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    List<V> f45715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f45716c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicInteger f45717d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.common.util.concurrent.f<List<V>> f45718e = androidx.concurrent.futures.c.a(new a());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    c.a<List<V>> f45719f;

    /* JADX INFO: compiled from: ListFuture.java */
    class a implements c.InterfaceC0062c<List<V>> {
        a() {
        }

        @Override // androidx.concurrent.futures.c.InterfaceC0062c
        public Object a(c.a<List<V>> aVar) {
            n7.g.j(p.this.f45719f == null, "The result can only set once!");
            p.this.f45719f = aVar;
            return "ListFuture[" + this + "]";
        }
    }

    /* JADX INFO: compiled from: ListFuture.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            p pVar = p.this;
            pVar.f45715b = null;
            pVar.f45714a = null;
        }
    }

    /* JADX INFO: compiled from: ListFuture.java */
    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f45722a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.common.util.concurrent.f f45723b;

        c(int i11, com.google.common.util.concurrent.f fVar) {
            this.f45722a = i11;
            this.f45723b = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            p.this.e(this.f45722a, this.f45723b);
        }
    }

    p(List<? extends com.google.common.util.concurrent.f<? extends V>> list, boolean z11, Executor executor) {
        this.f45714a = (List) n7.g.g(list);
        this.f45715b = new ArrayList(list.size());
        this.f45716c = z11;
        this.f45717d = new AtomicInteger(list.size());
        d(executor);
    }

    private void a() throws InterruptedException {
        List<? extends com.google.common.util.concurrent.f<? extends V>> list = this.f45714a;
        if (list == null || isDone()) {
            return;
        }
        for (com.google.common.util.concurrent.f<? extends V> fVar : list) {
            while (!fVar.isDone()) {
                try {
                    fVar.get();
                } catch (Error e11) {
                    throw e11;
                } catch (InterruptedException e12) {
                    throw e12;
                } catch (Throwable unused) {
                    if (this.f45716c) {
                        return;
                    }
                }
            }
        }
    }

    private void d(Executor executor) {
        h(new b(), k1.a.a());
        if (this.f45714a.isEmpty()) {
            this.f45719f.c(new ArrayList(this.f45715b));
            return;
        }
        for (int i11 = 0; i11 < this.f45714a.size(); i11++) {
            this.f45715b.add(null);
        }
        List<? extends com.google.common.util.concurrent.f<? extends V>> list = this.f45714a;
        for (int i12 = 0; i12 < list.size(); i12++) {
            com.google.common.util.concurrent.f<? extends V> fVar = list.get(i12);
            fVar.h(new c(i12, fVar), executor);
        }
    }

    @Override // java.util.concurrent.Future
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public List<V> get() throws ExecutionException, InterruptedException {
        a();
        return this.f45718e.get();
    }

    @Override // java.util.concurrent.Future
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public List<V> get(long j11, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return this.f45718e.get(j11, timeUnit);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z11) {
        List<? extends com.google.common.util.concurrent.f<? extends V>> list = this.f45714a;
        if (list != null) {
            Iterator<? extends com.google.common.util.concurrent.f<? extends V>> it = list.iterator();
            while (it.hasNext()) {
                it.next().cancel(z11);
            }
        }
        return this.f45718e.cancel(z11);
    }

    void e(int i11, Future<? extends V> future) {
        c.a<List<V>> aVar;
        ArrayList arrayList;
        List<V> list = this.f45715b;
        if (isDone() || list == null) {
            n7.g.j(this.f45716c, "Future was done before all dependencies completed");
            return;
        }
        try {
            try {
                try {
                    try {
                        try {
                            n7.g.j(future.isDone(), "Tried to set value from future which is not done");
                            list.set(i11, (V) n.m(future));
                            int iDecrementAndGet = this.f45717d.decrementAndGet();
                            n7.g.j(iDecrementAndGet >= 0, "Less than 0 remaining futures");
                            if (iDecrementAndGet == 0) {
                                List<V> list2 = this.f45715b;
                                if (list2 != null) {
                                    this.f45719f.c(new ArrayList(list2));
                                } else {
                                    n7.g.i(isDone());
                                }
                            }
                        } catch (ExecutionException e11) {
                            if (this.f45716c) {
                                this.f45719f.f(e11.getCause());
                            }
                            int iDecrementAndGet2 = this.f45717d.decrementAndGet();
                            n7.g.j(iDecrementAndGet2 >= 0, "Less than 0 remaining futures");
                            if (iDecrementAndGet2 == 0) {
                                List<V> list3 = this.f45715b;
                                if (list3 != null) {
                                    aVar = this.f45719f;
                                    arrayList = new ArrayList(list3);
                                    aVar.c(arrayList);
                                    return;
                                }
                                n7.g.i(isDone());
                            }
                        }
                    } catch (CancellationException unused) {
                        if (this.f45716c) {
                            cancel(false);
                        }
                        int iDecrementAndGet3 = this.f45717d.decrementAndGet();
                        n7.g.j(iDecrementAndGet3 >= 0, "Less than 0 remaining futures");
                        if (iDecrementAndGet3 == 0) {
                            List<V> list4 = this.f45715b;
                            if (list4 != null) {
                                aVar = this.f45719f;
                                arrayList = new ArrayList(list4);
                                aVar.c(arrayList);
                                return;
                            }
                            n7.g.i(isDone());
                        }
                    }
                } catch (Error e12) {
                    this.f45719f.f(e12);
                    int iDecrementAndGet4 = this.f45717d.decrementAndGet();
                    n7.g.j(iDecrementAndGet4 >= 0, "Less than 0 remaining futures");
                    if (iDecrementAndGet4 == 0) {
                        List<V> list5 = this.f45715b;
                        if (list5 != null) {
                            aVar = this.f45719f;
                            arrayList = new ArrayList(list5);
                            aVar.c(arrayList);
                            return;
                        }
                        n7.g.i(isDone());
                    }
                }
            } catch (RuntimeException e13) {
                if (this.f45716c) {
                    this.f45719f.f(e13);
                }
                int iDecrementAndGet5 = this.f45717d.decrementAndGet();
                n7.g.j(iDecrementAndGet5 >= 0, "Less than 0 remaining futures");
                if (iDecrementAndGet5 == 0) {
                    List<V> list6 = this.f45715b;
                    if (list6 != null) {
                        aVar = this.f45719f;
                        arrayList = new ArrayList(list6);
                        aVar.c(arrayList);
                        return;
                    }
                    n7.g.i(isDone());
                }
            }
        } catch (Throwable th2) {
            int iDecrementAndGet6 = this.f45717d.decrementAndGet();
            n7.g.j(iDecrementAndGet6 >= 0, "Less than 0 remaining futures");
            if (iDecrementAndGet6 == 0) {
                List<V> list7 = this.f45715b;
                if (list7 != null) {
                    this.f45719f.c(new ArrayList(list7));
                } else {
                    n7.g.i(isDone());
                }
            }
            throw th2;
        }
    }

    @Override // com.google.common.util.concurrent.f
    public void h(Runnable runnable, Executor executor) {
        this.f45718e.h(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f45718e.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.f45718e.isDone();
    }
}
