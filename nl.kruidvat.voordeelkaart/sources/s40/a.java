package s40;

import java.util.Collections;
import java.util.List;
import k60.e1;
import k60.g2;
import k60.i2;
import k60.l2;
import p40.b1;
import p40.k1;

/* JADX INFO: compiled from: AbstractClassDescriptor.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a extends z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t50.f f67090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final j60.i<e1> f67091c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final j60.i<d60.k> f67092d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final j60.i<b1> f67093e;

    /* JADX INFO: renamed from: s40.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractClassDescriptor.java */
    class C1039a implements z30.a<e1> {

        /* JADX INFO: renamed from: s40.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractClassDescriptor.java */
        class C1040a implements z30.l<l60.g, e1> {
            C1040a() {
            }

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public e1 invoke(l60.g gVar) {
                p40.h hVarF = gVar.f(a.this);
                return hVarF == null ? a.this.f67091c.invoke() : hVarF instanceof k1 ? k60.w0.c((k1) hVarF, l2.g(hVarF.j().getParameters())) : hVarF instanceof z ? l2.u(hVarF.j().g(gVar), ((z) hVarF).z0(gVar), this) : hVarF.o();
            }
        }

        C1039a() {
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e1 invoke() {
            a aVar = a.this;
            return l2.v(aVar, aVar.U(), new C1040a());
        }
    }

    /* JADX INFO: compiled from: AbstractClassDescriptor.java */
    class b implements z30.a<d60.k> {
        b() {
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d60.k invoke() {
            return new d60.g(a.this.U());
        }
    }

    /* JADX INFO: compiled from: AbstractClassDescriptor.java */
    class c implements z30.a<b1> {
        c() {
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b1 invoke() {
            return new t(a.this);
        }
    }

    public a(j60.n nVar, t50.f fVar) {
        if (nVar == null) {
            D0(0);
        }
        if (fVar == null) {
            D0(1);
        }
        this.f67090b = fVar;
        this.f67091c = nVar.f(new C1039a());
        this.f67092d = nVar.f(new b());
        this.f67093e = nVar.f(new c());
    }

    private static /* synthetic */ void D0(int i11) {
        String str = (i11 == 2 || i11 == 3 || i11 == 4 || i11 == 5 || i11 == 6 || i11 == 9 || i11 == 12 || i11 == 14 || i11 == 16 || i11 == 17 || i11 == 19 || i11 == 20) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 2 || i11 == 3 || i11 == 4 || i11 == 5 || i11 == 6 || i11 == 9 || i11 == 12 || i11 == 14 || i11 == 16 || i11 == 17 || i11 == 19 || i11 == 20) ? 2 : 3];
        switch (i11) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
                break;
            case 7:
            case 13:
                objArr[0] = "typeArguments";
                break;
            case 8:
            case 11:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 10:
            case 15:
                objArr[0] = "typeSubstitution";
                break;
            case 18:
                objArr[0] = "substitutor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i11 == 2) {
            objArr[1] = "getName";
        } else if (i11 == 3) {
            objArr[1] = "getOriginal";
        } else if (i11 == 4) {
            objArr[1] = "getUnsubstitutedInnerClassesScope";
        } else if (i11 == 5) {
            objArr[1] = "getThisAsReceiverParameter";
        } else if (i11 == 6) {
            objArr[1] = "getContextReceivers";
        } else if (i11 == 9 || i11 == 12 || i11 == 14 || i11 == 16) {
            objArr[1] = "getMemberScope";
        } else if (i11 == 17) {
            objArr[1] = "getUnsubstitutedMemberScope";
        } else if (i11 == 19) {
            objArr[1] = "substitute";
        } else if (i11 != 20) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
        } else {
            objArr[1] = "getDefaultType";
        }
        switch (i11) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
                break;
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
                objArr[2] = "getMemberScope";
                break;
            case 18:
                objArr[2] = "substitute";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 != 2 && i11 != 3 && i11 != 4 && i11 != 5 && i11 != 6 && i11 != 9 && i11 != 12 && i11 != 14 && i11 != 16 && i11 != 17 && i11 != 19 && i11 != 20) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p40.e
    public d60.k D(g2 g2Var) {
        if (g2Var == null) {
            D0(15);
        }
        d60.k kVarE0 = e0(g2Var, a60.e.r(w50.i.g(this)));
        if (kVarE0 == null) {
            D0(16);
        }
        return kVarE0;
    }

    @Override // p40.i1
    /* JADX INFO: renamed from: F0, reason: merged with bridge method [inline-methods] */
    public p40.e c(i2 i2Var) {
        if (i2Var == null) {
            D0(18);
        }
        return i2Var.l() ? this : new y(this, i2Var);
    }

    @Override // p40.e
    public b1 I0() {
        b1 b1VarInvoke = this.f67093e.invoke();
        if (b1VarInvoke == null) {
            D0(5);
        }
        return b1VarInvoke;
    }

    @Override // p40.e
    public d60.k R() {
        d60.k kVarInvoke = this.f67092d.invoke();
        if (kVarInvoke == null) {
            D0(4);
        }
        return kVarInvoke;
    }

    @Override // p40.e
    public d60.k U() {
        d60.k kVarZ0 = z0(a60.e.r(w50.i.g(this)));
        if (kVarZ0 == null) {
            D0(17);
        }
        return kVarZ0;
    }

    @Override // p40.e
    public List<b1> W() {
        List<b1> list = Collections.EMPTY_LIST;
        if (list == null) {
            D0(6);
        }
        return list;
    }

    @Override // s40.z
    public d60.k e0(g2 g2Var, l60.g gVar) {
        if (g2Var == null) {
            D0(10);
        }
        if (gVar == null) {
            D0(11);
        }
        if (!g2Var.f()) {
            return new d60.t(z0(gVar), i2.h(g2Var));
        }
        d60.k kVarZ0 = z0(gVar);
        if (kVarZ0 == null) {
            D0(12);
        }
        return kVarZ0;
    }

    @Override // p40.j0
    public t50.f getName() {
        t50.f fVar = this.f67090b;
        if (fVar == null) {
            D0(2);
        }
        return fVar;
    }

    @Override // p40.e, p40.h
    public e1 o() {
        e1 e1VarInvoke = this.f67091c.invoke();
        if (e1VarInvoke == null) {
            D0(20);
        }
        return e1VarInvoke;
    }

    @Override // p40.m
    public <R, D> R r0(p40.o<R, D> oVar, D d11) {
        return oVar.e(this, d11);
    }

    @Override // s40.z, p40.m
    public p40.e a() {
        return this;
    }
}
