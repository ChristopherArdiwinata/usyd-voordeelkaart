package i2;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: AnimationVectors.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a-\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001d\u0010\u0013\u001a\u00028\u0000\"\b\b\u0000\u0010\u0012*\u00020\u0011*\u00028\u0000H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001d\u0010\u0015\u001a\u00028\u0000\"\b\b\u0000\u0010\u0012*\u00020\u0011*\u00028\u0000H\u0000¢\u0006\u0004\b\u0015\u0010\u0014\u001a%\u0010\u0018\u001a\u00020\u0017\"\b\b\u0000\u0010\u0012*\u00020\u0011*\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"", "v1", "Li2/o;", "a", "(F)Li2/o;", "v2", "Li2/p;", "b", "(FF)Li2/p;", "v3", "Li2/q;", "c", "(FFF)Li2/q;", "v4", "Li2/r;", "d", "(FFFF)Li2/r;", "Li2/s;", "T", "g", "(Li2/s;)Li2/s;", "e", "source", "Ll30/j0;", "f", "(Li2/s;Li2/s;)V", "animation-core"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class t {
    public static final o a(float f11) {
        return new o(f11);
    }

    public static final p b(float f11, float f12) {
        return new p(f11, f12);
    }

    public static final q c(float f11, float f12, float f13) {
        return new q(f11, f12, f13);
    }

    public static final r d(float f11, float f12, float f13, float f14) {
        return new r(f11, f12, f13, f14);
    }

    public static final <T extends s> T e(T t11) {
        T t12 = (T) g(t11);
        int size = t12.getSize();
        for (int i11 = 0; i11 < size; i11++) {
            t12.e(i11, t11.a(i11));
        }
        return t12;
    }

    public static final <T extends s> void f(T t11, T t12) {
        int size = t11.getSize();
        for (int i11 = 0; i11 < size; i11++) {
            t11.e(i11, t12.a(i11));
        }
    }

    public static final <T extends s> T g(T t11) {
        T t12 = (T) t11.c();
        kotlin.jvm.internal.s.g(t12, "null cannot be cast to non-null type T of androidx.compose.animation.core.AnimationVectorsKt.newInstance");
        return t12;
    }
}
