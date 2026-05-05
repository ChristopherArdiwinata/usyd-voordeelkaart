package com.bumptech.glide;

import android.content.Context;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: RequestBuilder.java */
/* JADX INFO: loaded from: classes3.dex */
public class j<TranscodeType> extends ao.a<j<TranscodeType>> implements Cloneable {
    protected static final ao.i Y1 = new ao.i().e(ln.a.f48708c).c0(g.LOW).l0(true);
    private final Context H;
    private final k L;
    private final Class<TranscodeType> M;
    private final b N;
    private final d Q;
    private boolean W1;

    @NonNull
    private l<?, ? super TranscodeType> X;
    private boolean X1;
    private Object Y;
    private List<ao.h<TranscodeType>> Z;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private j<TranscodeType> f14016d1;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private j<TranscodeType> f14017s1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private Float f14018x1;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private boolean f14019y1 = true;

    /* JADX INFO: compiled from: RequestBuilder.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14020a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f14021b;

        static {
            int[] iArr = new int[g.values().length];
            f14021b = iArr;
            try {
                iArr[g.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14021b[g.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14021b[g.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14021b[g.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            f14020a = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14020a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14020a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f14020a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f14020a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f14020a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f14020a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f14020a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    protected j(@NonNull b bVar, k kVar, Class<TranscodeType> cls, Context context) {
        this.N = bVar;
        this.L = kVar;
        this.M = cls;
        this.H = context;
        this.X = kVar.r(cls);
        this.Q = bVar.i();
        E0(kVar.p());
        a(kVar.q());
    }

    @NonNull
    private g C0(@NonNull g gVar) {
        int i11 = a.f14021b[gVar.ordinal()];
        if (i11 == 1) {
            return g.NORMAL;
        }
        if (i11 == 2) {
            return g.HIGH;
        }
        if (i11 == 3 || i11 == 4) {
            return g.IMMEDIATE;
        }
        throw new IllegalArgumentException("unknown priority: " + x());
    }

    private void E0(List<ao.h<Object>> list) {
        Iterator<ao.h<Object>> it = list.iterator();
        while (it.hasNext()) {
            v0((ao.h) it.next());
        }
    }

    private <Y extends bo.h<TranscodeType>> Y G0(@NonNull Y y11, ao.h<TranscodeType> hVar, ao.a<?> aVar, Executor executor) {
        fo.k.e(y11);
        if (!this.W1) {
            throw new IllegalArgumentException("You must call #load() before calling #into()");
        }
        ao.e eVarX0 = x0(y11, hVar, aVar, executor);
        ao.e eVarB = y11.b();
        if (eVarX0.j(eVarB) && !J0(aVar, eVarB)) {
            if (!((ao.e) fo.k.e(eVarB)).isRunning()) {
                eVarB.i();
            }
            return y11;
        }
        this.L.n(y11);
        y11.m(eVarX0);
        this.L.y(y11, eVarX0);
        return y11;
    }

    private boolean J0(ao.a<?> aVar, ao.e eVar) {
        return !aVar.J() && eVar.a();
    }

    @NonNull
    private j<TranscodeType> N0(Object obj) {
        if (G()) {
            return clone().N0(obj);
        }
        this.Y = obj;
        this.W1 = true;
        return h0();
    }

    private ao.e O0(Object obj, bo.h<TranscodeType> hVar, ao.h<TranscodeType> hVar2, ao.a<?> aVar, ao.f fVar, l<?, ? super TranscodeType> lVar, g gVar, int i11, int i12, Executor executor) {
        Context context = this.H;
        d dVar = this.Q;
        return ao.k.z(context, dVar, obj, this.Y, this.M, aVar, i11, i12, gVar, hVar, hVar2, this.Z, fVar, dVar.f(), lVar.b(), executor);
    }

    private ao.e x0(bo.h<TranscodeType> hVar, ao.h<TranscodeType> hVar2, ao.a<?> aVar, Executor executor) {
        return y0(new Object(), hVar, hVar2, null, this.X, aVar.x(), aVar.u(), aVar.t(), aVar, executor);
    }

    private ao.e y0(Object obj, bo.h<TranscodeType> hVar, ao.h<TranscodeType> hVar2, ao.f fVar, l<?, ? super TranscodeType> lVar, g gVar, int i11, int i12, ao.a<?> aVar, Executor executor) {
        ao.b bVar;
        ao.f fVar2;
        Object obj2;
        bo.h<TranscodeType> hVar3;
        ao.h<TranscodeType> hVar4;
        l<?, ? super TranscodeType> lVar2;
        g gVar2;
        int i13;
        int i14;
        ao.a<?> aVar2;
        Executor executor2;
        j<TranscodeType> jVar;
        if (this.f14017s1 != null) {
            bVar = new ao.b(obj, fVar);
            fVar2 = bVar;
            jVar = this;
            obj2 = obj;
            hVar3 = hVar;
            hVar4 = hVar2;
            lVar2 = lVar;
            gVar2 = gVar;
            i13 = i11;
            i14 = i12;
            aVar2 = aVar;
            executor2 = executor;
        } else {
            bVar = null;
            fVar2 = fVar;
            obj2 = obj;
            hVar3 = hVar;
            hVar4 = hVar2;
            lVar2 = lVar;
            gVar2 = gVar;
            i13 = i11;
            i14 = i12;
            aVar2 = aVar;
            executor2 = executor;
            jVar = this;
        }
        ao.e eVarZ0 = jVar.z0(obj2, hVar3, hVar4, fVar2, lVar2, gVar2, i13, i14, aVar2, executor2);
        if (bVar == null) {
            return eVarZ0;
        }
        int iU = this.f14017s1.u();
        int iT = this.f14017s1.t();
        if (fo.l.v(i11, i12) && !this.f14017s1.R()) {
            iU = aVar.u();
            iT = aVar.t();
        }
        j<TranscodeType> jVar2 = this.f14017s1;
        ao.b bVar2 = bVar;
        bVar2.p(eVarZ0, jVar2.y0(obj, hVar, hVar2, bVar2, jVar2.X, jVar2.x(), iU, iT, this.f14017s1, executor));
        return bVar2;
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
    private ao.e z0(Object obj, bo.h<TranscodeType> hVar, ao.h<TranscodeType> hVar2, ao.f fVar, l<?, ? super TranscodeType> lVar, g gVar, int i11, int i12, ao.a<?> aVar, Executor executor) {
        j<TranscodeType> jVar = this.f14016d1;
        if (jVar == null) {
            if (this.f14018x1 == null) {
                return O0(obj, hVar, hVar2, aVar, fVar, lVar, gVar, i11, i12, executor);
            }
            ao.l lVar2 = new ao.l(obj, fVar);
            lVar2.o(O0(obj, hVar, hVar2, aVar, lVar2, lVar, gVar, i11, i12, executor), O0(obj, hVar, hVar2, aVar.clone().k0(this.f14018x1.floatValue()), lVar2, lVar, C0(gVar), i11, i12, executor));
            return lVar2;
        }
        if (this.X1) {
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        }
        l<?, ? super TranscodeType> lVar3 = jVar.f14019y1 ? lVar : jVar.X;
        g gVarX = jVar.K() ? this.f14016d1.x() : C0(gVar);
        int iU = this.f14016d1.u();
        int iT = this.f14016d1.t();
        if (fo.l.v(i11, i12) && !this.f14016d1.R()) {
            iU = aVar.u();
            iT = aVar.t();
        }
        ao.l lVar4 = new ao.l(obj, fVar);
        ao.e eVarO0 = O0(obj, hVar, hVar2, aVar, lVar4, lVar, gVar, i11, i12, executor);
        this.X1 = true;
        j jVar2 = (j<TranscodeType>) this.f14016d1;
        ao.e eVarY0 = jVar2.y0(obj, hVar, hVar2, lVar4, lVar3, gVarX, iU, iT, jVar2, executor);
        this.X1 = false;
        lVar4.o(eVarO0, eVarY0);
        return lVar4;
    }

    @Override // ao.a
    /* JADX INFO: renamed from: B0, reason: merged with bridge method [inline-methods] */
    public j<TranscodeType> clone() {
        j<TranscodeType> jVar = (j) super.clone();
        jVar.X = jVar.X.clone();
        if (jVar.Z != null) {
            jVar.Z = new ArrayList(jVar.Z);
        }
        j<TranscodeType> jVar2 = jVar.f14016d1;
        if (jVar2 != null) {
            jVar.f14016d1 = jVar2.clone();
        }
        j<TranscodeType> jVar3 = jVar.f14017s1;
        if (jVar3 != null) {
            jVar.f14017s1 = jVar3.clone();
        }
        return jVar;
    }

    @NonNull
    public <Y extends bo.h<TranscodeType>> Y F0(@NonNull Y y11) {
        return (Y) H0(y11, null, fo.e.b());
    }

    @NonNull
    public <Y extends bo.h<TranscodeType>> Y H0(@NonNull Y y11, ao.h<TranscodeType> hVar, Executor executor) {
        return (Y) G0(y11, hVar, this, executor);
    }

    @NonNull
    public bo.i<ImageView, TranscodeType> I0(@NonNull ImageView imageView) {
        ao.a aVarT;
        fo.l.b();
        fo.k.e(imageView);
        if (!Q() && O() && imageView.getScaleType() != null) {
            switch (a.f14020a[imageView.getScaleType().ordinal()]) {
                case 1:
                    aVarT = clone().T();
                    break;
                case 2:
                    aVarT = clone().U();
                    break;
                case 3:
                case 4:
                case 5:
                    aVarT = clone().V();
                    break;
                case 6:
                    aVarT = clone().U();
                    break;
                default:
                    aVarT = this;
                    break;
            }
        } else {
            aVarT = this;
        }
        return (bo.i) G0(this.Q.a(imageView, this.M), null, aVarT, fo.e.b());
    }

    @NonNull
    public j<TranscodeType> K0(ao.h<TranscodeType> hVar) {
        if (G()) {
            return clone().K0(hVar);
        }
        this.Z = null;
        return v0(hVar);
    }

    @NonNull
    public j<TranscodeType> L0(Object obj) {
        return N0(obj);
    }

    @NonNull
    public j<TranscodeType> M0(String str) {
        return N0(str);
    }

    @NonNull
    public ao.d<TranscodeType> Q0() {
        return R0(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @NonNull
    public ao.d<TranscodeType> R0(int i11, int i12) {
        ao.g gVar = new ao.g(i11, i12);
        return (ao.d) H0(gVar, gVar, fo.e.a());
    }

    @Override // ao.a
    public boolean equals(Object obj) {
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (super.equals(jVar) && Objects.equals(this.M, jVar.M) && this.X.equals(jVar.X) && Objects.equals(this.Y, jVar.Y) && Objects.equals(this.Z, jVar.Z) && Objects.equals(this.f14016d1, jVar.f14016d1) && Objects.equals(this.f14017s1, jVar.f14017s1) && Objects.equals(this.f14018x1, jVar.f14018x1) && this.f14019y1 == jVar.f14019y1 && this.W1 == jVar.W1) {
                return true;
            }
        }
        return false;
    }

    @Override // ao.a
    public int hashCode() {
        return fo.l.r(this.W1, fo.l.r(this.f14019y1, fo.l.q(this.f14018x1, fo.l.q(this.f14017s1, fo.l.q(this.f14016d1, fo.l.q(this.Z, fo.l.q(this.Y, fo.l.q(this.X, fo.l.q(this.M, super.hashCode())))))))));
    }

    @NonNull
    public j<TranscodeType> v0(ao.h<TranscodeType> hVar) {
        if (G()) {
            return clone().v0(hVar);
        }
        if (hVar != null) {
            if (this.Z == null) {
                this.Z = new ArrayList();
            }
            this.Z.add(hVar);
        }
        return h0();
    }

    @Override // ao.a
    @NonNull
    /* JADX INFO: renamed from: w0, reason: merged with bridge method [inline-methods] */
    public j<TranscodeType> a(@NonNull ao.a<?> aVar) {
        fo.k.e(aVar);
        return (j) super.a(aVar);
    }
}
