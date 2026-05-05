package kotlin;

import androidx.compose.runtime.snapshots.g;
import com.adyen.threeds2.R;
import f70.b2;
import f70.k;
import f70.o0;
import i2.AnimationState;
import i2.a2;
import i2.l;
import i2.m1;
import i2.n;
import i2.o;
import i2.o3;
import i2.u2;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import l30.j0;
import l30.v;
import l6.e;
import q30.b;
import z30.p;

/* JADX INFO: renamed from: x2.m1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LazyLayoutScrollDeltaBetweenPasses.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0000¢\u0006\u0004\b\r\u0010\u0003R$\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00170\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lx2/m1;", "", "<init>", "()V", "", "delta", "Ll6/e;", "density", "Lf70/o0;", "coroutineScope", "Ll30/j0;", "e", "(FLl6/e;Lf70/o0;)V", "d", "Lf70/b2;", "a", "Lf70/b2;", "getJob$foundation", "()Lf70/b2;", "setJob$foundation", "(Lf70/b2;)V", "job", "Li2/m;", "Li2/o;", "b", "Li2/m;", "_scrollDeltaBetweenPasses", "()F", "scrollDeltaBetweenPasses", "", "c", "()Z", "isActive", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3668m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private b2 job;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private AnimationState<Float, o> _scrollDeltaBetweenPasses;

    /* JADX INFO: renamed from: x2.m1$a */
    /* JADX INFO: compiled from: LazyLayoutScrollDeltaBetweenPasses.kt */
    @f(c = "androidx.compose.foundation.lazy.layout.LazyLayoutScrollDeltaBetweenPasses$updateScrollDeltaForApproach$2$1", f = "LazyLayoutScrollDeltaBetweenPasses.kt", l = {R.styleable.AppCompatTheme_listPreferredItemHeight}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f85484a;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return C3668m1.this.new a(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.f85484a;
            if (i11 == 0) {
                v.b(obj);
                AnimationState animationState = C3668m1.this._scrollDeltaBetweenPasses;
                Float fC = kotlin.coroutines.jvm.internal.b.c(0.0f);
                m1 m1VarJ = l.j(0.0f, 400.0f, kotlin.coroutines.jvm.internal.b.c(0.5f), 1, null);
                this.f85484a = 1;
                if (a2.y(animationState, fC, m1VarJ, true, null, this, 8, null) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            return j0.f45804a;
        }
    }

    public C3668m1() {
        u2<Float, o> u2VarL = o3.L(kotlin.jvm.internal.l.f45120a);
        Float fValueOf = Float.valueOf(0.0f);
        this._scrollDeltaBetweenPasses = n.d(u2VarL, fValueOf, fValueOf, 0L, 0L, false, 56, null);
    }

    public final float b() {
        return this._scrollDeltaBetweenPasses.getValue().floatValue();
    }

    public final boolean c() {
        return !(this._scrollDeltaBetweenPasses.getValue().floatValue() == 0.0f);
    }

    public final void d() {
        b2 b2Var = this.job;
        if (b2Var != null) {
            b2.a.a(b2Var, null, 1, null);
        }
        this._scrollDeltaBetweenPasses = new AnimationState<>(o3.L(kotlin.jvm.internal.l.f45120a), Float.valueOf(0.0f), null, 0L, 0L, false, 60, null);
    }

    public final void e(float delta, e density, o0 coroutineScope) {
        if (delta <= density.O1(C3672n1.f85486a)) {
            return;
        }
        g.Companion companion = g.INSTANCE;
        g gVarD = companion.d();
        z30.l<Object, j0> lVarG = gVarD != null ? gVarD.g() : null;
        g gVarE = companion.e(gVarD);
        try {
            float fFloatValue = this._scrollDeltaBetweenPasses.getValue().floatValue();
            b2 b2Var = this.job;
            if (b2Var != null) {
                b2.a.a(b2Var, null, 1, null);
            }
            if (this._scrollDeltaBetweenPasses.getIsRunning()) {
                this._scrollDeltaBetweenPasses = n.g(this._scrollDeltaBetweenPasses, fFloatValue - delta, 0.0f, 0L, 0L, false, 30, null);
            } else {
                this._scrollDeltaBetweenPasses = new AnimationState<>(o3.L(kotlin.jvm.internal.l.f45120a), Float.valueOf(-delta), null, 0L, 0L, false, 60, null);
            }
            this.job = k.d(coroutineScope, null, null, new a(null), 3, null);
            j0 j0Var = j0.f45804a;
            companion.l(gVarD, gVarE, lVarG);
        } catch (Throwable th2) {
            companion.l(gVarD, gVarE, lVarG);
            throw th2;
        }
    }
}
