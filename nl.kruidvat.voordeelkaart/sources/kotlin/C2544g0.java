package kotlin;

import com.adyen.threeds2.R;
import f70.i;
import f70.o0;
import i2.AnimationState;
import i2.a0;
import i2.a2;
import i2.j;
import java.util.concurrent.CancellationException;
import kotlin.C2225m1;
import kotlin.C2544g0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.k0;
import l30.j0;
import l30.v;
import l6.e;
import o4.n;
import q30.b;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: p2.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Scrollable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001c\u0010\u000b\u001a\u00020\u0003*\u00020\t2\u0006\u0010\n\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0013R\"\u0010\u001b\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lp2/g0;", "Lp2/h2;", "Li2/a0;", "", "flingDecay", "Lo4/n;", "motionDurationScale", "<init>", "(Li2/a0;Lo4/n;)V", "Lp2/f2;", "initialVelocity", "a", "(Lp2/f2;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ll6/e;", "density", "Ll30/j0;", "b", "(Ll6/e;)V", "Li2/a0;", "Lo4/n;", "", "c", "I", "f", "()I", "g", "(I)V", "lastAnimationCycleCount", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2544g0 implements InterfaceC2551h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private a0<Float> flingDecay;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final n motionDurationScale;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int lastAnimationCycleCount;

    /* JADX INFO: renamed from: p2.g0$a */
    /* JADX INFO: compiled from: Scrollable.kt */
    @f(c = "androidx.compose.foundation.gestures.DefaultFlingBehavior$performFling$2", f = "Scrollable.kt", l = {1048}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "", "<anonymous>", "(Lf70/o0;)F"}, k = 3, mv = {2, 0, 0})
    static final class a extends m implements p<o0, Continuation<? super Float>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f59576a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f59577b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f59578c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f59579d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ C2544g0 f59580e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ InterfaceC2541f2 f59581f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(float f11, C2544g0 c2544g0, InterfaceC2541f2 interfaceC2541f2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f59579d = f11;
            this.f59580e = c2544g0;
            this.f59581f = interfaceC2541f2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 l(k0 k0Var, InterfaceC2541f2 interfaceC2541f2, k0 k0Var2, C2544g0 c2544g0, j jVar) {
            float fFloatValue = ((Number) jVar.e()).floatValue() - k0Var.f45119a;
            float fD = interfaceC2541f2.d(fFloatValue);
            k0Var.f45119a = ((Number) jVar.e()).floatValue();
            k0Var2.f45119a = ((Number) jVar.f()).floatValue();
            if (Math.abs(fFloatValue - fD) > 0.5f) {
                jVar.a();
            }
            c2544g0.g(c2544g0.getLastAnimationCycleCount() + 1);
            return j0.f45804a;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f59579d, this.f59580e, this.f59581f, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super Float> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            float f11;
            AnimationState animationState;
            k0 k0Var;
            a0 a0Var;
            l lVar;
            Object objF = b.f();
            int i11 = this.f59578c;
            if (i11 == 0) {
                v.b(obj);
                if (Math.abs(this.f59579d) > 1.0f) {
                    final k0 k0Var2 = new k0();
                    k0Var2.f45119a = this.f59579d;
                    final k0 k0Var3 = new k0();
                    AnimationState animationStateC = i2.n.c(0.0f, this.f59579d, 0L, 0L, false, 28, null);
                    try {
                        a0Var = this.f59580e.flingDecay;
                        final InterfaceC2541f2 interfaceC2541f2 = this.f59581f;
                        final C2544g0 c2544g0 = this.f59580e;
                        lVar = new l() { // from class: p2.f0
                            @Override // z30.l
                            public final Object invoke(Object obj2) {
                                return C2544g0.a.l(k0Var3, interfaceC2541f2, k0Var2, c2544g0, (j) obj2);
                            }
                        };
                        this.f59576a = k0Var2;
                        this.f59577b = animationStateC;
                        this.f59578c = 1;
                        animationState = animationStateC;
                        try {
                        } catch (CancellationException unused) {
                            k0Var = k0Var2;
                            k0Var.f45119a = ((Number) animationState.h()).floatValue();
                        }
                    } catch (CancellationException unused2) {
                        animationState = animationStateC;
                    }
                    if (a2.v(animationState, a0Var, false, lVar, this, 2, null) == objF) {
                        return objF;
                    }
                    k0Var = k0Var2;
                    f11 = k0Var.f45119a;
                } else {
                    f11 = this.f59579d;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                animationState = (AnimationState) this.f59577b;
                k0Var = (k0) this.f59576a;
                try {
                    v.b(obj);
                } catch (CancellationException unused3) {
                    k0Var.f45119a = ((Number) animationState.h()).floatValue();
                }
                f11 = k0Var.f45119a;
            }
            return kotlin.coroutines.jvm.internal.b.c(f11);
        }
    }

    public C2544g0(a0<Float> a0Var, n nVar) {
        this.flingDecay = a0Var;
        this.motionDurationScale = nVar;
    }

    @Override // kotlin.InterfaceC2555i1
    public Object a(InterfaceC2541f2 interfaceC2541f2, float f11, Continuation<? super Float> continuation) {
        this.lastAnimationCycleCount = 0;
        return i.g(this.motionDurationScale, new a(f11, this, interfaceC2541f2, null), continuation);
    }

    @Override // kotlin.InterfaceC2551h2
    public void b(e density) {
        this.flingDecay = C2225m1.c(density);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getLastAnimationCycleCount() {
        return this.lastAnimationCycleCount;
    }

    public final void g(int i11) {
        this.lastAnimationCycleCount = i11;
    }

    public /* synthetic */ C2544g0(a0 a0Var, n nVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(a0Var, (i11 & 2) != 0 ? C2571l2.g() : nVar);
    }
}
