package ep;

import com.fasterxml.jackson.databind.JsonMappingException;
import io.r;
import ro.a0;
import ro.y;
import ro.z;
import so.g;
import yo.u;

/* JADX INFO: compiled from: PropertyBuilder.java */
/* JADX INFO: loaded from: classes4.dex */
public class l {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Object f26687g = Boolean.FALSE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final y f26688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final ro.c f26689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final ro.b f26690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Object f26691d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final r.b f26692e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final boolean f26693f;

    /* JADX INFO: compiled from: PropertyBuilder.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f26694a;

        static {
            int[] iArr = new int[r.a.values().length];
            f26694a = iArr;
            try {
                iArr[r.a.NON_DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f26694a[r.a.NON_ABSENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f26694a[r.a.NON_EMPTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f26694a[r.a.CUSTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f26694a[r.a.NON_NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f26694a[r.a.ALWAYS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public l(y yVar, ro.c cVar) {
        this.f26688a = yVar;
        this.f26689b = cVar;
        r.b bVarI = r.b.i(cVar.o(r.b.c()), yVar.q(cVar.q(), r.b.c()));
        this.f26692e = r.b.i(yVar.S(), bVarI);
        this.f26693f = bVarI.h() == r.a.NON_DEFAULT;
        this.f26690c = yVar.g();
    }

    protected c a(u uVar, yo.k kVar, ip.b bVar, ro.k kVar2, ro.o<?> oVar, bp.h hVar, ro.k kVar3, boolean z11, Object obj, Class<?>[] clsArr) throws JsonMappingException {
        return new c(uVar, kVar, bVar, kVar2, oVar, hVar, kVar3, z11, obj, clsArr);
    }

    protected Object b(Exception exc, String str, Object obj) {
        Throwable cause = exc;
        while (cause.getCause() != null) {
            cause = cause.getCause();
        }
        ip.h.i0(cause);
        ip.h.k0(cause);
        throw new IllegalArgumentException("Failed to get property '" + str + "' of default " + obj.getClass().getName() + " instance");
    }

    protected c c(a0 a0Var, u uVar, ro.k kVar, ro.o<?> oVar, bp.h hVar, bp.h hVar2, yo.k kVar2, boolean z11) throws JsonMappingException {
        Object objE;
        boolean z12;
        try {
            ro.k kVarD = d(kVar2, z11, kVar);
            if (hVar2 != null) {
                if (kVarD == null) {
                    kVarD = kVar;
                }
                if (kVarD.k() == null) {
                    a0Var.r0(this.f26689b, uVar, "serialization type " + kVarD + " has no content", new Object[0]);
                }
                kVarD = kVarD.T(hVar2);
                kVarD.k();
            }
            ro.k kVar3 = kVarD;
            ro.k kVar4 = kVar3 == null ? kVar : kVar3;
            yo.k kVarO = uVar.o();
            if (kVarO == null) {
                return (c) a0Var.r0(this.f26689b, uVar, "could not determine property type", new Object[0]);
            }
            r.b bVarM = this.f26688a.m(kVar4.q(), kVarO.e(), this.f26692e).m(uVar.j());
            r.a aVarH = bVarM.h();
            if (aVarH == r.a.USE_DEFAULTS) {
                aVarH = r.a.ALWAYS;
            }
            int i11 = a.f26694a[aVarH.ordinal()];
            Object objB = null;
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        if (i11 != 4) {
                            z = i11 == 5;
                            z zVar = z.WRITE_EMPTY_JSON_ARRAYS;
                            if (kVar4.E() && !this.f26688a.f0(zVar)) {
                                objB = c.f26656y;
                            }
                        } else {
                            objB = a0Var.k0(uVar, bVarM.g());
                        }
                        z12 = z;
                    } else {
                        objB = c.f26656y;
                    }
                } else if (kVar4.d()) {
                    objB = c.f26656y;
                }
                z12 = true;
            } else {
                if (!this.f26693f || (objE = e()) == null) {
                    objB = ip.e.b(kVar4);
                    z = true;
                } else {
                    if (a0Var.m0(ro.q.CAN_OVERRIDE_ACCESS_MODIFIERS)) {
                        kVar2.i(this.f26688a.E(ro.q.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
                    }
                    try {
                        objB = kVar2.n(objE);
                    } catch (Exception e11) {
                        b(e11, uVar.getName(), objE);
                    }
                }
                if (objB != null) {
                    if (objB.getClass().isArray()) {
                        objB = ip.c.a(objB);
                    }
                    z12 = z;
                }
                z12 = true;
            }
            Object obj = objB;
            Class<?>[] clsArrN = uVar.n();
            if (clsArrN == null) {
                clsArrN = this.f26689b.e();
            }
            c cVarA = a(uVar, kVar2, this.f26689b.r(), kVar, oVar, hVar, kVar3, z12, obj, clsArrN);
            Object objC = this.f26690c.C(kVar2);
            if (objC != null) {
                cVarA.j(a0Var.v0(kVar2, objC));
            }
            ip.s sVarF0 = this.f26690c.f0(kVar2);
            return sVarF0 != null ? cVarA.A(sVarF0) : cVarA;
        } catch (JsonMappingException e12) {
            return uVar == null ? (c) a0Var.q(kVar, ip.h.o(e12)) : (c) a0Var.r0(this.f26689b, uVar, ip.h.o(e12), new Object[0]);
        }
    }

    protected ro.k d(yo.b bVar, boolean z11, ro.k kVar) throws JsonMappingException {
        ro.k kVarX0 = this.f26690c.x0(this.f26688a, bVar, kVar);
        if (kVarX0 != kVar) {
            Class<?> clsQ = kVarX0.q();
            Class<?> clsQ2 = kVar.q();
            if (!clsQ.isAssignableFrom(clsQ2) && !clsQ2.isAssignableFrom(clsQ)) {
                throw new IllegalArgumentException("Illegal concrete-type annotation for method '" + bVar.d() + "': class " + clsQ.getName() + " not a super-type of (declared) class " + clsQ2.getName());
            }
            kVar = kVarX0;
            z11 = true;
        }
        g.b bVarZ = this.f26690c.Z(bVar);
        if (bVarZ != null && bVarZ != g.b.DEFAULT_TYPING) {
            z11 = bVarZ == g.b.STATIC;
        }
        if (z11) {
            return kVar.W();
        }
        return null;
    }

    protected Object e() {
        Object objB = this.f26691d;
        if (objB == null) {
            objB = this.f26689b.B(this.f26688a.b());
            if (objB == null) {
                objB = f26687g;
            }
            this.f26691d = objB;
        }
        if (objB == f26687g) {
            return null;
        }
        return this.f26691d;
    }
}
