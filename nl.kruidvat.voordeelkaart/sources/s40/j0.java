package s40;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import k60.i2;
import p40.a;
import p40.b;
import p40.b1;
import p40.g1;
import p40.l1;
import p40.y0;

/* JADX INFO: compiled from: PropertyAccessorDescriptorImpl.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class j0 extends n implements p40.x0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f67155e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f67156f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p40.e0 f67157g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final y0 f67158h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f67159i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final b.a f67160j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private p40.u f67161k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private p40.z f67162l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(p40.e0 e0Var, p40.u uVar, y0 y0Var, q40.h hVar, t50.f fVar, boolean z11, boolean z12, boolean z13, b.a aVar, g1 g1Var) {
        super(y0Var.b(), hVar, fVar, g1Var);
        if (e0Var == null) {
            e0(0);
        }
        if (uVar == null) {
            e0(1);
        }
        if (y0Var == null) {
            e0(2);
        }
        if (hVar == null) {
            e0(3);
        }
        if (fVar == null) {
            e0(4);
        }
        if (g1Var == null) {
            e0(5);
        }
        this.f67162l = null;
        this.f67157g = e0Var;
        this.f67161k = uVar;
        this.f67158h = y0Var;
        this.f67155e = z11;
        this.f67156f = z12;
        this.f67159i = z13;
        this.f67160j = aVar;
    }

    private static /* synthetic */ void e0(int i11) {
        String str;
        int i12;
        switch (i11) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 7:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i11) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                i12 = 2;
                break;
            case 7:
            default:
                i12 = 3;
                break;
        }
        Object[] objArr = new Object[i12];
        switch (i11) {
            case 1:
                objArr[0] = "visibility";
                break;
            case 2:
                objArr[0] = "correspondingProperty";
                break;
            case 3:
                objArr[0] = "annotations";
                break;
            case 4:
                objArr[0] = "name";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            case 7:
                objArr[0] = "substitutor";
                break;
            case 16:
                objArr[0] = "overriddenDescriptors";
                break;
            default:
                objArr[0] = "modality";
                break;
        }
        switch (i11) {
            case 6:
                objArr[1] = "getKind";
                break;
            case 7:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            case 8:
                objArr[1] = "substitute";
                break;
            case 9:
                objArr[1] = "getTypeParameters";
                break;
            case 10:
                objArr[1] = "getModality";
                break;
            case 11:
                objArr[1] = "getVisibility";
                break;
            case 12:
                objArr[1] = "getCorrespondingVariable";
                break;
            case 13:
                objArr[1] = "getCorrespondingProperty";
                break;
            case 14:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 15:
                objArr[1] = "getOverriddenDescriptors";
                break;
        }
        switch (i11) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                break;
            case 7:
                objArr[2] = "substitute";
                break;
            case 16:
                objArr[2] = "setOverriddenDescriptors";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i11) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                throw new IllegalStateException(str2);
            case 7:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // p40.x0
    public boolean B() {
        return this.f67155e;
    }

    @Override // p40.z
    public boolean B0() {
        return false;
    }

    @Override // p40.b
    public void C0(Collection<? extends p40.b> collection) {
        if (collection == null) {
            e0(16);
        }
    }

    @Override // p40.z
    public boolean E0() {
        return false;
    }

    @Override // p40.b
    /* JADX INFO: renamed from: F0, reason: merged with bridge method [inline-methods] */
    public p40.x0 Q(p40.m mVar, p40.e0 e0Var, p40.u uVar, b.a aVar, boolean z11) {
        throw new UnsupportedOperationException("Accessors must be copied by the corresponding property");
    }

    @Override // p40.z
    public boolean G0() {
        return false;
    }

    @Override // p40.a
    public <V> V H(a.InterfaceC0933a<V> interfaceC0933a) {
        return null;
    }

    @Override // p40.a
    public b1 I() {
        return T().I();
    }

    @Override // s40.n, s40.m, p40.m
    public abstract p40.x0 J0();

    protected Collection<p40.x0> K0(boolean z11) {
        ArrayList arrayList = new ArrayList(0);
        for (y0 y0Var : T().d()) {
            p40.b getter = z11 ? y0Var.getGetter() : y0Var.getSetter();
            if (getter != null) {
                arrayList.add(getter);
            }
        }
        return arrayList;
    }

    public void L0(boolean z11) {
        this.f67155e = z11;
    }

    @Override // p40.a
    public b1 M() {
        return T().M();
    }

    public void M0(p40.z zVar) {
        this.f67162l = zVar;
    }

    public void N0(p40.u uVar) {
        this.f67161k = uVar;
    }

    @Override // p40.x0
    public y0 T() {
        y0 y0Var = this.f67158h;
        if (y0Var == null) {
            e0(13);
        }
        return y0Var;
    }

    @Override // p40.d0
    public boolean V() {
        return false;
    }

    @Override // p40.d0
    public boolean X() {
        return this.f67156f;
    }

    @Override // p40.i1
    public p40.z c(i2 i2Var) {
        if (i2Var == null) {
            e0(7);
        }
        return this;
    }

    @Override // p40.a
    public boolean d0() {
        return false;
    }

    @Override // p40.d0
    public boolean g0() {
        return false;
    }

    @Override // p40.b
    public b.a getKind() {
        b.a aVar = this.f67160j;
        if (aVar == null) {
            e0(6);
        }
        return aVar;
    }

    @Override // p40.a
    public List<l1> getTypeParameters() {
        List<l1> list = Collections.EMPTY_LIST;
        if (list == null) {
            e0(9);
        }
        return list;
    }

    @Override // p40.q
    public p40.u getVisibility() {
        p40.u uVar = this.f67161k;
        if (uVar == null) {
            e0(11);
        }
        return uVar;
    }

    @Override // p40.z
    public boolean h() {
        return this.f67159i;
    }

    @Override // p40.z
    public boolean h0() {
        return false;
    }

    @Override // p40.z
    public boolean isSuspend() {
        return false;
    }

    @Override // p40.z
    public p40.z n0() {
        return this.f67162l;
    }

    @Override // p40.d0
    public p40.e0 q() {
        p40.e0 e0Var = this.f67157g;
        if (e0Var == null) {
            e0(10);
        }
        return e0Var;
    }

    @Override // p40.a
    public List<b1> u0() {
        List<b1> listU0 = T().u0();
        if (listU0 == null) {
            e0(14);
        }
        return listU0;
    }

    @Override // p40.z
    public boolean y() {
        return false;
    }
}
