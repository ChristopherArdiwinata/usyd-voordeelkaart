package i2;

import com.adyen.threeds2.R;
import kotlin.C3791a2;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: SuspendAnimation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aT\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u00042\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00070\u0006H\u0086@¢\u0006\u0004\b\t\u0010\n\u001az\u0010\u0010\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u000b\"\b\b\u0001\u0010\r*\u00020\f2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000e2\u0006\u0010\u0001\u001a\u00028\u00002\u0006\u0010\u0002\u001a\u00028\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0006H\u0086@¢\u0006\u0004\b\u0010\u0010\u0011\u001at\u0010\u0017\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u000b\"\b\b\u0001\u0010\r*\u00020\f*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00122\u0006\u0010\u0002\u001a\u00028\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\b\b\u0002\u0010\u0014\u001a\u00020\u00132 \b\u0002\u0010\b\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0016\u0012\u0004\u0012\u00020\u00070\u0015H\u0086@¢\u0006\u0004\b\u0017\u0010\u0018\u001aj\u0010\u001a\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u000b\"\b\b\u0001\u0010\r*\u00020\f*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00122\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00192\b\b\u0002\u0010\u0014\u001a\u00020\u00132 \b\u0002\u0010\b\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0016\u0012\u0004\u0012\u00020\u00070\u0015H\u0086@¢\u0006\u0004\b\u001a\u0010\u001b\u001ap\u0010 \u001a\u00020\u0007\"\u0004\b\u0000\u0010\u000b\"\b\b\u0001\u0010\r*\u00020\f*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00122\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2 \b\u0002\u0010\b\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0016\u0012\u0004\u0012\u00020\u00070\u0015H\u0080@¢\u0006\u0004\b \u0010!\u001aJ\u0010$\u001a\u00028\u0000\"\u0004\b\u0000\u0010\"\"\u0004\b\u0001\u0010\u000b\"\b\b\u0002\u0010\r*\u00020\f*\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u001c2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00028\u00000\u0015H\u0082@¢\u0006\u0004\b$\u0010%\u001aC\u0010'\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u000b\"\b\b\u0001\u0010\r*\u00020\f*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00162\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0012H\u0000¢\u0006\u0004\b'\u0010(\u001a\u0087\u0001\u0010,\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u000b\"\b\b\u0001\u0010\r*\u00020\f*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00162\u0006\u0010)\u001a\u00020\u001e2\u0006\u0010*\u001a\u00020\u00002\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001c2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00122\u001e\u0010\b\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0016\u0012\u0004\u0012\u00020\u00070\u0015H\u0002¢\u0006\u0004\b,\u0010-\u001a\u0087\u0001\u0010/\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u000b\"\b\b\u0001\u0010\r*\u00020\f*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00162\u0006\u0010)\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020\u001e2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001c2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00122\u001e\u0010\b\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0016\u0012\u0004\u0012\u00020\u00070\u0015H\u0002¢\u0006\u0004\b/\u00100\"\u0018\u0010*\u001a\u00020\u0000*\u0002018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b2\u00103¨\u00064"}, d2 = {"", "initialValue", "targetValue", "initialVelocity", "Li2/k;", "animationSpec", "Lkotlin/Function2;", "Ll30/j0;", "block", "j", "(FFFLi2/k;Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T", "Li2/s;", "V", "Li2/u2;", "typeConverter", "l", "(Li2/u2;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Li2/k;Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Li2/m;", "", "sequentialAnimation", "Lkotlin/Function1;", "Li2/j;", "x", "(Li2/m;Ljava/lang/Object;Li2/k;ZLz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Li2/a0;", "u", "(Li2/m;Li2/a0;ZLz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Li2/f;", "animation", "", "startTimeNanos", "k", "(Li2/m;Li2/f;JLz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "R", "onFrame", "A", "(Li2/f;Lz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "state", "F", "(Li2/j;Li2/m;)V", "frameTimeNanos", "durationScale", "anim", m20.a.f49006c, "(Li2/j;JFLi2/f;Li2/m;Lz30/l;)V", "playTimeNanos", "C", "(Li2/j;JJLi2/f;Li2/m;Lz30/l;)V", "Lp30/h;", "E", "(Lp30/h;)F", "animation-core"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a2 {

    /* JADX INFO: compiled from: SuspendAnimation.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.animation.core.SuspendAnimationKt", f = "SuspendAnimation.kt", l = {231, 280}, m = "animate", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a<T, V extends s> extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f36008a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f36009b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f36010c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f36011d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f36012e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f36013f;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f36012e = obj;
            this.f36013f |= Integer.MIN_VALUE;
            return a2.k(null, null, 0L, null, this);
        }
    }

    private static final <R, T, V extends s> Object A(f<T, V> fVar, final z30.l<? super Long, ? extends R> lVar, Continuation<? super R> continuation) {
        return fVar.getIsInfinite() ? n0.a(lVar, continuation) : C3791a2.c(new z30.l() { // from class: i2.y1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return a2.B(lVar, ((Long) obj).longValue());
            }
        }, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object B(z30.l lVar, long j11) {
        return lVar.invoke(Long.valueOf(j11));
    }

    private static final <T, V extends s> void C(j<T, V> jVar, long j11, long j12, f<T, V> fVar, AnimationState<T, V> animationState, z30.l<? super j<T, V>, l30.j0> lVar) {
        jVar.j(j11);
        jVar.l(fVar.f(j12));
        jVar.m(fVar.b(j12));
        if (fVar.c(j12)) {
            jVar.i(jVar.getLastFrameTimeNanos());
            jVar.k(false);
        }
        F(jVar, animationState);
        lVar.invoke(jVar);
    }

    private static final <T, V extends s> void D(j<T, V> jVar, long j11, float f11, f<T, V> fVar, AnimationState<T, V> animationState, z30.l<? super j<T, V>, l30.j0> lVar) {
        C(jVar, j11, f11 == 0.0f ? fVar.getDurationNanos() : (long) ((j11 - jVar.getStartTimeNanos()) / f11), fVar, animationState, lVar);
    }

    public static final float E(p30.h hVar) {
        o4.n nVar = (o4.n) hVar.get(o4.n.INSTANCE);
        float fB0 = nVar != null ? nVar.b0() : 1.0f;
        if (!(fB0 >= 0.0f)) {
            d1.b("negative scale factor");
        }
        return fB0;
    }

    public static final <T, V extends s> void F(j<T, V> jVar, AnimationState<T, V> animationState) {
        animationState.p(jVar.e());
        t.f(animationState.j(), jVar.g());
        animationState.m(jVar.getFinishedTimeNanos());
        animationState.n(jVar.getLastFrameTimeNanos());
        animationState.o(jVar.h());
    }

    public static final Object j(float f11, float f12, float f13, k<Float> kVar, z30.p<? super Float, ? super Float, l30.j0> pVar, Continuation<? super l30.j0> continuation) {
        Object objL = l(o3.L(kotlin.jvm.internal.l.f45120a), kotlin.coroutines.jvm.internal.b.c(f11), kotlin.coroutines.jvm.internal.b.c(f12), kotlin.coroutines.jvm.internal.b.c(f13), kVar, pVar, continuation);
        return objL == q30.b.f() ? objL : l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Type inference failed for: r12v0, types: [T, i2.j] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T, V extends i2.s> java.lang.Object k(final i2.AnimationState<T, V> r23, i2.f<T, V> r24, long r25, final z30.l<? super i2.j<T, V>, l30.j0> r27, kotlin.coroutines.Continuation<? super l30.j0> r28) {
        /*
            Method dump skipped, instruction units count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i2.a2.k(i2.m, i2.f, long, z30.l, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final <T, V extends s> Object l(final u2<T, V> u2Var, T t11, T t12, T t13, k<T> kVar, final z30.p<? super T, ? super T, l30.j0> pVar, Continuation<? super l30.j0> continuation) {
        V vG;
        if (t13 == null || (vG = u2Var.a().invoke(t13)) == null) {
            vG = t.g(u2Var.a().invoke(t11));
        }
        s sVar = vG;
        Object objN = n(new AnimationState(u2Var, t11, sVar, 0L, 0L, false, 56, null), new b2(kVar, u2Var, t11, t12, sVar), 0L, new z30.l() { // from class: i2.v1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return a2.o(pVar, u2Var, (j) obj);
            }
        }, continuation, 2, null);
        return objN == q30.b.f() ? objN : l30.j0.f45804a;
    }

    public static /* synthetic */ Object m(float f11, float f12, float f13, k kVar, z30.p pVar, Continuation continuation, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            f13 = 0.0f;
        }
        if ((i11 & 8) != 0) {
            kVar = l.j(0.0f, 0.0f, null, 7, null);
        }
        return j(f11, f12, f13, kVar, pVar, continuation);
    }

    public static /* synthetic */ Object n(AnimationState animationState, f fVar, long j11, z30.l lVar, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            j11 = Long.MIN_VALUE;
        }
        long j12 = j11;
        if ((i11 & 4) != 0) {
            lVar = new z30.l() { // from class: i2.z1
                @Override // z30.l
                public final Object invoke(Object obj2) {
                    return a2.p((j) obj2);
                }
            };
        }
        return k(animationState, fVar, j12, lVar, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o(z30.p pVar, u2 u2Var, j jVar) {
        pVar.invoke(jVar.e(), u2Var.b().invoke(jVar.g()));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p(j jVar) {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, i2.j] */
    public static final l30.j0 q(kotlin.jvm.internal.n0 n0Var, Object obj, f fVar, s sVar, final AnimationState animationState, float f11, z30.l lVar, long j11) {
        ?? jVar = new j(obj, fVar.e(), sVar, j11, fVar.g(), j11, true, new z30.a() { // from class: i2.x1
            @Override // z30.a
            public final Object invoke() {
                return a2.r(animationState);
            }
        });
        D(jVar, j11, f11, fVar, animationState, lVar);
        n0Var.f45123a = jVar;
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r(AnimationState animationState) {
        animationState.o(false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 s(AnimationState animationState) {
        animationState.o(false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final l30.j0 t(kotlin.jvm.internal.n0 n0Var, float f11, f fVar, AnimationState animationState, z30.l lVar, long j11) {
        T t11 = n0Var.f45123a;
        kotlin.jvm.internal.s.f(t11);
        D((j) t11, j11, f11, fVar, animationState, lVar);
        return l30.j0.f45804a;
    }

    public static final <T, V extends s> Object u(AnimationState<T, V> animationState, a0<T> a0Var, boolean z11, z30.l<? super j<T, V>, l30.j0> lVar, Continuation<? super l30.j0> continuation) {
        Object objK = k(animationState, new z(a0Var, animationState.d(), animationState.getValue(), animationState.j()), z11 ? animationState.getLastFrameTimeNanos() : Long.MIN_VALUE, lVar, continuation);
        return objK == q30.b.f() ? objK : l30.j0.f45804a;
    }

    public static /* synthetic */ Object v(AnimationState animationState, a0 a0Var, boolean z11, z30.l lVar, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        if ((i11 & 4) != 0) {
            lVar = new z30.l() { // from class: i2.u1
                @Override // z30.l
                public final Object invoke(Object obj2) {
                    return a2.w((j) obj2);
                }
            };
        }
        return u(animationState, a0Var, z11, lVar, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 w(j jVar) {
        return l30.j0.f45804a;
    }

    public static final <T, V extends s> Object x(AnimationState<T, V> animationState, T t11, k<T> kVar, boolean z11, z30.l<? super j<T, V>, l30.j0> lVar, Continuation<? super l30.j0> continuation) {
        Object objK = k(animationState, new b2(kVar, animationState.d(), animationState.getValue(), t11, animationState.j()), z11 ? animationState.getLastFrameTimeNanos() : Long.MIN_VALUE, lVar, continuation);
        return objK == q30.b.f() ? objK : l30.j0.f45804a;
    }

    public static /* synthetic */ Object y(AnimationState animationState, Object obj, k kVar, boolean z11, z30.l lVar, Continuation continuation, int i11, Object obj2) {
        if ((i11 & 2) != 0) {
            kVar = l.j(0.0f, 0.0f, null, 7, null);
        }
        k kVar2 = kVar;
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        boolean z12 = z11;
        if ((i11 & 8) != 0) {
            lVar = new z30.l() { // from class: i2.w1
                @Override // z30.l
                public final Object invoke(Object obj3) {
                    return a2.z((j) obj3);
                }
            };
        }
        return x(animationState, obj, kVar2, z12, lVar, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 z(j jVar) {
        return l30.j0.f45804a;
    }
}
