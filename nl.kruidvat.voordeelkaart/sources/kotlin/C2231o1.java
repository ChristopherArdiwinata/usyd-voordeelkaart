package kotlin;

import android.view.ViewConfiguration;
import androidx.compose.ui.platform.c1;
import com.adyen.threeds2.R;
import i2.a0;
import i2.c0;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l6.e;

/* JADX INFO: renamed from: h2.o1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SplineBasedFloatDecayAnimationSpec.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\u001a\u001b\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\"\u001a\u0010\b\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007¨\u0006\t"}, d2 = {"T", "Li2/a0;", "b", "(Lz3/q;I)Li2/a0;", "", "a", "F", "()F", "platformFlingScrollFriction", "animation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2231o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f33928a = ViewConfiguration.getScrollFriction();

    public static final float a() {
        return f33928a;
    }

    public static final <T> a0<T> b(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(904445851, i11, -1, "androidx.compose.animation.rememberSplineBasedDecay (SplineBasedFloatDecayAnimationSpec.android.kt:40)");
        }
        e eVar = (e) interfaceC3901q.Q(c1.h());
        boolean zC = interfaceC3901q.c(eVar.getDensity());
        Object objE = interfaceC3901q.E();
        if (zC || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = c0.d(new C2228n1(eVar));
            interfaceC3901q.w(objE);
        }
        a0<T> a0Var = (a0) objE;
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return a0Var;
    }
}
