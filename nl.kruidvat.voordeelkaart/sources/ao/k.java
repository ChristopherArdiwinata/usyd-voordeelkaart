package ao;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.c;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.j;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SingleRequest.java */
/* JADX INFO: loaded from: classes3.dex */
public final class k<R> implements e, bo.g, j {
    private static final boolean E = Log.isLoggable("GlideRequest", 2);
    private int A;
    private int B;
    private boolean C;
    private RuntimeException D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f8816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f8817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final go.c f8818c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f8819d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final h<R> f8820e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final f f8821f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Context f8822g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.bumptech.glide.d f8823h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Object f8824i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Class<R> f8825j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final ao.a<?> f8826k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f8827l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f8828m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final com.bumptech.glide.g f8829n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final bo.h<R> f8830o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final List<h<R>> f8831p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final co.c<? super R> f8832q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Executor f8833r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ln.c<R> f8834s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private j.d f8835t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f8836u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private volatile com.bumptech.glide.load.engine.j f8837v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private a f8838w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Drawable f8839x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Drawable f8840y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Drawable f8841z;

    /* JADX INFO: compiled from: SingleRequest.java */
    private enum a {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    private k(Context context, com.bumptech.glide.d dVar, @NonNull Object obj, Object obj2, Class<R> cls, ao.a<?> aVar, int i11, int i12, com.bumptech.glide.g gVar, bo.h<R> hVar, h<R> hVar2, List<h<R>> list, f fVar, com.bumptech.glide.load.engine.j jVar, co.c<? super R> cVar, Executor executor) {
        this.f8817b = E ? String.valueOf(super.hashCode()) : null;
        this.f8818c = go.c.a();
        this.f8819d = obj;
        this.f8822g = context;
        this.f8823h = dVar;
        this.f8824i = obj2;
        this.f8825j = cls;
        this.f8826k = aVar;
        this.f8827l = i11;
        this.f8828m = i12;
        this.f8829n = gVar;
        this.f8830o = hVar;
        this.f8820e = hVar2;
        this.f8831p = list;
        this.f8821f = fVar;
        this.f8837v = jVar;
        this.f8832q = cVar;
        this.f8833r = executor;
        this.f8838w = a.PENDING;
        if (this.D == null && dVar.g().a(c.C0228c.class)) {
            this.D = new RuntimeException("Glide request origin trace");
        }
    }

    private void A(GlideException glideException, int i11) {
        boolean zA;
        this.f8818c.c();
        synchronized (this.f8819d) {
            try {
                glideException.k(this.D);
                int iH = this.f8823h.h();
                if (iH <= i11) {
                    Log.w("Glide", "Load failed for [" + this.f8824i + "] with dimensions [" + this.A + "x" + this.B + "]", glideException);
                    if (iH <= 4) {
                        glideException.g("Glide");
                    }
                }
                this.f8835t = null;
                this.f8838w = a.FAILED;
                x();
                boolean z11 = true;
                this.C = true;
                try {
                    List<h<R>> list = this.f8831p;
                    if (list != null) {
                        Iterator<h<R>> it = list.iterator();
                        zA = false;
                        while (it.hasNext()) {
                            zA |= it.next().a(glideException, this.f8824i, this.f8830o, t());
                        }
                    } else {
                        zA = false;
                    }
                    h<R> hVar = this.f8820e;
                    if (hVar == null || !hVar.a(glideException, this.f8824i, this.f8830o, t())) {
                        z11 = false;
                    }
                    if (!(zA | z11)) {
                        C();
                    }
                    this.C = false;
                    go.b.f("GlideRequest", this.f8816a);
                } catch (Throwable th2) {
                    this.C = false;
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    private void B(ln.c<R> cVar, R r11, jn.a aVar, boolean z11) {
        boolean z12;
        boolean z13;
        boolean zT = t();
        this.f8838w = a.COMPLETE;
        this.f8834s = cVar;
        if (this.f8823h.h() <= 3) {
            Log.d("Glide", "Finished loading " + r11.getClass().getSimpleName() + " from " + aVar + " for " + this.f8824i + " with size [" + this.A + "x" + this.B + "] in " + fo.g.a(this.f8836u) + " ms");
        }
        y();
        boolean z14 = true;
        this.C = true;
        try {
            List<h<R>> list = this.f8831p;
            if (list != null) {
                z12 = false;
                for (h<R> hVar : list) {
                    R r12 = r11;
                    jn.a aVar2 = aVar;
                    boolean zJ = hVar.j(r12, this.f8824i, this.f8830o, aVar2, zT) | z12;
                    if (hVar instanceof c) {
                        z13 = z11;
                        zJ |= ((c) hVar).c(r12, this.f8824i, this.f8830o, aVar2, zT, z13);
                    } else {
                        z13 = z11;
                    }
                    aVar = aVar2;
                    z11 = z13;
                    z12 = zJ;
                    r11 = r12;
                }
            } else {
                z12 = false;
            }
            R r13 = r11;
            jn.a aVar3 = aVar;
            h<R> hVar2 = this.f8820e;
            if (hVar2 == null || !hVar2.j(r13, this.f8824i, this.f8830o, aVar3, zT)) {
                z14 = false;
            }
            if (!(z14 | z12)) {
                this.f8830o.d(r13, this.f8832q.a(aVar3, zT));
            }
            this.C = false;
            go.b.f("GlideRequest", this.f8816a);
        } catch (Throwable th2) {
            this.C = false;
            throw th2;
        }
    }

    private void C() {
        if (m()) {
            Drawable drawableR = this.f8824i == null ? r() : null;
            if (drawableR == null) {
                drawableR = q();
            }
            if (drawableR == null) {
                drawableR = s();
            }
            this.f8830o.i(drawableR);
        }
    }

    private void k() {
        if (this.C) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    private boolean l() {
        f fVar = this.f8821f;
        return fVar == null || fVar.e(this);
    }

    private boolean m() {
        f fVar = this.f8821f;
        return fVar == null || fVar.h(this);
    }

    private boolean n() {
        f fVar = this.f8821f;
        return fVar == null || fVar.d(this);
    }

    private void o() {
        k();
        this.f8818c.c();
        this.f8830o.g(this);
        j.d dVar = this.f8835t;
        if (dVar != null) {
            dVar.a();
            this.f8835t = null;
        }
    }

    private void p(Object obj) {
        List<h<R>> list = this.f8831p;
        if (list == null) {
            return;
        }
        for (h<R> hVar : list) {
            if (hVar instanceof c) {
                ((c) hVar).b(obj);
            }
        }
    }

    private Drawable q() {
        if (this.f8839x == null) {
            Drawable drawableO = this.f8826k.o();
            this.f8839x = drawableO;
            if (drawableO == null && this.f8826k.n() > 0) {
                this.f8839x = u(this.f8826k.n());
            }
        }
        return this.f8839x;
    }

    private Drawable r() {
        if (this.f8841z == null) {
            Drawable drawableP = this.f8826k.p();
            this.f8841z = drawableP;
            if (drawableP == null && this.f8826k.q() > 0) {
                this.f8841z = u(this.f8826k.q());
            }
        }
        return this.f8841z;
    }

    private Drawable s() {
        if (this.f8840y == null) {
            Drawable drawableV = this.f8826k.v();
            this.f8840y = drawableV;
            if (drawableV == null && this.f8826k.w() > 0) {
                this.f8840y = u(this.f8826k.w());
            }
        }
        return this.f8840y;
    }

    private boolean t() {
        f fVar = this.f8821f;
        return fVar == null || !fVar.getRoot().b();
    }

    private Drawable u(int i11) {
        return tn.d.a(this.f8822g, i11, this.f8826k.C() != null ? this.f8826k.C() : this.f8822g.getTheme());
    }

    private void v(String str) {
        Log.v("GlideRequest", str + " this: " + this.f8817b);
    }

    private static int w(int i11, float f11) {
        return i11 == Integer.MIN_VALUE ? i11 : Math.round(f11 * i11);
    }

    private void x() {
        f fVar = this.f8821f;
        if (fVar != null) {
            fVar.k(this);
        }
    }

    private void y() {
        f fVar = this.f8821f;
        if (fVar != null) {
            fVar.f(this);
        }
    }

    public static <R> k<R> z(Context context, com.bumptech.glide.d dVar, Object obj, Object obj2, Class<R> cls, ao.a<?> aVar, int i11, int i12, com.bumptech.glide.g gVar, bo.h<R> hVar, h<R> hVar2, List<h<R>> list, f fVar, com.bumptech.glide.load.engine.j jVar, co.c<? super R> cVar, Executor executor) {
        return new k<>(context, dVar, obj, obj2, cls, aVar, i11, i12, gVar, hVar, hVar2, list, fVar, jVar, cVar, executor);
    }

    @Override // ao.e
    public boolean a() {
        boolean z11;
        synchronized (this.f8819d) {
            z11 = this.f8838w == a.COMPLETE;
        }
        return z11;
    }

    @Override // ao.e
    public boolean b() {
        boolean z11;
        synchronized (this.f8819d) {
            z11 = this.f8838w == a.COMPLETE;
        }
        return z11;
    }

    @Override // ao.e
    public void c() {
        synchronized (this.f8819d) {
            try {
                if (isRunning()) {
                    clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // ao.e
    public void clear() {
        synchronized (this.f8819d) {
            try {
                k();
                this.f8818c.c();
                a aVar = this.f8838w;
                a aVar2 = a.CLEARED;
                if (aVar == aVar2) {
                    return;
                }
                o();
                ln.c<R> cVar = this.f8834s;
                if (cVar != null) {
                    this.f8834s = null;
                } else {
                    cVar = null;
                }
                if (l()) {
                    this.f8830o.f(s());
                }
                go.b.f("GlideRequest", this.f8816a);
                this.f8838w = aVar2;
                if (cVar != null) {
                    this.f8837v.k(cVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ao.j
    public void d(ln.c<?> cVar, jn.a aVar, boolean z11) {
        this.f8818c.c();
        ln.c<?> cVar2 = null;
        try {
            synchronized (this.f8819d) {
                try {
                    this.f8835t = null;
                    if (cVar == null) {
                        e(new GlideException("Expected to receive a Resource<R> with an object of " + this.f8825j + " inside, but instead got null."));
                        return;
                    }
                    Object obj = cVar.get();
                    try {
                        if (obj == null || !this.f8825j.isAssignableFrom(obj.getClass())) {
                            this.f8834s = null;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Expected to receive an object of ");
                            sb2.append(this.f8825j);
                            sb2.append(" but instead got ");
                            sb2.append(obj != null ? obj.getClass() : "");
                            sb2.append("{");
                            sb2.append(obj);
                            sb2.append("} inside Resource{");
                            sb2.append(cVar);
                            sb2.append("}.");
                            sb2.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                            e(new GlideException(sb2.toString()));
                        } else if (n()) {
                            B(cVar, obj, aVar, z11);
                            return;
                        } else {
                            this.f8834s = null;
                            this.f8838w = a.COMPLETE;
                            go.b.f("GlideRequest", this.f8816a);
                        }
                        this.f8837v.k(cVar);
                    } catch (Throwable th2) {
                        cVar2 = cVar;
                        th = th2;
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } catch (Throwable th4) {
            if (cVar2 != null) {
                this.f8837v.k(cVar2);
            }
            throw th4;
        }
    }

    @Override // ao.j
    public void e(GlideException glideException) {
        A(glideException, 5);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // bo.g
    public void f(int i11, int i12) throws Throwable {
        Object obj;
        k<R> kVar = this;
        kVar.f8818c.c();
        Object obj2 = kVar.f8819d;
        synchronized (obj2) {
            try {
                try {
                    boolean z11 = E;
                    if (z11) {
                        kVar.v("Got onSizeReady in " + fo.g.a(kVar.f8836u));
                    }
                    if (kVar.f8838w == a.WAITING_FOR_SIZE) {
                        a aVar = a.RUNNING;
                        kVar.f8838w = aVar;
                        float fB = kVar.f8826k.B();
                        kVar.A = w(i11, fB);
                        kVar.B = w(i12, fB);
                        if (z11) {
                            kVar.v("finished setup for calling load in " + fo.g.a(kVar.f8836u));
                        }
                        try {
                            com.bumptech.glide.load.engine.j jVar = kVar.f8837v;
                            com.bumptech.glide.d dVar = kVar.f8823h;
                            try {
                                Object obj3 = kVar.f8824i;
                                jn.e eVarZ = kVar.f8826k.z();
                                try {
                                    int i13 = kVar.A;
                                    int i14 = kVar.B;
                                    Class<?> clsY = kVar.f8826k.y();
                                    Class<R> cls = kVar.f8825j;
                                    try {
                                        com.bumptech.glide.g gVar = kVar.f8829n;
                                        ln.a aVarM = kVar.f8826k.m();
                                        Map<Class<?>, jn.k<?>> mapD = kVar.f8826k.D();
                                        boolean zP = kVar.f8826k.P();
                                        boolean zL = kVar.f8826k.L();
                                        jn.g gVarS = kVar.f8826k.s();
                                        boolean zJ = kVar.f8826k.J();
                                        boolean zF = kVar.f8826k.F();
                                        boolean zE = kVar.f8826k.E();
                                        boolean zR = kVar.f8826k.r();
                                        Executor executor = kVar.f8833r;
                                        Object obj4 = obj2;
                                        try {
                                            kVar.f8835t = jVar.f(dVar, obj3, eVarZ, i13, i14, clsY, cls, gVar, aVarM, mapD, zP, zL, gVarS, zJ, zF, zE, zR, kVar, executor);
                                            if (kVar.f8838w != aVar) {
                                                kVar.f8835t = null;
                                            }
                                            if (z11) {
                                                kVar.v("finished onSizeReady in " + fo.g.a(kVar.f8836u));
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            obj = obj4;
                                            throw th;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        obj = obj2;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    obj = obj2;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                obj = obj2;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            obj = obj2;
                        }
                    }
                } catch (Throwable th7) {
                    th = th7;
                    obj = obj2;
                }
            } catch (Throwable th8) {
                th = th8;
                obj = kVar;
            }
        }
    }

    @Override // ao.e
    public boolean g() {
        boolean z11;
        synchronized (this.f8819d) {
            z11 = this.f8838w == a.CLEARED;
        }
        return z11;
    }

    @Override // ao.j
    public Object h() {
        this.f8818c.c();
        return this.f8819d;
    }

    @Override // ao.e
    public void i() {
        synchronized (this.f8819d) {
            try {
                k();
                this.f8818c.c();
                this.f8836u = fo.g.b();
                Object obj = this.f8824i;
                if (obj == null) {
                    if (fo.l.v(this.f8827l, this.f8828m)) {
                        this.A = this.f8827l;
                        this.B = this.f8828m;
                    }
                    A(new GlideException("Received null model"), r() == null ? 5 : 3);
                    return;
                }
                a aVar = this.f8838w;
                a aVar2 = a.RUNNING;
                if (aVar == aVar2) {
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                if (aVar == a.COMPLETE) {
                    d(this.f8834s, jn.a.MEMORY_CACHE, false);
                    return;
                }
                p(obj);
                this.f8816a = go.b.b("GlideRequest");
                a aVar3 = a.WAITING_FOR_SIZE;
                this.f8838w = aVar3;
                if (fo.l.v(this.f8827l, this.f8828m)) {
                    f(this.f8827l, this.f8828m);
                } else {
                    this.f8830o.c(this);
                }
                a aVar4 = this.f8838w;
                if ((aVar4 == aVar2 || aVar4 == aVar3) && m()) {
                    this.f8830o.e(s());
                }
                if (E) {
                    v("finished run method in " + fo.g.a(this.f8836u));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // ao.e
    public boolean isRunning() {
        boolean z11;
        synchronized (this.f8819d) {
            try {
                a aVar = this.f8838w;
                z11 = aVar == a.RUNNING || aVar == a.WAITING_FOR_SIZE;
            } finally {
            }
        }
        return z11;
    }

    @Override // ao.e
    public boolean j(e eVar) {
        int i11;
        int i12;
        Object obj;
        Class<R> cls;
        ao.a<?> aVar;
        com.bumptech.glide.g gVar;
        int size;
        int i13;
        int i14;
        Object obj2;
        Class<R> cls2;
        ao.a<?> aVar2;
        com.bumptech.glide.g gVar2;
        int size2;
        if (!(eVar instanceof k)) {
            return false;
        }
        synchronized (this.f8819d) {
            try {
                i11 = this.f8827l;
                i12 = this.f8828m;
                obj = this.f8824i;
                cls = this.f8825j;
                aVar = this.f8826k;
                gVar = this.f8829n;
                List<h<R>> list = this.f8831p;
                size = list != null ? list.size() : 0;
            } finally {
            }
        }
        k kVar = (k) eVar;
        synchronized (kVar.f8819d) {
            try {
                i13 = kVar.f8827l;
                i14 = kVar.f8828m;
                obj2 = kVar.f8824i;
                cls2 = kVar.f8825j;
                aVar2 = kVar.f8826k;
                gVar2 = kVar.f8829n;
                List<h<R>> list2 = kVar.f8831p;
                size2 = list2 != null ? list2.size() : 0;
            } finally {
            }
        }
        return i11 == i13 && i12 == i14 && fo.l.d(obj, obj2) && cls.equals(cls2) && fo.l.c(aVar, aVar2) && gVar == gVar2 && size == size2;
    }

    public String toString() {
        Object obj;
        Class<R> cls;
        synchronized (this.f8819d) {
            obj = this.f8824i;
            cls = this.f8825j;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }
}
