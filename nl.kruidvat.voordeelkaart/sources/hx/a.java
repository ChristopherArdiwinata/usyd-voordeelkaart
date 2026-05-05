package hx;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import hx.a.b;
import ir.c;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: MapObjectManager.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a<O, C extends b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final c f35722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, C> f35723b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final Map<O, C> f35724c = new HashMap();

    /* JADX INFO: renamed from: hx.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MapObjectManager.java */
    class RunnableC0501a implements Runnable {
        RunnableC0501a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.k();
        }
    }

    /* JADX INFO: compiled from: MapObjectManager.java */
    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set<O> f35726a = new LinkedHashSet();

        public b() {
        }

        protected void a(O o11) {
            this.f35726a.add(o11);
            a.this.f35724c.put(o11, this);
        }

        public void b() {
            for (O o11 : this.f35726a) {
                a.this.j(o11);
                a.this.f35724c.remove(o11);
            }
            this.f35726a.clear();
        }

        protected boolean c(O o11) {
            if (!this.f35726a.remove(o11)) {
                return false;
            }
            a.this.f35724c.remove(o11);
            a.this.j(o11);
            return true;
        }
    }

    public a(@NonNull c cVar) {
        this.f35722a = cVar;
        new Handler(Looper.getMainLooper()).post(new RunnableC0501a());
    }

    public boolean i(O o11) {
        C c11 = this.f35724c.get(o11);
        return c11 != null && c11.c(o11);
    }

    protected abstract void j(O o11);

    abstract void k();
}
