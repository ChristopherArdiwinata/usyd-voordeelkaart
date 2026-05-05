package androidx.camera.core.impl;

import androidx.camera.core.impl.c0;
import androidx.camera.core.impl.e0;
import androidx.camera.core.impl.w;
import b1.y0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: UseCaseAttachState.java */
/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f3907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, b> f3908b = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: UseCaseAttachState.java */
    interface a {
        boolean a(b bVar);
    }

    /* JADX INFO: compiled from: UseCaseAttachState.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final w f3909a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d0<?> f3910b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final x f3911c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List<e0.b> f3912d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f3913e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f3914f = false;

        b(w wVar, d0<?> d0Var, x xVar, List<e0.b> list) {
            this.f3909a = wVar;
            this.f3910b = d0Var;
            this.f3911c = xVar;
            this.f3912d = list;
        }

        boolean a() {
            return this.f3914f;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean b() {
            return this.f3913e;
        }

        public List<e0.b> c() {
            return this.f3912d;
        }

        public w d() {
            return this.f3909a;
        }

        public x e() {
            return this.f3911c;
        }

        public d0<?> f() {
            return this.f3910b;
        }

        void g(boolean z11) {
            this.f3914f = z11;
        }

        void h(boolean z11) {
            this.f3913e = z11;
        }

        public String toString() {
            return "UseCaseAttachInfo{mSessionConfig=" + this.f3909a + ", mUseCaseConfig=" + this.f3910b + ", mStreamSpec=" + this.f3911c + ", mCaptureTypes=" + this.f3912d + ", mAttached=" + this.f3913e + ", mActive=" + this.f3914f + '}';
        }
    }

    public c0(String str) {
        this.f3907a = str;
    }

    public static /* synthetic */ boolean a(b bVar) {
        return bVar.a() && bVar.b();
    }

    private b k(String str, w wVar, d0<?> d0Var, x xVar, List<e0.b> list) {
        b bVar = this.f3908b.get(str);
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b(wVar, d0Var, xVar, list);
        this.f3908b.put(str, bVar2);
        return bVar2;
    }

    private Collection<w> l(a aVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b> entry : this.f3908b.entrySet()) {
            if (aVar == null || aVar.a(entry.getValue())) {
                arrayList.add(entry.getValue().d());
            }
        }
        return arrayList;
    }

    private Collection<d0<?>> m(a aVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b> entry : this.f3908b.entrySet()) {
            if (aVar == null || aVar.a(entry.getValue())) {
                arrayList.add(entry.getValue().f());
            }
        }
        return arrayList;
    }

    private Collection<b> n(a aVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b> entry : this.f3908b.entrySet()) {
            if (aVar == null || aVar.a(entry.getValue())) {
                arrayList.add(entry.getValue());
            }
        }
        return arrayList;
    }

    public w.h e() {
        w.h hVar = new w.h();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b> entry : this.f3908b.entrySet()) {
            b value = entry.getValue();
            if (value.a() && value.b()) {
                String key = entry.getKey();
                hVar.b(value.d());
                arrayList.add(key);
            }
        }
        y0.a("UseCaseAttachState", "Active and attached use case: " + arrayList + " for camera: " + this.f3907a);
        return hVar;
    }

    public Collection<w> f() {
        return Collections.unmodifiableCollection(l(new a() { // from class: androidx.camera.core.impl.a0
            @Override // androidx.camera.core.impl.c0.a
            public final boolean a(c0.b bVar) {
                return c0.a(bVar);
            }
        }));
    }

    public w.h g() {
        w.h hVar = new w.h();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b> entry : this.f3908b.entrySet()) {
            b value = entry.getValue();
            if (value.b()) {
                hVar.b(value.d());
                arrayList.add(entry.getKey());
            }
        }
        y0.a("UseCaseAttachState", "All use case: " + arrayList + " for camera: " + this.f3907a);
        return hVar;
    }

    public Collection<w> h() {
        return Collections.unmodifiableCollection(l(new a() { // from class: androidx.camera.core.impl.y
            @Override // androidx.camera.core.impl.c0.a
            public final boolean a(c0.b bVar) {
                return bVar.b();
            }
        }));
    }

    public Collection<d0<?>> i() {
        return Collections.unmodifiableCollection(m(new a() { // from class: androidx.camera.core.impl.z
            @Override // androidx.camera.core.impl.c0.a
            public final boolean a(c0.b bVar) {
                return bVar.b();
            }
        }));
    }

    public Collection<b> j() {
        return Collections.unmodifiableCollection(n(new a() { // from class: androidx.camera.core.impl.b0
            @Override // androidx.camera.core.impl.c0.a
            public final boolean a(c0.b bVar) {
                return bVar.b();
            }
        }));
    }

    public boolean o(String str) {
        if (this.f3908b.containsKey(str)) {
            return this.f3908b.get(str).b();
        }
        return false;
    }

    public void p(String str) {
        this.f3908b.remove(str);
    }

    public void q(String str, w wVar, d0<?> d0Var, x xVar, List<e0.b> list) {
        k(str, wVar, d0Var, xVar, list).g(true);
    }

    public void r(String str, w wVar, d0<?> d0Var, x xVar, List<e0.b> list) {
        k(str, wVar, d0Var, xVar, list).h(true);
        u(str, wVar, d0Var, xVar, list);
    }

    public void s(String str) {
        if (this.f3908b.containsKey(str)) {
            b bVar = this.f3908b.get(str);
            bVar.h(false);
            if (bVar.a()) {
                return;
            }
            this.f3908b.remove(str);
        }
    }

    public void t(String str) {
        if (this.f3908b.containsKey(str)) {
            b bVar = this.f3908b.get(str);
            bVar.g(false);
            if (bVar.b()) {
                return;
            }
            this.f3908b.remove(str);
        }
    }

    public void u(String str, w wVar, d0<?> d0Var, x xVar, List<e0.b> list) {
        if (this.f3908b.containsKey(str)) {
            b bVar = new b(wVar, d0Var, xVar, list);
            b bVar2 = this.f3908b.get(str);
            bVar.h(bVar2.b());
            bVar.g(bVar2.a());
            this.f3908b.put(str, bVar);
        }
    }
}
