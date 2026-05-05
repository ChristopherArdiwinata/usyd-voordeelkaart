package q2;

import com.adyen.threeds2.R;
import f70.o0;
import i2.AnimationState;
import i2.a0;
import i2.c0;
import kotlin.C2571l2;
import kotlin.InterfaceC2527c3;
import kotlin.InterfaceC2541f2;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.k0;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import q2.h;

/* JADX INFO: compiled from: SnapFlingBehavior.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\t\u0010\nJ<\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110\u0010*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\rH\u0082@¢\u0006\u0004\b\u0012\u0010\u0013JD\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110\u0017*\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\rH\u0082@¢\u0006\u0004\b\u0018\u0010\u0019JD\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110\u0010*\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\rH\u0082@¢\u0006\u0004\b\u001c\u0010\u0019J\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ0\u0010!\u001a\u00020\u0005*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\rH\u0096@¢\u0006\u0004\b!\u0010\u0013J\u001a\u0010$\u001a\u00020\u001d2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0096\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\"\u00105\u001a\u00020/8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b!\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104¨\u00066"}, d2 = {"Lq2/h;", "Lp2/c3;", "Lq2/n;", "snapLayoutInfoProvider", "Li2/a0;", "", "decayAnimationSpec", "Li2/k;", "snapAnimationSpec", "<init>", "(Lq2/n;Li2/a0;Li2/k;)V", "Lp2/f2;", "initialVelocity", "Lkotlin/Function1;", "Ll30/j0;", "onRemainingScrollOffsetUpdate", "Lq2/a;", "Li2/o;", "j", "(Lp2/f2;FLz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "offset", "velocity", "updateRemainingScrollOffset", "Li2/m;", "m", "(Lp2/f2;FFLz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "initialTargetOffset", "onAnimationStep", "l", "", "k", "(FF)Z", "onRemainingDistanceUpdated", "d", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Lq2/n;", "b", "Li2/a0;", "c", "Li2/k;", "Lo4/n;", "Lo4/n;", "getMotionScaleDuration$foundation", "()Lo4/n;", "setMotionScaleDuration$foundation", "(Lo4/n;)V", "motionScaleDuration", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h implements InterfaceC2527c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final n snapLayoutInfoProvider;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final a0<Float> decayAnimationSpec;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final i2.k<Float> snapAnimationSpec;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private o4.n motionScaleDuration = C2571l2.g();

    /* JADX INFO: compiled from: SnapFlingBehavior.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior", f = "SnapFlingBehavior.kt", l = {R.styleable.AppCompatTheme_tooltipForegroundColor}, m = "fling", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f62343a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f62344b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f62346d;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f62344b = obj;
            this.f62346d |= Integer.MIN_VALUE;
            return h.this.j(null, 0.0f, null, this);
        }
    }

    /* JADX INFO: compiled from: SnapFlingBehavior.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$result$1", f = "SnapFlingBehavior.kt", l = {134, 150}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lf70/o0;", "Lq2/a;", "", "Li2/o;", "<anonymous>", "(Lf70/o0;)Lq2/a;"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super q2.a<Float, i2.o>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f62347a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f62348b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f62350d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.l<Float, j0> f62351e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ InterfaceC2541f2 f62352f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(float f11, z30.l<? super Float, j0> lVar, InterfaceC2541f2 interfaceC2541f2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f62350d = f11;
            this.f62351e = lVar;
            this.f62352f = interfaceC2541f2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 m(k0 k0Var, z30.l lVar, float f11) {
            float f12 = k0Var.f45119a - f11;
            k0Var.f45119a = f12;
            lVar.invoke(Float.valueOf(f12));
            return j0.f45804a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 n(k0 k0Var, z30.l lVar, float f11) {
            float f12 = k0Var.f45119a - f11;
            k0Var.f45119a = f12;
            lVar.invoke(Float.valueOf(f12));
            return j0.f45804a;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return h.this.new b(this.f62350d, this.f62351e, this.f62352f, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super q2.a<Float, i2.o>> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            final k0 k0Var;
            Object objM;
            Object objF = q30.b.f();
            int i11 = this.f62348b;
            if (i11 == 0) {
                v.b(obj);
                float fB = h.this.snapLayoutInfoProvider.b(this.f62350d, c0.a(h.this.decayAnimationSpec, 0.0f, this.f62350d));
                if (Float.isNaN(fB)) {
                    s2.e.c("calculateApproachOffset returned NaN. Please use a valid value.");
                }
                k0Var = new k0();
                float fAbs = Math.abs(fB) * Math.signum(this.f62350d);
                k0Var.f45119a = fAbs;
                this.f62351e.invoke(kotlin.coroutines.jvm.internal.b.c(fAbs));
                h hVar = h.this;
                InterfaceC2541f2 interfaceC2541f2 = this.f62352f;
                float f11 = k0Var.f45119a;
                float f12 = this.f62350d;
                final z30.l<Float, j0> lVar = this.f62351e;
                z30.l lVar2 = new z30.l() { // from class: q2.i
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return h.b.m(k0Var, lVar, ((Float) obj2).floatValue());
                    }
                };
                this.f62347a = k0Var;
                this.f62348b = 1;
                objM = hVar.m(interfaceC2541f2, f11, f12, lVar2, this);
                if (objM != objF) {
                }
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            k0 k0Var2 = (k0) this.f62347a;
            v.b(obj);
            k0Var = k0Var2;
            objM = obj;
            AnimationState animationState = (AnimationState) objM;
            float fA = h.this.snapLayoutInfoProvider.a(((Number) animationState.h()).floatValue());
            if (Float.isNaN(fA)) {
                s2.e.c("calculateSnapOffset returned NaN. Please use a valid value.");
            }
            k0Var.f45119a = fA;
            InterfaceC2541f2 interfaceC2541f22 = this.f62352f;
            AnimationState animationStateG = i2.n.g(animationState, 0.0f, 0.0f, 0L, 0L, false, 30, null);
            i2.k kVar = h.this.snapAnimationSpec;
            final z30.l<Float, j0> lVar3 = this.f62351e;
            z30.l lVar4 = new z30.l() { // from class: q2.j
                @Override // z30.l
                public final Object invoke(Object obj2) {
                    return h.b.n(k0Var, lVar3, ((Float) obj2).floatValue());
                }
            };
            this.f62347a = null;
            this.f62348b = 2;
            Object objI = m.i(interfaceC2541f22, fA, fA, animationStateG, kVar, lVar4, this);
            return objI == objF ? objF : objI;
        }
    }

    /* JADX INFO: compiled from: SnapFlingBehavior.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior", f = "SnapFlingBehavior.kt", l = {R.styleable.AppCompatTheme_spinnerStyle}, m = "performFling", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f62353a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f62355c;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f62353a = obj;
            this.f62355c |= Integer.MIN_VALUE;
            return h.this.d(null, 0.0f, null, this);
        }
    }

    /* JADX INFO: compiled from: SnapFlingBehavior.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior", f = "SnapFlingBehavior.kt", l = {174}, m = "tryApproach", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f62356a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f62358c;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f62356a = obj;
            this.f62358c |= Integer.MIN_VALUE;
            return h.this.m(null, 0.0f, 0.0f, null, this);
        }
    }

    public h(n nVar, a0<Float> a0Var, i2.k<Float> kVar) {
        this.snapLayoutInfoProvider = nVar;
        this.decayAnimationSpec = a0Var;
        this.snapAnimationSpec = kVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(kotlin.InterfaceC2541f2 r11, float r12, z30.l<? super java.lang.Float, l30.j0> r13, kotlin.coroutines.Continuation<? super q2.a<java.lang.Float, i2.o>> r14) {
        /*
            r10 = this;
            boolean r0 = r14 instanceof q2.h.a
            if (r0 == 0) goto L13
            r0 = r14
            q2.h$a r0 = (q2.h.a) r0
            int r1 = r0.f62346d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f62346d = r1
            goto L18
        L13:
            q2.h$a r0 = new q2.h$a
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.f62344b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f62346d
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r11 = r0.f62343a
            r13 = r11
            z30.l r13 = (z30.l) r13
            l30.v.b(r14)
            goto L51
        L2e:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L36:
            l30.v.b(r14)
            o4.n r14 = r10.motionScaleDuration
            q2.h$b r4 = new q2.h$b
            r9 = 0
            r5 = r10
            r8 = r11
            r6 = r12
            r7 = r13
            r4.<init>(r6, r7, r8, r9)
            r0.f62343a = r7
            r0.f62346d = r3
            java.lang.Object r14 = f70.i.g(r14, r4, r0)
            if (r14 != r1) goto L50
            return r1
        L50:
            r13 = r7
        L51:
            q2.a r14 = (q2.a) r14
            r11 = 0
            java.lang.Float r11 = kotlin.coroutines.jvm.internal.b.c(r11)
            r13.invoke(r11)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: q2.h.j(p2.f2, float, z30.l, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final boolean k(float offset, float velocity) {
        return Math.abs(c0.a(this.decayAnimationSpec, 0.0f, velocity)) >= Math.abs(offset);
    }

    private final Object l(InterfaceC2541f2 interfaceC2541f2, float f11, float f12, z30.l<? super Float, j0> lVar, Continuation<? super q2.a<Float, i2.o>> continuation) {
        return m.k(interfaceC2541f2, f11, f12, k(f11, f12) ? new q2.c(this.decayAnimationSpec) : new q(this.snapAnimationSpec), lVar, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m(kotlin.InterfaceC2541f2 r18, float r19, float r20, z30.l<? super java.lang.Float, l30.j0> r21, kotlin.coroutines.Continuation<? super i2.AnimationState<java.lang.Float, i2.o>> r22) {
        /*
            r17 = this;
            r0 = r22
            boolean r1 = r0 instanceof q2.h.d
            if (r1 == 0) goto L18
            r1 = r0
            q2.h$d r1 = (q2.h.d) r1
            int r2 = r1.f62358c
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L18
            int r2 = r2 - r3
            r1.f62358c = r2
            r2 = r17
        L16:
            r7 = r1
            goto L20
        L18:
            q2.h$d r1 = new q2.h$d
            r2 = r17
            r1.<init>(r0)
            goto L16
        L20:
            java.lang.Object r0 = r7.f62356a
            java.lang.Object r1 = q30.b.f()
            int r3 = r7.f62358c
            r4 = 1
            if (r3 == 0) goto L39
            if (r3 != r4) goto L31
            l30.v.b(r0)
            goto L71
        L31:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L39:
            l30.v.b(r0)
            float r0 = java.lang.Math.abs(r19)
            r3 = 0
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 != 0) goto L46
            goto L4e
        L46:
            float r0 = java.lang.Math.abs(r20)
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 != 0) goto L60
        L4e:
            r15 = 28
            r16 = 0
            r10 = 0
            r12 = 0
            r14 = 0
            r8 = r19
            r9 = r20
            i2.m r0 = i2.n.c(r8, r9, r10, r12, r14, r15, r16)
            return r0
        L60:
            r7.f62358c = r4
            r3 = r18
            r4 = r19
            r5 = r20
            r6 = r21
            java.lang.Object r0 = r2.l(r3, r4, r5, r6, r7)
            if (r0 != r1) goto L71
            return r1
        L71:
            q2.a r0 = (q2.a) r0
            i2.m r0 = r0.c()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: q2.h.m(p2.f2, float, float, z30.l, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlin.InterfaceC2527c3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object d(kotlin.InterfaceC2541f2 r5, float r6, z30.l<? super java.lang.Float, l30.j0> r7, kotlin.coroutines.Continuation<? super java.lang.Float> r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof q2.h.c
            if (r0 == 0) goto L13
            r0 = r8
            q2.h$c r0 = (q2.h.c) r0
            int r1 = r0.f62355c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f62355c = r1
            goto L18
        L13:
            q2.h$c r0 = new q2.h$c
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f62353a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f62355c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            l30.v.b(r8)
            goto L3d
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            l30.v.b(r8)
            r0.f62355c = r3
            java.lang.Object r8 = r4.j(r5, r6, r7, r0)
            if (r8 != r1) goto L3d
            return r1
        L3d:
            q2.a r8 = (q2.a) r8
            java.lang.Object r5 = r8.a()
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            i2.m r6 = r8.b()
            r7 = 0
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 != 0) goto L53
            goto L5d
        L53:
            java.lang.Object r5 = r6.h()
            java.lang.Number r5 = (java.lang.Number) r5
            float r7 = r5.floatValue()
        L5d:
            java.lang.Float r5 = kotlin.coroutines.jvm.internal.b.c(r7)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: q2.h.d(p2.f2, float, z30.l, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public boolean equals(Object other) {
        if (other instanceof h) {
            h hVar = (h) other;
            if (s.e(hVar.snapAnimationSpec, this.snapAnimationSpec) && s.e(hVar.decayAnimationSpec, this.decayAnimationSpec) && s.e(hVar.snapLayoutInfoProvider, this.snapLayoutInfoProvider)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.snapAnimationSpec.hashCode() * 31) + this.decayAnimationSpec.hashCode()) * 31) + this.snapLayoutInfoProvider.hashCode();
    }
}
