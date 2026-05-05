package mu;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.InvalidRegistrarException;
import com.google.firebase.components.MissingDependencyException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import mu.n;

/* JADX INFO: compiled from: ComponentRuntime.java */
/* JADX INFO: loaded from: classes4.dex */
public class n implements d, fv.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final yv.b<Set<Object>> f50062i = new yv.b() { // from class: mu.j
        @Override // yv.b
        public final Object get() {
            return Collections.EMPTY_SET;
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<c<?>, yv.b<?>> f50063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<a0<?>, yv.b<?>> f50064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<a0<?>, u<?>> f50065c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<yv.b<ComponentRegistrar>> f50066d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Set<String> f50067e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final s f50068f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicReference<Boolean> f50069g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final i f50070h;

    public static /* synthetic */ Object j(n nVar, c cVar) {
        nVar.getClass();
        return cVar.h().a(new b0(cVar, nVar));
    }

    public static b m(Executor executor) {
        return new b(executor);
    }

    private void n(List<c<?>> list) {
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator<yv.b<ComponentRegistrar>> it = this.f50066d.iterator();
            while (it.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = it.next().get();
                    if (componentRegistrar != null) {
                        list.addAll(this.f50070h.a(componentRegistrar));
                        it.remove();
                    }
                } catch (InvalidRegistrarException e11) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e11);
                }
            }
            Iterator<c<?>> it2 = list.iterator();
            while (it2.hasNext()) {
                Object[] array = it2.next().j().toArray();
                int length = array.length;
                int i11 = 0;
                while (true) {
                    if (i11 < length) {
                        Object obj = array[i11];
                        if (obj.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                            if (this.f50067e.contains(obj.toString())) {
                                it2.remove();
                                break;
                            }
                            this.f50067e.add(obj.toString());
                        }
                        i11++;
                    }
                }
            }
            if (this.f50063a.isEmpty()) {
                p.a(list);
            } else {
                ArrayList arrayList2 = new ArrayList(this.f50063a.keySet());
                arrayList2.addAll(list);
                p.a(arrayList2);
            }
            for (final c<?> cVar : list) {
                this.f50063a.put(cVar, new t(new yv.b() { // from class: mu.k
                    @Override // yv.b
                    public final Object get() {
                        return n.j(this.f50056a, cVar);
                    }
                }));
            }
            arrayList.addAll(t(list));
            arrayList.addAll(u());
            s();
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            ((Runnable) it3.next()).run();
        }
        r();
    }

    private void o(Map<c<?>, yv.b<?>> map, boolean z11) {
        for (Map.Entry<c<?>, yv.b<?>> entry : map.entrySet()) {
            c<?> key = entry.getKey();
            yv.b<?> value = entry.getValue();
            if (key.n() || (key.o() && z11)) {
                value.get();
            }
        }
        this.f50068f.d();
    }

    private static <T> List<T> q(Iterable<T> iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    private void r() {
        Boolean bool = this.f50069g.get();
        if (bool != null) {
            o(this.f50063a, bool.booleanValue());
        }
    }

    private void s() {
        for (c<?> cVar : this.f50063a.keySet()) {
            for (q qVar : cVar.g()) {
                if (qVar.g() && !this.f50065c.containsKey(qVar.c())) {
                    this.f50065c.put(qVar.c(), u.b(Collections.EMPTY_SET));
                } else if (this.f50064b.containsKey(qVar.c())) {
                    continue;
                } else {
                    if (qVar.f()) {
                        throw new MissingDependencyException(String.format("Unsatisfied dependency for component %s: %s", cVar, qVar.c()));
                    }
                    if (!qVar.g()) {
                        this.f50064b.put(qVar.c(), y.e());
                    }
                }
            }
        }
    }

    private List<Runnable> t(List<c<?>> list) {
        ArrayList arrayList = new ArrayList();
        for (c<?> cVar : list) {
            if (cVar.p()) {
                final yv.b<?> bVar = this.f50063a.get(cVar);
                for (a0<? super Object> a0Var : cVar.j()) {
                    if (this.f50064b.containsKey(a0Var)) {
                        final y yVar = (y) this.f50064b.get(a0Var);
                        arrayList.add(new Runnable() { // from class: mu.l
                            @Override // java.lang.Runnable
                            public final void run() {
                                yVar.g(bVar);
                            }
                        });
                    } else {
                        this.f50064b.put(a0Var, bVar);
                    }
                }
            }
        }
        return arrayList;
    }

    private List<Runnable> u() {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (Map.Entry<c<?>, yv.b<?>> entry : this.f50063a.entrySet()) {
            c<?> key = entry.getKey();
            if (!key.p()) {
                yv.b<?> value = entry.getValue();
                for (a0<? super Object> a0Var : key.j()) {
                    if (!map.containsKey(a0Var)) {
                        map.put(a0Var, new HashSet());
                    }
                    ((Set) map.get(a0Var)).add(value);
                }
            }
        }
        for (Map.Entry entry2 : map.entrySet()) {
            if (this.f50065c.containsKey(entry2.getKey())) {
                final u<?> uVar = this.f50065c.get(entry2.getKey());
                for (final yv.b bVar : (Set) entry2.getValue()) {
                    arrayList.add(new Runnable() { // from class: mu.m
                        @Override // java.lang.Runnable
                        public final void run() {
                            uVar.a(bVar);
                        }
                    });
                }
            } else {
                this.f50065c.put((a0) entry2.getKey(), u.b((Collection) entry2.getValue()));
            }
        }
        return arrayList;
    }

    @Override // mu.d
    public <T> yv.a<T> b(a0<T> a0Var) {
        yv.b<T> bVarE = e(a0Var);
        return bVarE == null ? y.e() : bVarE instanceof y ? (y) bVarE : y.f(bVarE);
    }

    @Override // mu.d
    public synchronized <T> yv.b<T> e(a0<T> a0Var) {
        z.c(a0Var, "Null interface requested.");
        return (yv.b) this.f50064b.get(a0Var);
    }

    @Override // mu.d
    public synchronized <T> yv.b<Set<T>> h(a0<T> a0Var) {
        u<?> uVar = this.f50065c.get(a0Var);
        if (uVar != null) {
            return uVar;
        }
        return (yv.b<Set<T>>) f50062i;
    }

    public void p(boolean z11) {
        HashMap map;
        if (androidx.camera.view.i.a(this.f50069g, null, Boolean.valueOf(z11))) {
            synchronized (this) {
                map = new HashMap(this.f50063a);
            }
            o(map, z11);
        }
    }

    private n(Executor executor, Iterable<yv.b<ComponentRegistrar>> iterable, Collection<c<?>> collection, i iVar) {
        this.f50063a = new HashMap();
        this.f50064b = new HashMap();
        this.f50065c = new HashMap();
        this.f50067e = new HashSet();
        this.f50069g = new AtomicReference<>();
        s sVar = new s(executor);
        this.f50068f = sVar;
        this.f50070h = iVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(c.q(sVar, s.class, kv.d.class, kv.c.class));
        arrayList.add(c.q(this, fv.a.class, new Class[0]));
        for (c<?> cVar : collection) {
            if (cVar != null) {
                arrayList.add(cVar);
            }
        }
        this.f50066d = q(iterable);
        n(arrayList);
    }

    /* JADX INFO: compiled from: ComponentRuntime.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Executor f50071a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<yv.b<ComponentRegistrar>> f50072b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List<c<?>> f50073c = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private i f50074d = i.f50055a;

        b(Executor executor) {
            this.f50071a = executor;
        }

        public b b(c<?> cVar) {
            this.f50073c.add(cVar);
            return this;
        }

        public b c(final ComponentRegistrar componentRegistrar) {
            this.f50072b.add(new yv.b() { // from class: mu.o
                @Override // yv.b
                public final Object get() {
                    return n.b.a(componentRegistrar);
                }
            });
            return this;
        }

        public b d(Collection<yv.b<ComponentRegistrar>> collection) {
            this.f50072b.addAll(collection);
            return this;
        }

        public n e() {
            return new n(this.f50071a, this.f50072b, this.f50073c, this.f50074d);
        }

        public b f(i iVar) {
            this.f50074d = iVar;
            return this;
        }

        public static /* synthetic */ ComponentRegistrar a(ComponentRegistrar componentRegistrar) {
            return componentRegistrar;
        }
    }
}
