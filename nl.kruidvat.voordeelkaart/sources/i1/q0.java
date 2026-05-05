package i1;

import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import androidx.camera.core.impl.CameraUpdateException;
import androidx.concurrent.futures.c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: CameraRepository.java */
/* JADX INFO: loaded from: classes.dex */
public class q0 implements i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f35961a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, e0> f35962b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<e0> f35963c = new HashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.common.util.concurrent.f<Void> f35964d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c.a<Void> f35965e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c0 f35966f;

    public static /* synthetic */ void i(q0 q0Var, e0 e0Var) {
        synchronized (q0Var.f35961a) {
            try {
                q0Var.f35963c.remove(e0Var);
                if (q0Var.f35963c.isEmpty()) {
                    n7.g.g(q0Var.f35965e);
                    q0Var.f35965e.c(null);
                    q0Var.f35965e = null;
                    q0Var.f35964d = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static /* synthetic */ Object j(q0 q0Var, c.a aVar) {
        synchronized (q0Var.f35961a) {
            q0Var.f35965e = aVar;
        }
        return "CameraRepository-deinit";
    }

    @Override // i1.i1
    public void f(List<String> list) throws CameraUpdateException {
        HashSet<String> hashSet;
        HashMap map = new HashMap();
        synchronized (this.f35961a) {
            hashSet = new HashSet(list);
            hashSet.removeAll(this.f35962b.keySet());
        }
        try {
            for (String str : hashSet) {
                map.put(str, this.f35966f.b(str));
            }
            synchronized (this.f35961a) {
                try {
                    HashSet hashSet2 = new HashSet(this.f35962b.keySet());
                    hashSet2.removeAll(list);
                    ArrayList<e0> arrayList = new ArrayList();
                    Iterator it = hashSet2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(this.f35962b.get((String) it.next()));
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (String str2 : list) {
                        if (this.f35962b.containsKey(str2)) {
                            linkedHashMap.put(str2, this.f35962b.get(str2));
                        } else {
                            linkedHashMap.put(str2, (e0) map.get(str2));
                        }
                    }
                    this.f35962b.clear();
                    this.f35962b.putAll(linkedHashMap);
                    for (e0 e0Var : arrayList) {
                        if (e0Var != null) {
                            e0Var.d();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (CameraUnavailableException e11) {
            throw new CameraUpdateException("Failed to create CameraInternal", e11);
        }
    }

    public com.google.common.util.concurrent.f<Void> k() {
        synchronized (this.f35961a) {
            try {
                if (this.f35962b.isEmpty()) {
                    com.google.common.util.concurrent.f<Void> fVarP = this.f35964d;
                    if (fVarP == null) {
                        fVarP = l1.n.p(null);
                    }
                    return fVarP;
                }
                com.google.common.util.concurrent.f<Void> fVarA = this.f35964d;
                if (fVarA == null) {
                    fVarA = androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: i1.o0
                        @Override // androidx.concurrent.futures.c.InterfaceC0062c
                        public final Object a(c.a aVar) {
                            return q0.j(this.f35950a, aVar);
                        }
                    });
                    this.f35964d = fVarA;
                }
                this.f35963c.addAll(this.f35962b.values());
                for (final e0 e0Var : this.f35962b.values()) {
                    e0Var.a().h(new Runnable() { // from class: i1.p0
                        @Override // java.lang.Runnable
                        public final void run() {
                            q0.i(this.f35956a, e0Var);
                        }
                    }, k1.a.a());
                }
                this.f35962b.clear();
                return fVarA;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public e0 l(String str) {
        e0 e0Var;
        synchronized (this.f35961a) {
            try {
                e0Var = this.f35962b.get(str);
                if (e0Var == null) {
                    throw new IllegalArgumentException("Invalid camera: " + str);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return e0Var;
    }

    public LinkedHashSet<e0> m() {
        LinkedHashSet<e0> linkedHashSet;
        synchronized (this.f35961a) {
            linkedHashSet = new LinkedHashSet<>(this.f35962b.values());
        }
        return linkedHashSet;
    }

    public void n(c0 c0Var) throws InitializationException {
        this.f35966f = c0Var;
        synchronized (this.f35961a) {
            try {
                for (String str : c0Var.d()) {
                    b1.y0.a("CameraRepository", "Added camera: " + str);
                    e0 e0VarPut = this.f35962b.put(str, c0Var.b(str));
                    if (e0VarPut != null) {
                        e0VarPut.a();
                    }
                }
            } catch (CameraUnavailableException e11) {
                throw new InitializationException(e11);
            }
        }
    }
}
