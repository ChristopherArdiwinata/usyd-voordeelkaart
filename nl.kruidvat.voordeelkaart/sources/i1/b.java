package i1;

import android.util.Log;
import i1.v1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: AbstractCameraPresenceSource.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b implements v1<List<b1.o>> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<b1.o> f35840c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f35838a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<a> f35839b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Throwable f35841d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f35842e = false;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: AbstractCameraPresenceSource.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Executor f35843a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final v1.a<? super List<b1.o>> f35844b;

        a(Executor executor, v1.a<? super List<b1.o>> aVar) {
            this.f35843a = executor;
            this.f35844b = aVar;
        }
    }

    public b(List<String> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(b1.o.a(it.next()));
        }
        this.f35840c = arrayList;
    }

    public static /* synthetic */ void d(Throwable th2, a aVar, List list) {
        if (th2 != null) {
            aVar.f35844b.onError(th2);
        } else {
            aVar.f35844b.a(list);
        }
    }

    private void e(final a aVar, final List<b1.o> list, final Throwable th2) {
        aVar.f35843a.execute(new Runnable() { // from class: i1.a
            @Override // java.lang.Runnable
            public final void run() {
                b.d(th2, aVar, list);
            }
        });
    }

    private void j(List<b1.o> list, Throwable th2) {
        boolean z11;
        List<b1.o> listUnmodifiableList;
        Throwable th3;
        synchronized (this.f35838a) {
            try {
                if (th2 != null) {
                    z11 = this.f35841d == null || !this.f35840c.isEmpty();
                    this.f35841d = th2;
                    this.f35840c = Collections.EMPTY_LIST;
                } else {
                    n7.g.g(list);
                    boolean z12 = (this.f35841d == null && this.f35840c.equals(list)) ? false : true;
                    this.f35841d = null;
                    this.f35840c = list;
                    z11 = z12;
                }
                listUnmodifiableList = Collections.unmodifiableList(this.f35840c);
                th3 = this.f35841d;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        if (z11) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Data changed. Notifying ");
            sb2.append(this.f35839b.size());
            sb2.append(" observers. Error: ");
            sb2.append(th3 != null);
            Log.d("CameraPresenceSrc", sb2.toString());
            Iterator<a> it = this.f35839b.iterator();
            while (it.hasNext()) {
                e(it.next(), listUnmodifiableList, th3);
            }
        }
    }

    @Override // i1.v1
    public void a(Executor executor, v1.a<? super List<b1.o>> aVar) {
        List<b1.o> listUnmodifiableList;
        Throwable th2;
        n7.g.g(executor);
        n7.g.g(aVar);
        this.f35839b.add(new a(executor, aVar));
        synchronized (this.f35838a) {
            try {
                if (!this.f35842e && !this.f35839b.isEmpty()) {
                    Log.i("CameraPresenceSrc", "First observer added. Starting monitoring.");
                    this.f35842e = true;
                    f();
                }
                listUnmodifiableList = Collections.unmodifiableList(this.f35840c);
                th2 = this.f35841d;
            } catch (Throwable th3) {
                throw th3;
            }
        }
        e(new a(executor, aVar), listUnmodifiableList, th2);
    }

    @Override // i1.v1
    public void c(v1.a<? super List<b1.o>> aVar) {
        a next;
        n7.g.g(aVar);
        Iterator<a> it = this.f35839b.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (next.f35844b.equals(aVar)) {
                    break;
                }
            }
        }
        if (next != null) {
            this.f35839b.remove(next);
        }
        synchronized (this.f35838a) {
            try {
                if (this.f35842e && this.f35839b.isEmpty()) {
                    Log.i("CameraPresenceSrc", "Last observer removed. Stopping monitoring.");
                    this.f35842e = false;
                    g();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    protected abstract void f();

    protected abstract void g();

    protected void h(List<b1.o> list) {
        j(list, null);
    }

    protected void i(Throwable th2) {
        j(null, th2);
    }
}
