package i2;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: AnimationState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u001am\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00028\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00018\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f\u001a[\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u0003*\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u00032\b\b\u0002\u0010\u0004\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011\u001aI\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u00032\u0006\u0010\u0012\u001a\u00020\r2\b\b\u0002\u0010\u0013\u001a\u00020\r2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015\u001ak\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00012\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00162\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00028\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u0019\u001a5\u0010\u001a\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00162\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"T", "Li2/s;", "V", "Li2/m;", "value", "velocityVector", "", "lastFrameTimeNanos", "finishedTimeNanos", "", "isRunning", "f", "(Li2/m;Ljava/lang/Object;Li2/s;JJZ)Li2/m;", "", "Li2/o;", "velocity", "e", "(Li2/m;FFJJZ)Li2/m;", "initialValue", "initialVelocity", "a", "(FFJJZ)Li2/m;", "Li2/u2;", "typeConverter", "b", "(Li2/u2;Ljava/lang/Object;Ljava/lang/Object;JJZ)Li2/m;", "i", "(Li2/u2;Ljava/lang/Object;)Li2/s;", "animation-core"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n {
    public static final AnimationState<Float, o> a(float f11, float f12, long j11, long j12, boolean z11) {
        return new AnimationState<>(o3.L(kotlin.jvm.internal.l.f45120a), Float.valueOf(f11), t.a(f12), j11, j12, z11);
    }

    public static final <T, V extends s> AnimationState<T, V> b(u2<T, V> u2Var, T t11, T t12, long j11, long j12, boolean z11) {
        return new AnimationState<>(u2Var, t11, u2Var.a().invoke(t12), j11, j12, z11);
    }

    public static /* synthetic */ AnimationState c(float f11, float f12, long j11, long j12, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            f12 = 0.0f;
        }
        if ((i11 & 4) != 0) {
            j11 = Long.MIN_VALUE;
        }
        if ((i11 & 8) != 0) {
            j12 = Long.MIN_VALUE;
        }
        if ((i11 & 16) != 0) {
            z11 = false;
        }
        return a(f11, f12, j11, j12, z11);
    }

    public static /* synthetic */ AnimationState d(u2 u2Var, Object obj, Object obj2, long j11, long j12, boolean z11, int i11, Object obj3) {
        if ((i11 & 8) != 0) {
            j11 = Long.MIN_VALUE;
        }
        if ((i11 & 16) != 0) {
            j12 = Long.MIN_VALUE;
        }
        if ((i11 & 32) != 0) {
            z11 = false;
        }
        return b(u2Var, obj, obj2, j11, j12, z11);
    }

    public static final AnimationState<Float, o> e(AnimationState<Float, o> mVar, float f11, float f12, long j11, long j12, boolean z11) {
        return new AnimationState<>(mVar.d(), Float.valueOf(f11), t.a(f12), j11, j12, z11);
    }

    public static final <T, V extends s> AnimationState<T, V> f(AnimationState<T, V> mVar, T t11, V v11, long j11, long j12, boolean z11) {
        return new AnimationState<>(mVar.d(), t11, v11, j11, j12, z11);
    }

    public static /* synthetic */ AnimationState g(AnimationState mVar, float f11, float f12, long j11, long j12, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = ((Number) mVar.getValue()).floatValue();
        }
        if ((i11 & 2) != 0) {
            f12 = ((o) mVar.j()).getValue();
        }
        if ((i11 & 4) != 0) {
            j11 = mVar.getLastFrameTimeNanos();
        }
        if ((i11 & 8) != 0) {
            j12 = mVar.getFinishedTimeNanos();
        }
        if ((i11 & 16) != 0) {
            z11 = mVar.getIsRunning();
        }
        boolean z12 = z11;
        long j13 = j12;
        return e(mVar, f11, f12, j11, j13, z12);
    }

    public static /* synthetic */ AnimationState h(AnimationState mVar, Object obj, s sVar, long j11, long j12, boolean z11, int i11, Object obj2) {
        if ((i11 & 1) != 0) {
            obj = mVar.getValue();
        }
        if ((i11 & 2) != 0) {
            sVar = t.e(mVar.j());
        }
        if ((i11 & 4) != 0) {
            j11 = mVar.getLastFrameTimeNanos();
        }
        if ((i11 & 8) != 0) {
            j12 = mVar.getFinishedTimeNanos();
        }
        if ((i11 & 16) != 0) {
            z11 = mVar.getIsRunning();
        }
        boolean z12 = z11;
        long j13 = j12;
        return f(mVar, obj, sVar, j11, j13, z12);
    }

    public static final <T, V extends s> V i(u2<T, V> u2Var, T t11) {
        V vInvoke = u2Var.a().invoke(t11);
        vInvoke.d();
        return vInvoke;
    }
}
