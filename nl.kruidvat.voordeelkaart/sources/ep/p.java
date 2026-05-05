package ep;

import com.fasterxml.jackson.databind.JsonMappingException;
import ip.d0;
import java.util.concurrent.atomic.AtomicReference;
import ro.a0;

/* JADX INFO: compiled from: SerializerCache.java */
/* JADX INFO: loaded from: classes4.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ip.p<d0, ro.o<Object>> f26695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference<fp.m> f26696b;

    public p() {
        this(4000);
    }

    private final synchronized fp.m a() {
        fp.m mVarC;
        mVarC = this.f26696b.get();
        if (mVarC == null) {
            mVarC = fp.m.c(this.f26695a);
            this.f26696b.set(mVarC);
        }
        return mVarC;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void b(Class<?> cls, ro.k kVar, ro.o<Object> oVar, a0 a0Var) throws JsonMappingException {
        synchronized (this) {
            try {
                ro.o<Object> oVarB = this.f26695a.b(new d0(cls, false), oVar);
                ro.o<Object> oVarB2 = this.f26695a.b(new d0(kVar, false), oVar);
                if (oVarB == null || oVarB2 == null) {
                    this.f26696b.set(null);
                }
                if (oVar instanceof o) {
                    ((o) oVar).b(a0Var);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void c(ro.k kVar, ro.o<Object> oVar, a0 a0Var) throws JsonMappingException {
        synchronized (this) {
            try {
                if (this.f26695a.b(new d0(kVar, false), oVar) == null) {
                    this.f26696b.set(null);
                }
                if (oVar instanceof o) {
                    ((o) oVar).b(a0Var);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void d(Class<?> cls, ro.o<Object> oVar) {
        synchronized (this) {
            try {
                if (this.f26695a.b(new d0(cls, true), oVar) == null) {
                    this.f26696b.set(null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void e(ro.k kVar, ro.o<Object> oVar) {
        synchronized (this) {
            try {
                if (this.f26695a.b(new d0(kVar, true), oVar) == null) {
                    this.f26696b.set(null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public fp.m f() {
        fp.m mVar = this.f26696b.get();
        return mVar != null ? mVar : a();
    }

    public ro.o<Object> g(Class<?> cls) {
        ro.o<Object> oVar;
        synchronized (this) {
            oVar = this.f26695a.get(new d0(cls, true));
        }
        return oVar;
    }

    public ro.o<Object> h(ro.k kVar) {
        ro.o<Object> oVar;
        synchronized (this) {
            oVar = this.f26695a.get(new d0(kVar, true));
        }
        return oVar;
    }

    public ro.o<Object> i(Class<?> cls) {
        ro.o<Object> oVar;
        synchronized (this) {
            oVar = this.f26695a.get(new d0(cls, false));
        }
        return oVar;
    }

    public ro.o<Object> j(ro.k kVar) {
        ro.o<Object> oVar;
        synchronized (this) {
            oVar = this.f26695a.get(new d0(kVar, false));
        }
        return oVar;
    }

    public p(int i11) {
        this.f26695a = new ip.p<>(Math.min(64, i11 >> 2), i11);
        this.f26696b = new AtomicReference<>();
    }
}
