package q2;

import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import i2.a0;
import java.util.concurrent.CancellationException;
import kotlin.InterfaceC2527c3;
import kotlin.InterfaceC2541f2;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.k0;
import l30.j0;

/* JADX INFO: compiled from: SnapFlingBehavior.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a1\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\b\u0010\t\u001aX\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e0\u0013*\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00032\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e0\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00110\u0010H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015\u001a^\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e0\u0013*\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00032\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e0\u00172\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00110\u0010H\u0082@¢\u0006\u0004\b\u0019\u0010\u001a\u001af\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e0\u0013*\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00032\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e0\u00172\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00110\u0010H\u0082@¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001b\u0010 \u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b \u0010!\"\u001a\u0010'\u001a\u00020\"8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Lq2/n;", "snapLayoutInfoProvider", "Li2/a0;", "", "decayAnimationSpec", "Li2/k;", "snapAnimationSpec", "Lp2/c3;", "n", "(Lq2/n;Li2/a0;Li2/k;)Lp2/c3;", "Lp2/f2;", "initialTargetOffset", "initialVelocity", "Lq2/b;", "Li2/o;", "animation", "Lkotlin/Function1;", "Ll30/j0;", "onAnimationStep", "Lq2/a;", "k", "(Lp2/f2;FFLq2/b;Lz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "targetOffset", "Li2/m;", "animationState", "f", "(Lp2/f2;FLi2/m;Li2/a0;Lz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelOffset", "animationSpec", "i", "(Lp2/f2;FFLi2/m;Li2/k;Lz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "target", "l", "(FF)F", "Ll6/i;", "a", "F", "m", "()F", "MinFlingVelocityDp", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f62371a = l6.i.j(Constants.MINIMAL_ERROR_STATUS_CODE);

    /* JADX INFO: compiled from: SnapFlingBehavior.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt", f = "SnapFlingBehavior.kt", l = {308}, m = "animateDecay", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f62372a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f62373b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f62374c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f62375d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f62376e;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f62375d = obj;
            this.f62376e |= Integer.MIN_VALUE;
            return m.f(null, 0.0f, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: SnapFlingBehavior.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt", f = "SnapFlingBehavior.kt", l = {349}, m = "animateWithTarget", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f62377a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f62378b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f62379c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f62380d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f62381e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f62382f;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f62381e = obj;
            this.f62382f |= Integer.MIN_VALUE;
            return m.i(null, 0.0f, 0.0f, null, null, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object f(final kotlin.InterfaceC2541f2 r5, final float r6, i2.AnimationState<java.lang.Float, i2.o> r7, i2.a0<java.lang.Float> r8, final z30.l<? super java.lang.Float, l30.j0> r9, kotlin.coroutines.Continuation<? super q2.a<java.lang.Float, i2.o>> r10) {
        /*
            boolean r0 = r10 instanceof q2.m.a
            if (r0 == 0) goto L13
            r0 = r10
            q2.m$a r0 = (q2.m.a) r0
            int r1 = r0.f62376e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f62376e = r1
            goto L18
        L13:
            q2.m$a r0 = new q2.m$a
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f62375d
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f62376e
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            float r6 = r0.f62372a
            java.lang.Object r5 = r0.f62374c
            kotlin.jvm.internal.k0 r5 = (kotlin.jvm.internal.k0) r5
            java.lang.Object r7 = r0.f62373b
            i2.m r7 = (i2.AnimationState) r7
            l30.v.b(r10)
            goto L6b
        L33:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3b:
            l30.v.b(r10)
            kotlin.jvm.internal.k0 r10 = new kotlin.jvm.internal.k0
            r10.<init>()
            java.lang.Object r2 = r7.h()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L54
            r2 = r3
            goto L55
        L54:
            r2 = 0
        L55:
            r2 = r2 ^ r3
            q2.k r4 = new q2.k
            r4.<init>()
            r0.f62373b = r7
            r0.f62374c = r10
            r0.f62372a = r6
            r0.f62376e = r3
            java.lang.Object r5 = i2.a2.u(r7, r8, r2, r4, r0)
            if (r5 != r1) goto L6a
            return r1
        L6a:
            r5 = r10
        L6b:
            q2.a r8 = new q2.a
            float r5 = r5.f45119a
            float r6 = r6 - r5
            java.lang.Float r5 = kotlin.coroutines.jvm.internal.b.c(r6)
            r8.<init>(r5, r7)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: q2.m.f(p2.f2, float, i2.m, i2.a0, z30.l, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final void g(i2.j<Float, i2.o> jVar, InterfaceC2541f2 interfaceC2541f2, z30.l<? super Float, j0> lVar, float f11) {
        float fD;
        try {
            fD = interfaceC2541f2.d(f11);
        } catch (CancellationException unused) {
            jVar.a();
            fD = 0.0f;
        }
        lVar.invoke(Float.valueOf(fD));
        if (Math.abs(f11 - fD) > 0.5f) {
            jVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h(float f11, k0 k0Var, InterfaceC2541f2 interfaceC2541f2, z30.l lVar, i2.j jVar) {
        if (Math.abs(((Number) jVar.e()).floatValue()) >= Math.abs(f11)) {
            float fL = l(((Number) jVar.e()).floatValue(), f11);
            g(jVar, interfaceC2541f2, lVar, fL - k0Var.f45119a);
            jVar.a();
            k0Var.f45119a = fL;
        } else {
            g(jVar, interfaceC2541f2, lVar, ((Number) jVar.e()).floatValue() - k0Var.f45119a);
            k0Var.f45119a = ((Number) jVar.e()).floatValue();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object i(final kotlin.InterfaceC2541f2 r20, float r21, final float r22, i2.AnimationState<java.lang.Float, i2.o> r23, i2.k<java.lang.Float> r24, final z30.l<? super java.lang.Float, l30.j0> r25, kotlin.coroutines.Continuation<? super q2.a<java.lang.Float, i2.o>> r26) {
        /*
            r0 = r26
            boolean r1 = r0 instanceof q2.m.b
            if (r1 == 0) goto L16
            r1 = r0
            q2.m$b r1 = (q2.m.b) r1
            int r2 = r1.f62382f
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L16
            int r2 = r2 - r3
            r1.f62382f = r2
        L14:
            r7 = r1
            goto L1c
        L16:
            q2.m$b r1 = new q2.m$b
            r1.<init>(r0)
            goto L14
        L1c:
            java.lang.Object r0 = r7.f62381e
            java.lang.Object r1 = q30.b.f()
            int r2 = r7.f62382f
            r3 = 1
            if (r2 == 0) goto L43
            if (r2 != r3) goto L3b
            float r1 = r7.f62378b
            float r2 = r7.f62377a
            java.lang.Object r3 = r7.f62380d
            kotlin.jvm.internal.k0 r3 = (kotlin.jvm.internal.k0) r3
            java.lang.Object r4 = r7.f62379c
            i2.m r4 = (i2.AnimationState) r4
            l30.v.b(r0)
            r9 = r2
            r10 = r4
            goto L95
        L3b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L43:
            l30.v.b(r0)
            kotlin.jvm.internal.k0 r0 = new kotlin.jvm.internal.k0
            r0.<init>()
            java.lang.Object r2 = r23.h()
            java.lang.Number r2 = (java.lang.Number) r2
            float r8 = r2.floatValue()
            java.lang.Float r2 = kotlin.coroutines.jvm.internal.b.c(r21)
            java.lang.Object r4 = r23.h()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 != 0) goto L6a
            r4 = r3
            goto L6b
        L6a:
            r4 = 0
        L6b:
            r5 = r4 ^ 1
            q2.l r6 = new q2.l
            r4 = r20
            r9 = r22
            r10 = r25
            r6.<init>()
            r4 = r23
            r7.f62379c = r4
            r7.f62380d = r0
            r9 = r21
            r7.f62377a = r9
            r7.f62378b = r8
            r7.f62382f = r3
            r3 = r2
            r2 = r4
            r4 = r24
            java.lang.Object r3 = i2.a2.x(r2, r3, r4, r5, r6, r7)
            if (r3 != r1) goto L91
            return r1
        L91:
            r10 = r23
            r3 = r0
            r1 = r8
        L95:
            java.lang.Object r0 = r10.h()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            float r12 = l(r0, r1)
            q2.a r0 = new q2.a
            float r1 = r3.f45119a
            float r9 = r9 - r1
            java.lang.Float r1 = kotlin.coroutines.jvm.internal.b.c(r9)
            r18 = 29
            r19 = 0
            r11 = 0
            r13 = 0
            r15 = 0
            r17 = 0
            i2.m r2 = i2.n.g(r10, r11, r12, r13, r15, r17, r18, r19)
            r0.<init>(r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: q2.m.i(p2.f2, float, float, i2.m, i2.k, z30.l, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j(float f11, k0 k0Var, InterfaceC2541f2 interfaceC2541f2, z30.l lVar, i2.j jVar) {
        float fD;
        float fL = l(((Number) jVar.e()).floatValue(), f11);
        float f12 = fL - k0Var.f45119a;
        try {
            fD = interfaceC2541f2.d(f12);
        } catch (CancellationException unused) {
            jVar.a();
            fD = 0.0f;
        }
        lVar.invoke(Float.valueOf(fD));
        if (Math.abs(f12 - fD) > 0.5f || fL != ((Number) jVar.e()).floatValue()) {
            jVar.a();
        }
        k0Var.f45119a += fD;
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object k(InterfaceC2541f2 interfaceC2541f2, float f11, float f12, q2.b<Float, i2.o> bVar, z30.l<? super Float, j0> lVar, Continuation<? super q2.a<Float, i2.o>> continuation) {
        return bVar.a(interfaceC2541f2, kotlin.coroutines.jvm.internal.b.c(f11), kotlin.coroutines.jvm.internal.b.c(f12), lVar, continuation);
    }

    private static final float l(float f11, float f12) {
        if (f12 == 0.0f) {
            return 0.0f;
        }
        return f12 > 0.0f ? f40.k.i(f11, f12) : f40.k.e(f11, f12);
    }

    public static final float m() {
        return f62371a;
    }

    public static final InterfaceC2527c3 n(n nVar, a0<Float> a0Var, i2.k<Float> kVar) {
        return new h(nVar, a0Var, kVar);
    }
}
