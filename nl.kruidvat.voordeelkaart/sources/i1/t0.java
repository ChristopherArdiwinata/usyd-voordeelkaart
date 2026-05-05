package i1;

import c1.a;
import i1.e0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: CameraStateRegistry.java */
/* JADX INFO: loaded from: classes.dex */
public final class t0 implements a.InterfaceC0181a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final StringBuilder f35981a = new StringBuilder();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f35982b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f35983c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c1.a f35984d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<b1.i, a> f35985e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f35986f;

    /* JADX INFO: compiled from: CameraStateRegistry.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private e0.a f35987a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Executor f35988b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final b f35989c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final c f35990d;

        a(e0.a aVar, Executor executor, b bVar, c cVar) {
            this.f35987a = aVar;
            this.f35988b = executor;
            this.f35989c = bVar;
            this.f35990d = cVar;
        }

        e0.a a() {
            return this.f35987a;
        }

        void b() {
            try {
                Executor executor = this.f35988b;
                final b bVar = this.f35989c;
                Objects.requireNonNull(bVar);
                executor.execute(new Runnable() { // from class: i1.s0
                    @Override // java.lang.Runnable
                    public final void run() {
                        bVar.a();
                    }
                });
            } catch (RejectedExecutionException e11) {
                b1.y0.d("CameraStateRegistry", "Unable to notify camera to configure.", e11);
            }
        }

        void c() {
            try {
                Executor executor = this.f35988b;
                final c cVar = this.f35990d;
                Objects.requireNonNull(cVar);
                executor.execute(new Runnable() { // from class: i1.r0
                    @Override // java.lang.Runnable
                    public final void run() {
                        cVar.a();
                    }
                });
            } catch (RejectedExecutionException e11) {
                b1.y0.d("CameraStateRegistry", "Unable to notify camera to open.", e11);
            }
        }

        e0.a d(e0.a aVar) {
            e0.a aVar2 = this.f35987a;
            this.f35987a = aVar;
            return aVar2;
        }
    }

    /* JADX INFO: compiled from: CameraStateRegistry.java */
    public interface b {
        void a();
    }

    /* JADX INFO: compiled from: CameraStateRegistry.java */
    public interface c {
        void a();
    }

    public t0(c1.a aVar, int i11) {
        Object obj = new Object();
        this.f35982b = obj;
        this.f35985e = new HashMap();
        this.f35983c = i11;
        synchronized (obj) {
            this.f35984d = aVar;
            this.f35986f = this.f35983c;
        }
    }

    private a b(String str) {
        for (b1.i iVar : this.f35985e.keySet()) {
            if (str.equals(((d0) iVar.b()).f())) {
                return this.f35985e.get(iVar);
            }
        }
        return null;
    }

    private static boolean d(e0.a aVar) {
        return aVar != null && aVar.b();
    }

    private void f() {
        if (b1.y0.f("CameraStateRegistry")) {
            this.f35981a.setLength(0);
            this.f35981a.append("Recalculating open cameras:\n");
            this.f35981a.append(String.format(Locale.US, "%-45s%-22s\n", "Camera", "State"));
            this.f35981a.append("-------------------------------------------------------------------\n");
        }
        int i11 = 0;
        for (Map.Entry<b1.i, a> entry : this.f35985e.entrySet()) {
            if (b1.y0.f("CameraStateRegistry")) {
                this.f35981a.append(String.format(Locale.US, "%-45s%-22s\n", entry.getKey().toString(), entry.getValue().a() != null ? entry.getValue().a().toString() : "UNKNOWN"));
            }
            if (d(entry.getValue().a())) {
                i11++;
            }
        }
        if (b1.y0.f("CameraStateRegistry")) {
            this.f35981a.append("-------------------------------------------------------------------\n");
            this.f35981a.append(String.format(Locale.US, "Open count: %d (Max allowed: %d)", Integer.valueOf(i11), Integer.valueOf(this.f35983c)));
            b1.y0.a("CameraStateRegistry", this.f35981a.toString());
        }
        this.f35986f = Math.max(this.f35983c - i11, 0);
    }

    private static void h(b1.i iVar, e0.a aVar) {
        if (ka.a.h()) {
            ka.a.j("CX:State[" + iVar + "]", aVar.ordinal());
        }
    }

    private e0.a k(b1.i iVar) {
        a aVarRemove = this.f35985e.remove(iVar);
        if (aVarRemove == null) {
            return null;
        }
        f();
        return aVarRemove.a();
    }

    private e0.a l(b1.i iVar, e0.a aVar) {
        e0.a aVarD = ((a) n7.g.h(this.f35985e.get(iVar), "Cannot update state of camera which has not yet been registered. Register with CameraStateRegistry.registerCamera()")).d(aVar);
        e0.a aVar2 = e0.a.OPENING;
        if (aVar == aVar2) {
            n7.g.j(d(aVar) || aVarD == aVar2, "Cannot mark camera as opening until camera was successful at calling CameraStateRegistry.tryOpenCamera()");
        }
        if (aVarD != aVar) {
            h(iVar, aVar);
            f();
        }
        return aVarD;
    }

    @Override // c1.a.InterfaceC0181a
    public void a(int i11, int i12) {
        synchronized (this.f35982b) {
            boolean z11 = true;
            this.f35983c = i12 == 2 ? 2 : 1;
            boolean z12 = i11 != 2 && i12 == 2;
            if (i11 != 2 || i12 == 2) {
                z11 = false;
            }
            if (z12 || z11) {
                f();
            }
        }
    }

    public boolean c() {
        synchronized (this.f35982b) {
            try {
                Iterator<Map.Entry<b1.i, a>> it = this.f35985e.entrySet().iterator();
                while (it.hasNext()) {
                    if (it.next().getValue().a() == e0.a.CLOSING) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void e(b1.i r7, i1.e0.a r8, boolean r9) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.f35982b
            monitor-enter(r0)
            int r1 = r6.f35986f     // Catch: java.lang.Throwable -> Le
            i1.e0$a r2 = i1.e0.a.RELEASED     // Catch: java.lang.Throwable -> Le
            if (r8 != r2) goto L11
            i1.e0$a r2 = r6.k(r7)     // Catch: java.lang.Throwable -> Le
            goto L15
        Le:
            r7 = move-exception
            goto Lbf
        L11:
            i1.e0$a r2 = r6.l(r7, r8)     // Catch: java.lang.Throwable -> Le
        L15:
            if (r2 != r8) goto L19
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            return
        L19:
            c1.a r2 = r6.f35984d     // Catch: java.lang.Throwable -> Le
            int r2 = r2.e()     // Catch: java.lang.Throwable -> Le
            r3 = 2
            r4 = 0
            if (r2 != r3) goto L3e
            i1.e0$a r2 = i1.e0.a.CONFIGURED     // Catch: java.lang.Throwable -> Le
            if (r8 != r2) goto L3e
            b1.p r2 = r7.b()     // Catch: java.lang.Throwable -> Le
            i1.d0 r2 = (i1.d0) r2     // Catch: java.lang.Throwable -> Le
            java.lang.String r2 = r2.f()     // Catch: java.lang.Throwable -> Le
            c1.a r3 = r6.f35984d     // Catch: java.lang.Throwable -> Le
            java.lang.String r2 = r3.c(r2)     // Catch: java.lang.Throwable -> Le
            if (r2 == 0) goto L3e
            i1.t0$a r2 = r6.b(r2)     // Catch: java.lang.Throwable -> Le
            goto L3f
        L3e:
            r2 = r4
        L3f:
            r3 = 1
            if (r1 >= r3) goto L7f
            int r1 = r6.f35986f     // Catch: java.lang.Throwable -> Le
            if (r1 <= 0) goto L7f
            java.util.HashMap r4 = new java.util.HashMap     // Catch: java.lang.Throwable -> Le
            r4.<init>()     // Catch: java.lang.Throwable -> Le
            java.util.Map<b1.i, i1.t0$a> r8 = r6.f35985e     // Catch: java.lang.Throwable -> Le
            java.util.Set r8 = r8.entrySet()     // Catch: java.lang.Throwable -> Le
            java.util.Iterator r8 = r8.iterator()     // Catch: java.lang.Throwable -> Le
        L55:
            boolean r1 = r8.hasNext()     // Catch: java.lang.Throwable -> Le
            if (r1 == 0) goto L97
            java.lang.Object r1 = r8.next()     // Catch: java.lang.Throwable -> Le
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch: java.lang.Throwable -> Le
            java.lang.Object r3 = r1.getValue()     // Catch: java.lang.Throwable -> Le
            i1.t0$a r3 = (i1.t0.a) r3     // Catch: java.lang.Throwable -> Le
            i1.e0$a r3 = r3.a()     // Catch: java.lang.Throwable -> Le
            i1.e0$a r5 = i1.e0.a.PENDING_OPEN     // Catch: java.lang.Throwable -> Le
            if (r3 != r5) goto L55
            java.lang.Object r3 = r1.getKey()     // Catch: java.lang.Throwable -> Le
            b1.i r3 = (b1.i) r3     // Catch: java.lang.Throwable -> Le
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> Le
            i1.t0$a r1 = (i1.t0.a) r1     // Catch: java.lang.Throwable -> Le
            r4.put(r3, r1)     // Catch: java.lang.Throwable -> Le
            goto L55
        L7f:
            i1.e0$a r1 = i1.e0.a.PENDING_OPEN     // Catch: java.lang.Throwable -> Le
            if (r8 != r1) goto L97
            int r8 = r6.f35986f     // Catch: java.lang.Throwable -> Le
            if (r8 <= 0) goto L97
            java.util.HashMap r4 = new java.util.HashMap     // Catch: java.lang.Throwable -> Le
            r4.<init>()     // Catch: java.lang.Throwable -> Le
            java.util.Map<b1.i, i1.t0$a> r8 = r6.f35985e     // Catch: java.lang.Throwable -> Le
            java.lang.Object r8 = r8.get(r7)     // Catch: java.lang.Throwable -> Le
            i1.t0$a r8 = (i1.t0.a) r8     // Catch: java.lang.Throwable -> Le
            r4.put(r7, r8)     // Catch: java.lang.Throwable -> Le
        L97:
            if (r4 == 0) goto L9e
            if (r9 != 0) goto L9e
            r4.remove(r7)     // Catch: java.lang.Throwable -> Le
        L9e:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            if (r4 == 0) goto Lb9
            java.util.Collection r7 = r4.values()
            java.util.Iterator r7 = r7.iterator()
        La9:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto Lb9
            java.lang.Object r8 = r7.next()
            i1.t0$a r8 = (i1.t0.a) r8
            r8.c()
            goto La9
        Lb9:
            if (r2 == 0) goto Lbe
            r2.b()
        Lbe:
            return
        Lbf:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: i1.t0.e(b1.i, i1.e0$a, boolean):void");
    }

    public void g(b1.i iVar, Executor executor, b bVar, c cVar) {
        synchronized (this.f35982b) {
            n7.g.j(!this.f35985e.containsKey(iVar), "Camera is already registered: " + iVar);
            this.f35985e.put(iVar, new a(null, executor, bVar, cVar));
        }
    }

    public boolean i(b1.i iVar) {
        boolean z11;
        synchronized (this.f35982b) {
            try {
                a aVar = (a) n7.g.h(this.f35985e.get(iVar), "Camera must first be registered with registerCamera()");
                z11 = false;
                if (b1.y0.f("CameraStateRegistry")) {
                    this.f35981a.setLength(0);
                    this.f35981a.append(String.format(Locale.US, "tryOpenCamera(%s) [Available Cameras: %d, Already Open: %b (Previous state: %s)]", iVar, Integer.valueOf(this.f35986f), Boolean.valueOf(d(aVar.a())), aVar.a()));
                }
                if (this.f35986f > 0 || d(aVar.a())) {
                    e0.a aVar2 = e0.a.OPENING;
                    aVar.d(aVar2);
                    h(iVar, aVar2);
                    z11 = true;
                }
                if (b1.y0.f("CameraStateRegistry")) {
                    this.f35981a.append(String.format(Locale.US, " --> %s", z11 ? "SUCCESS" : "FAIL"));
                    b1.y0.a("CameraStateRegistry", this.f35981a.toString());
                }
                if (z11) {
                    f();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z11;
    }

    public boolean j(String str, String str2) {
        synchronized (this.f35982b) {
            try {
                boolean z11 = true;
                if (this.f35984d.e() != 2) {
                    return true;
                }
                a aVarB = b(str);
                e0.a aVarA = aVarB != null ? aVarB.a() : null;
                a aVarB2 = str2 != null ? b(str2) : null;
                e0.a aVarA2 = aVarB2 != null ? aVarB2.a() : null;
                e0.a aVar = e0.a.OPEN;
                boolean z12 = aVar.equals(aVarA) || e0.a.CONFIGURED.equals(aVarA);
                boolean z13 = aVar.equals(aVarA2) || e0.a.CONFIGURED.equals(aVarA2);
                if (!z12 || !z13) {
                    z11 = false;
                }
                return z11;
            } finally {
            }
        }
    }
}
