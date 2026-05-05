package androidx.recyclerview.widget;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.h;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: AsyncListDiffer.java */
/* JADX INFO: loaded from: classes3.dex */
public class d<T> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Executor f8236h = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o f8237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final androidx.recyclerview.widget.c<T> f8238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Executor f8239c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<T> f8241e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f8243g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<b<T>> f8240d = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private List<T> f8242f = Collections.EMPTY_LIST;

    /* JADX INFO: compiled from: AsyncListDiffer.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f8244a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f8245b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f8246c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Runnable f8247d;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AsyncListDiffer.java */
        class C0110a extends h.b {
            C0110a() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.recyclerview.widget.h.b
            public boolean a(int i11, int i12) {
                Object obj = a.this.f8244a.get(i11);
                Object obj2 = a.this.f8245b.get(i12);
                if (obj != null && obj2 != null) {
                    return d.this.f8238b.b().a(obj, obj2);
                }
                if (obj == null && obj2 == null) {
                    return true;
                }
                throw new AssertionError();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.recyclerview.widget.h.b
            public boolean b(int i11, int i12) {
                Object obj = a.this.f8244a.get(i11);
                Object obj2 = a.this.f8245b.get(i12);
                return (obj == null || obj2 == null) ? obj == null && obj2 == null : d.this.f8238b.b().b(obj, obj2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.recyclerview.widget.h.b
            public Object c(int i11, int i12) {
                Object obj = a.this.f8244a.get(i11);
                Object obj2 = a.this.f8245b.get(i12);
                if (obj == null || obj2 == null) {
                    throw new AssertionError();
                }
                return d.this.f8238b.b().c(obj, obj2);
            }

            @Override // androidx.recyclerview.widget.h.b
            public int d() {
                return a.this.f8245b.size();
            }

            @Override // androidx.recyclerview.widget.h.b
            public int e() {
                return a.this.f8244a.size();
            }
        }

        /* JADX INFO: compiled from: AsyncListDiffer.java */
        class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ h.e f8250a;

            b(h.e eVar) {
                this.f8250a = eVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                a aVar = a.this;
                d dVar = d.this;
                if (dVar.f8243g == aVar.f8246c) {
                    dVar.c(aVar.f8245b, this.f8250a, aVar.f8247d);
                }
            }
        }

        a(List list, List list2, int i11, Runnable runnable) {
            this.f8244a = list;
            this.f8245b = list2;
            this.f8246c = i11;
            this.f8247d = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f8239c.execute(new b(h.b(new C0110a())));
        }
    }

    /* JADX INFO: compiled from: AsyncListDiffer.java */
    public interface b<T> {
        void a(@NonNull List<T> list, @NonNull List<T> list2);
    }

    /* JADX INFO: compiled from: AsyncListDiffer.java */
    private static class c implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Handler f8252a = new Handler(Looper.getMainLooper());

        c() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(@NonNull Runnable runnable) {
            this.f8252a.post(runnable);
        }
    }

    public d(@NonNull o oVar, @NonNull androidx.recyclerview.widget.c<T> cVar) {
        this.f8237a = oVar;
        this.f8238b = cVar;
        if (cVar.c() != null) {
            this.f8239c = cVar.c();
        } else {
            this.f8239c = f8236h;
        }
    }

    private void d(@NonNull List<T> list, Runnable runnable) {
        Iterator<b<T>> it = this.f8240d.iterator();
        while (it.hasNext()) {
            it.next().a(list, this.f8242f);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public void a(@NonNull b<T> bVar) {
        this.f8240d.add(bVar);
    }

    @NonNull
    public List<T> b() {
        return this.f8242f;
    }

    void c(@NonNull List<T> list, @NonNull h.e eVar, Runnable runnable) {
        List<T> list2 = this.f8242f;
        this.f8241e = list;
        this.f8242f = Collections.unmodifiableList(list);
        eVar.b(this.f8237a);
        d(list2, runnable);
    }

    public void e(List<T> list) {
        f(list, null);
    }

    public void f(List<T> list, Runnable runnable) {
        int i11 = this.f8243g + 1;
        this.f8243g = i11;
        List<T> list2 = this.f8241e;
        if (list == list2) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        List<T> list3 = this.f8242f;
        if (list == null) {
            int size = list2.size();
            this.f8241e = null;
            this.f8242f = Collections.EMPTY_LIST;
            this.f8237a.b(0, size);
            d(list3, runnable);
            return;
        }
        if (list2 != null) {
            this.f8238b.a().execute(new a(list2, list, i11, runnable));
            return;
        }
        this.f8241e = list;
        this.f8242f = Collections.unmodifiableList(list);
        this.f8237a.a(0, list.size());
        d(list3, runnable);
    }
}
