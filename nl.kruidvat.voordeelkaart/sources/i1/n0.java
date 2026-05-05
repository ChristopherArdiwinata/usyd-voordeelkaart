package i1;

import androidx.view.AbstractC1396f0;
import b1.o;
import b1.t;
import com.adyen.threeds2.R;
import i1.v1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;

/* JADX INFO: compiled from: CameraPresenseProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001a2\u00020\u0001:\u0003.1,B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u000f\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0019\u0010\u0014J\u000f\u0010\u001a\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001d\u001a\u00020\t2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\fH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010 \u001a\u00020\t2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070\fH\u0002¢\u0006\u0004\b \u0010\u001eJ\u001d\u0010%\u001a\u00020\t2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\t¢\u0006\u0004\b'\u0010\u001bJ\u0015\u0010*\u001a\u00020\t2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00100\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u0010$\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R$\u00108\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010<\u001a\u000609R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u001c\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010C\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020(0D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020H0D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010FR&\u0010O\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020M0L0K8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b*\u0010N¨\u0006P"}, d2 = {"Li1/n0;", "", "Ljava/util/concurrent/Executor;", "backgroundExecutor", "<init>", "(Ljava/util/concurrent/Executor;)V", "", "Lb1/o;", "newFilteredIdentifiers", "Ll30/j0;", "t", "(Ljava/util/List;)V", "", "addedCameras", "removedCameras", "s", "(Ljava/util/Set;Ljava/util/Set;)V", "", "systemCameraId", "n", "(Ljava/lang/String;)V", "Li1/d0;", "cameraInfoInternal", "w", "(Li1/d0;)V", "u", "l", "()V", "addedIds", "o", "(Ljava/util/Set;)V", "removedIds", "q", "Li1/c0;", "cameraFactory", "Li1/q0;", "cameraRepository", "A", "(Li1/c0;Li1/q0;)V", "z", "Li1/i1;", "listener", "k", "(Li1/i1;)V", "a", "Ljava/util/concurrent/Executor;", "b", "Ljava/lang/Object;", "observerLock", "c", "Li1/c0;", "d", "Li1/q0;", "Li1/v1;", "e", "Li1/v1;", "sourcePresenceObservable", "Li1/n0$c;", "f", "Li1/n0$c;", "sourceObserver", "g", "Ljava/util/List;", "currentFilteredIds", "Ljava/util/concurrent/atomic/AtomicBoolean;", "h", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isMonitoring", "Ljava/util/concurrent/CopyOnWriteArrayList;", "i", "Ljava/util/concurrent/CopyOnWriteArrayList;", "dependentInternalListeners", "Li1/n0$b;", "j", "publicApiListeners", "", "Landroidx/lifecycle/l0;", "Lb1/t;", "Ljava/util/Map;", "cameraStateObservers", "camera-core_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Executor backgroundExecutor;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Object observerLock;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private c0 cameraFactory;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private q0 cameraRepository;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private v1<List<b1.o>> sourcePresenceObservable;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final c sourceObserver;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private volatile List<b1.o> currentFilteredIds;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final AtomicBoolean isMonitoring;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final CopyOnWriteArrayList<i1> dependentInternalListeners;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final CopyOnWriteArrayList<ListenerWrapper> publicApiListeners;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final Map<String, androidx.view.l0<b1.t>> cameraStateObservers;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i1.n0$b, reason: from toString */
    /* JADX INFO: compiled from: CameraPresenseProvider.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Li1/n0$b;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/concurrent/Executor;", "a", "Ljava/util/concurrent/Executor;", "()Ljava/util/concurrent/Executor;", "executor", "Lb1/q;", "listener", "Lb1/q;", "b", "()Lb1/q;", "camera-core_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* data */ class ListenerWrapper {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final Executor executor;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Executor getExecutor() {
            return this.executor;
        }

        public final b1.q b() {
            return null;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (other instanceof ListenerWrapper) {
                return kotlin.jvm.internal.s.e(null, null) && kotlin.jvm.internal.s.e(this.executor, ((ListenerWrapper) other).executor);
            }
            return false;
        }

        public int hashCode() {
            throw null;
        }

        public String toString() {
            return "ListenerWrapper(listener=" + ((Object) null) + ", executor=" + this.executor + ')';
        }
    }

    /* JADX INFO: compiled from: CameraPresenseProvider.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\b\u001a\u00020\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Li1/n0$c;", "Li1/v1$a;", "", "Lb1/o;", "<init>", "(Li1/n0;)V", "rawCameraIdentifiers", "Ll30/j0;", "b", "(Ljava/util/List;)V", "", "t", "onError", "(Ljava/lang/Throwable;)V", "camera-core_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private final class c implements v1.a<List<? extends b1.o>> {
        public c() {
        }

        @Override // i1.v1.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(List<b1.o> rawCameraIdentifiers) {
            c0 c0Var;
            List<String> listN;
            if (n0.this.isMonitoring.get() && (c0Var = n0.this.cameraFactory) != null) {
                if (rawCameraIdentifiers != null) {
                    listN = new ArrayList<>(kotlin.collections.u.y(rawCameraIdentifiers, 10));
                    Iterator<T> it = rawCameraIdentifiers.iterator();
                    while (it.hasNext()) {
                        listN.add(((b1.o) it.next()).c());
                    }
                } else {
                    listN = kotlin.collections.u.n();
                }
                try {
                    c0Var.e(listN);
                    Set<String> setD = c0Var.d();
                    kotlin.jvm.internal.s.h(setD, "getAvailableCameraIds(...)");
                    Set<String> set = setD;
                    ArrayList arrayList = new ArrayList(kotlin.collections.u.y(set, 10));
                    for (String str : set) {
                        o.Companion companion = b1.o.INSTANCE;
                        kotlin.jvm.internal.s.f(str);
                        arrayList.add(o.Companion.d(companion, str, null, null, 6, null));
                    }
                    n0.this.t(arrayList);
                } catch (Exception e11) {
                    b1.y0.d("CameraPresencePrvdr", "CameraFactory failed to update. Triggering refresh.", e11);
                    v1 v1Var = n0.this.sourcePresenceObservable;
                    if (v1Var != null) {
                        v1Var.b();
                    }
                }
            }
        }

        @Override // i1.v1.a
        public void onError(Throwable t11) {
            kotlin.jvm.internal.s.i(t11, "t");
            if (n0.this.isMonitoring.get()) {
                b1.y0.d("CameraPresencePrvdr", "Error from source camera presence observable. Triggering refresh.", t11);
                v1 v1Var = n0.this.sourcePresenceObservable;
                if (v1Var != null) {
                    v1Var.b();
                }
            }
        }
    }

    public n0(Executor backgroundExecutor) {
        kotlin.jvm.internal.s.i(backgroundExecutor, "backgroundExecutor");
        this.backgroundExecutor = backgroundExecutor;
        this.observerLock = new Object();
        this.sourceObserver = new c();
        this.currentFilteredIds = kotlin.collections.u.n();
        this.isMonitoring = new AtomicBoolean(false);
        this.dependentInternalListeners = new CopyOnWriteArrayList<>();
        this.publicApiListeners = new CopyOnWriteArrayList<>();
        this.cameraStateObservers = new LinkedHashMap();
    }

    private final void l() {
        synchronized (this.observerLock) {
            if (this.cameraStateObservers.isEmpty()) {
                return;
            }
            Map mapU = kotlin.collections.r0.u(this.cameraStateObservers);
            this.cameraStateObservers.clear();
            l30.j0 j0Var = l30.j0.f45804a;
            q0 q0Var = this.cameraRepository;
            if (q0Var != null) {
                LinkedHashSet<e0> linkedHashSetM = q0Var.m();
                kotlin.jvm.internal.s.h(linkedHashSetM, "getCameras(...)");
                final ArrayList arrayList = new ArrayList(kotlin.collections.u.y(linkedHashSetM, 10));
                Iterator<T> it = linkedHashSetM.iterator();
                while (it.hasNext()) {
                    arrayList.add(((e0) it.next()).m());
                }
                b1.y0.a("CameraPresencePrvdr", "Clearing all " + mapU.size() + " state observers.");
                ArrayList arrayList2 = new ArrayList(mapU.size());
                for (Map.Entry entry : mapU.entrySet()) {
                    final String str = (String) entry.getKey();
                    final androidx.view.l0 l0Var = (androidx.view.l0) entry.getValue();
                    k1.a.d().execute(new Runnable() { // from class: i1.m0
                        @Override // java.lang.Runnable
                        public final void run() {
                            n0.m(arrayList, l0Var, str);
                        }
                    });
                    arrayList2.add(l30.j0.f45804a);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(List list, androidx.view.l0 l0Var, String str) {
        Object next;
        AbstractC1396f0<b1.t> abstractC1396f0C;
        try {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (kotlin.jvm.internal.s.e(((d0) next).f(), str)) {
                        break;
                    }
                }
            }
            d0 d0Var = (d0) next;
            if (d0Var == null || (abstractC1396f0C = d0Var.c()) == null) {
                return;
            }
            abstractC1396f0C.m(l0Var);
        } catch (IllegalArgumentException unused) {
        }
    }

    private final void n(String systemCameraId) {
        q0 q0Var = this.cameraRepository;
        if (q0Var == null) {
            return;
        }
        try {
            e0 e0VarL = q0Var.l(systemCameraId);
            kotlin.jvm.internal.s.h(e0VarL, "getCamera(...)");
            d0 d0VarM = e0VarL.m();
            kotlin.jvm.internal.s.h(d0VarM, "getCameraInfoInternal(...)");
            w(d0VarM);
        } catch (IllegalArgumentException unused) {
            b1.y0.l("CameraPresencePrvdr", "CameraInternal not found for " + systemCameraId + ". Cannot setup state observer.");
        }
    }

    private final void o(final Set<b1.o> addedIds) {
        for (final ListenerWrapper listenerWrapper : this.publicApiListeners) {
            listenerWrapper.getExecutor().execute(new Runnable() { // from class: i1.j0
                @Override // java.lang.Runnable
                public final void run() {
                    n0.p(listenerWrapper, addedIds);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(ListenerWrapper listenerWrapper, Set set) {
        listenerWrapper.b();
        throw null;
    }

    private final void q(final Set<b1.o> removedIds) {
        for (final ListenerWrapper listenerWrapper : this.publicApiListeners) {
            listenerWrapper.getExecutor().execute(new Runnable() { // from class: i1.h0
                @Override // java.lang.Runnable
                public final void run() {
                    n0.r(listenerWrapper, removedIds);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(ListenerWrapper listenerWrapper, Set set) {
        listenerWrapper.b();
        throw null;
    }

    private final void s(Set<b1.o> addedCameras, Set<b1.o> removedCameras) {
        if (!addedCameras.isEmpty()) {
            b1.y0.e("CameraPresencePrvdr", "Notifying " + addedCameras.size() + " cameras added.");
            o(addedCameras);
        }
        if (removedCameras.isEmpty()) {
            return;
        }
        b1.y0.e("CameraPresencePrvdr", "Notifying " + removedCameras.size() + " cameras removed.");
        q(removedCameras);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t(List<b1.o> newFilteredIdentifiers) {
        List listK1 = kotlin.collections.u.k1(this.currentFilteredIds);
        if (kotlin.jvm.internal.s.e(newFilteredIdentifiers, listK1)) {
            return;
        }
        Set setP1 = kotlin.collections.u.p1(listK1);
        Set setP12 = kotlin.collections.u.p1(newFilteredIdentifiers);
        Set<b1.o> setJ = kotlin.collections.a1.j(setP12, setP1);
        Set<b1.o> setJ2 = kotlin.collections.a1.j(setP1, setP12);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(kotlin.collections.u.y(newFilteredIdentifiers, 10));
        Iterator<T> it = newFilteredIdentifiers.iterator();
        while (it.hasNext()) {
            arrayList2.add(((b1.o) it.next()).c());
        }
        try {
            Iterator<T> it2 = setJ2.iterator();
            while (it2.hasNext()) {
                u(((b1.o) it2.next()).c());
            }
            q0 q0Var = this.cameraRepository;
            if (q0Var != null) {
                b1.y0.a("CameraPresencePrvdr", "Updating CameraRepository...");
                q0Var.f(arrayList2);
                arrayList.add(q0Var);
                b1.y0.a("CameraPresencePrvdr", "CameraRepository updated successfully.");
            }
            if (!this.dependentInternalListeners.isEmpty()) {
                b1.y0.a("CameraPresencePrvdr", "Updating " + this.dependentInternalListeners.size() + " dependent listeners...");
                for (i1 i1Var : this.dependentInternalListeners) {
                    i1Var.f(arrayList2);
                    kotlin.jvm.internal.s.f(i1Var);
                    arrayList.add(i1Var);
                }
            }
            this.currentFilteredIds = newFilteredIdentifiers;
            Iterator<T> it3 = setJ.iterator();
            while (it3.hasNext()) {
                n(((b1.o) it3.next()).c());
            }
            s(setJ, setJ2);
        } catch (Exception e11) {
            b1.y0.d("CameraPresencePrvdr", "A core module failed to update. Rolling back changes.", e11);
            ArrayList arrayList3 = new ArrayList(kotlin.collections.u.y(listK1, 10));
            Iterator it4 = listK1.iterator();
            while (it4.hasNext()) {
                arrayList3.add(((b1.o) it4.next()).c());
            }
            for (i1 i1Var2 : kotlin.collections.u.U(arrayList)) {
                try {
                    i1Var2.f(arrayList3);
                } catch (Exception e12) {
                    b1.y0.d("CameraPresencePrvdr", "Failed to rollback listener: " + i1Var2, e12);
                }
            }
            Iterator<T> it5 = setJ2.iterator();
            while (it5.hasNext()) {
                n(((b1.o) it5.next()).c());
            }
            Iterator<T> it6 = setJ.iterator();
            while (it6.hasNext()) {
                u(((b1.o) it6.next()).c());
            }
        }
    }

    private final void u(String systemCameraId) {
        synchronized (this.observerLock) {
            final androidx.view.l0<b1.t> l0VarRemove = this.cameraStateObservers.remove(systemCameraId);
            q0 q0Var = this.cameraRepository;
            if (l0VarRemove != null && q0Var != null) {
                try {
                    final e0 e0VarL = q0Var.l(systemCameraId);
                    kotlin.jvm.internal.s.h(e0VarL, "getCamera(...)");
                    k1.a.d().execute(new Runnable() { // from class: i1.i0
                        @Override // java.lang.Runnable
                        public final void run() {
                            n0.v(e0VarL, l0VarRemove);
                        }
                    });
                    b1.y0.a("CameraPresencePrvdr", "Removed state observer for: " + systemCameraId);
                } catch (IllegalArgumentException unused) {
                }
            }
            l30.j0 j0Var = l30.j0.f45804a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(e0 e0Var, androidx.view.l0 l0Var) {
        e0Var.m().c().m(l0Var);
    }

    private final void w(final d0 cameraInfoInternal) {
        final String strF = cameraInfoInternal.f();
        kotlin.jvm.internal.s.h(strF, "getCameraId(...)");
        if (this.isMonitoring.get()) {
            synchronized (this.observerLock) {
                if (this.cameraStateObservers.containsKey(strF)) {
                    return;
                }
                final androidx.view.l0<b1.t> l0Var = new androidx.view.l0() { // from class: i1.k0
                    @Override // androidx.view.l0
                    public final void a(Object obj) {
                        n0.x(this.f35910a, strF, (b1.t) obj);
                    }
                };
                k1.a.d().execute(new Runnable() { // from class: i1.l0
                    @Override // java.lang.Runnable
                    public final void run() {
                        n0.y(cameraInfoInternal, l0Var);
                    }
                });
                this.cameraStateObservers.put(strF, l0Var);
                b1.y0.a("CameraPresencePrvdr", "Registered state observer for camera: " + strF);
                l30.j0 j0Var = l30.j0.f45804a;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x(n0 n0Var, String str, b1.t tVar) {
        if (!n0Var.isMonitoring.get()) {
            b1.y0.a("CameraPresencePrvdr", "Ignore camera state change handling since already stop monitoring");
            return;
        }
        if ((tVar != null ? tVar.c() : null) == null) {
            if ((tVar != null ? tVar.d() : null) != t.b.CLOSED) {
                return;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Camera ");
        sb2.append(str);
        sb2.append(" state changed to ");
        sb2.append(tVar.d());
        sb2.append(" with error: ");
        t.a aVarC = tVar.c();
        sb2.append(aVarC != null ? Integer.valueOf(aVarC.d()) : null);
        sb2.append(". Triggering refresh.");
        b1.y0.l("CameraPresencePrvdr", sb2.toString());
        v1<List<b1.o>> v1Var = n0Var.sourcePresenceObservable;
        if (v1Var != null) {
            v1Var.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(d0 d0Var, androidx.view.l0 l0Var) {
        d0Var.c().i(l0Var);
    }

    public final void A(c0 cameraFactory, q0 cameraRepository) {
        kotlin.jvm.internal.s.i(cameraFactory, "cameraFactory");
        kotlin.jvm.internal.s.i(cameraRepository, "cameraRepository");
        if (this.isMonitoring.compareAndSet(false, true)) {
            b1.y0.e("CameraPresencePrvdr", "Starting CameraPresenceProvider monitoring.");
            Set<String> setD = cameraFactory.d();
            kotlin.jvm.internal.s.h(setD, "getAvailableCameraIds(...)");
            Set<String> set = setD;
            ArrayList arrayList = new ArrayList(kotlin.collections.u.y(set, 10));
            for (String str : set) {
                o.Companion companion = b1.o.INSTANCE;
                kotlin.jvm.internal.s.f(str);
                arrayList.add(o.Companion.d(companion, str, null, null, 6, null));
            }
            this.currentFilteredIds = arrayList;
            this.cameraFactory = cameraFactory;
            this.cameraRepository = cameraRepository;
            v1<List<b1.o>> v1VarC = cameraFactory.c();
            this.sourcePresenceObservable = v1VarC;
            if (v1VarC != null) {
                v1VarC.a(this.backgroundExecutor, this.sourceObserver);
            }
        }
    }

    public final void k(i1 listener) {
        kotlin.jvm.internal.s.i(listener, "listener");
        this.dependentInternalListeners.add(listener);
    }

    public final void z() {
        if (!this.isMonitoring.getAndSet(false)) {
            b1.y0.a("CameraPresencePrvdr", "Shutdown called when not monitoring. Ignoring.");
            return;
        }
        b1.y0.e("CameraPresencePrvdr", "Shutting down CameraPresenceProvider monitoring.");
        v1<List<b1.o>> v1Var = this.sourcePresenceObservable;
        if (v1Var != null) {
            v1Var.c(this.sourceObserver);
        }
        l();
        this.dependentInternalListeners.clear();
        this.publicApiListeners.clear();
        this.currentFilteredIds = kotlin.collections.u.n();
        this.cameraFactory = null;
        this.cameraRepository = null;
    }
}
