package i2;

import com.adyen.threeds2.R;
import i2.x0;
import kotlin.Metadata;

/* JADX INFO: compiled from: AnimationSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000|\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\u001a;\u0010\u0005\u001a\u0004\u0018\u00018\u0001\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a9\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a;\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00018\u0000H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a5\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a\"\u0004\b\u0000\u0010\u00002\u0018\u0010\u0019\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0017\u0012\u0004\u0012\u00020\u00180\u0016H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a=\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000#\"\u0004\b\u0000\u0010\u00002\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b$\u0010%\u001a%\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000&\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\t\u001a\u00020\u0007H\u0007¢\u0006\u0004\b'\u0010(\u001a1\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000)\"\u0004\b\u0000\u0010\u00002\f\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000)2\u0006\u0010,\u001a\u00020+H\u0001¢\u0006\u0004\b-\u0010.¨\u0006/"}, d2 = {"T", "Li2/s;", "V", "Li2/u2;", "data", "b", "(Li2/u2;Ljava/lang/Object;)Li2/s;", "", "durationMillis", "delayMillis", "Li2/e0;", "easing", "Li2/t2;", "k", "(IILi2/e0;)Li2/t2;", "", "dampingRatio", "stiffness", "visibilityThreshold", "Li2/m1;", "i", "(FFLjava/lang/Object;)Li2/m1;", "Lkotlin/Function1;", "Li2/x0$b;", "Ll30/j0;", "init", "Li2/x0;", "f", "(Lz30/l;)Li2/x0;", "Li2/d0;", "animation", "Li2/e1;", "repeatMode", "Li2/p1;", "initialStartOffset", "Li2/o0;", "d", "(Li2/d0;Li2/e1;J)Li2/o0;", "Li2/j1;", "g", "(I)Li2/j1;", "Li2/k;", "animationSpec", "", "startDelayNanos", "c", "(Li2/k;J)Li2/k;", "animation-core"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l {
    /* JADX INFO: Access modifiers changed from: private */
    public static final <T, V extends s> V b(u2<T, V> u2Var, T t11) {
        if (t11 == null) {
            return null;
        }
        return u2Var.a().invoke(t11);
    }

    public static final <T> k<T> c(k<T> kVar, long j11) {
        return new n1(kVar, j11);
    }

    public static final <T> o0<T> d(d0<T> d0Var, e1 e1Var, long j11) {
        return new o0<>(d0Var, e1Var, j11, null);
    }

    public static /* synthetic */ o0 e(d0 d0Var, e1 e1Var, long j11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            e1Var = e1.Restart;
        }
        if ((i11 & 4) != 0) {
            j11 = p1.c(0, 0, 2, null);
        }
        return d(d0Var, e1Var, j11);
    }

    public static final <T> x0<T> f(z30.l<? super x0.b<T>, l30.j0> lVar) {
        x0.b bVar = new x0.b();
        lVar.invoke(bVar);
        return new x0<>(bVar);
    }

    public static final <T> j1<T> g(int i11) {
        return new j1<>(i11);
    }

    public static /* synthetic */ j1 h(int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 0;
        }
        return g(i11);
    }

    public static final <T> m1<T> i(float f11, float f12, T t11) {
        return new m1<>(f11, f12, t11);
    }

    public static /* synthetic */ m1 j(float f11, float f12, Object obj, int i11, Object obj2) {
        if ((i11 & 1) != 0) {
            f11 = 1.0f;
        }
        if ((i11 & 2) != 0) {
            f12 = 1500.0f;
        }
        if ((i11 & 4) != 0) {
            obj = null;
        }
        return i(f11, f12, obj);
    }

    public static final <T> t2<T> k(int i11, int i12, e0 e0Var) {
        return new t2<>(i11, i12, e0Var);
    }

    public static /* synthetic */ t2 l(int i11, int i12, e0 e0Var, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = 300;
        }
        if ((i13 & 2) != 0) {
            i12 = 0;
        }
        if ((i13 & 4) != 0) {
            e0Var = g0.d();
        }
        return k(i11, i12, e0Var);
    }
}
