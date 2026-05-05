package z0;

import a1.h;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.core.InitializationException;
import androidx.camera.core.impl.CameraUpdateException;
import b1.p;
import b1.y0;
import c1.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import u0.w2;
import v0.o0;

/* JADX INFO: compiled from: Camera2CameraCoordinator.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements c1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o0 f91304b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f91303a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<String, List<String>> f91306d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Set<Set<String>> f91307e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<p> f91308f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f91309g = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<a.InterfaceC0181a> f91305c = new ArrayList();

    public a(o0 o0Var) {
        this.f91304b = o0Var;
        try {
            f(Arrays.asList(o0Var.d()));
        } catch (CameraAccessExceptionCompat | CameraUpdateException e11) {
            y0.d("Camera2CameraCoordinator", "Failed to get concurrent camera ids", e11);
        }
    }

    private void i(List<a.InterfaceC0181a> list, int i11, int i12) {
        Iterator<a.InterfaceC0181a> it = list.iterator();
        while (it.hasNext()) {
            it.next().a(i11, i12);
        }
    }

    @Override // c1.a
    public void a(a.InterfaceC0181a interfaceC0181a) {
        synchronized (this.f91303a) {
            this.f91305c.add(interfaceC0181a);
        }
    }

    @Override // c1.a
    public String c(String str) {
        synchronized (this.f91303a) {
            try {
                if (!this.f91306d.containsKey(str)) {
                    return null;
                }
                List<String> list = this.f91306d.get(str);
                if (list == null) {
                    return null;
                }
                for (String str2 : list) {
                    Iterator<p> it = this.f91308f.iterator();
                    while (it.hasNext()) {
                        if (str2.equals(h.a(it.next()).b())) {
                            return str2;
                        }
                    }
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // c1.a
    public int e() {
        int i11;
        synchronized (this.f91303a) {
            i11 = this.f91309g;
        }
        return i11;
    }

    @Override // i1.i1
    public void f(List<String> list) throws CameraUpdateException {
        HashMap map = new HashMap();
        HashSet hashSet = new HashSet();
        try {
            for (Set<String> set : this.f91304b.e()) {
                if (list.containsAll(set)) {
                    ArrayList arrayList = new ArrayList(set);
                    if (arrayList.size() >= 2) {
                        String str = (String) arrayList.get(0);
                        String str2 = (String) arrayList.get(1);
                        try {
                            if (w2.a(this.f91304b, str) && w2.a(this.f91304b, str2)) {
                                hashSet.add(new HashSet(Arrays.asList(str, str2)));
                                if (!map.containsKey(str)) {
                                    map.put(str, new ArrayList());
                                }
                                ((List) map.get(str)).add(str2);
                                if (!map.containsKey(str2)) {
                                    map.put(str2, new ArrayList());
                                }
                                ((List) map.get(str2)).add(str);
                            }
                        } catch (InitializationException unused) {
                            y0.a("Camera2CameraCoordinator", "Concurrent camera id pair: (" + str + ", " + str + ") is not backward compatible");
                        }
                    }
                }
            }
            synchronized (this.f91303a) {
                this.f91306d = map;
                this.f91307e = hashSet;
                y0.a("Camera2CameraCoordinator", "Updated concurrent camera map: " + this.f91306d);
            }
        } catch (CameraAccessExceptionCompat e11) {
            throw new CameraUpdateException("Failed to retrieve concurrent camera id info.", e11);
        }
    }

    @Override // c1.a
    public void h(int i11) {
        synchronized (this.f91303a) {
            try {
                int i12 = this.f91309g;
                if (i11 == i12) {
                    return;
                }
                this.f91309g = i11;
                ArrayList arrayList = new ArrayList(this.f91305c);
                if (i12 == 2 && i11 != 2) {
                    this.f91308f.clear();
                }
                i(arrayList, i12, i11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // c1.a
    public void shutdown() {
        synchronized (this.f91303a) {
            this.f91305c.clear();
            this.f91306d.clear();
            this.f91308f.clear();
            this.f91307e.clear();
            this.f91309g = 0;
        }
    }
}
