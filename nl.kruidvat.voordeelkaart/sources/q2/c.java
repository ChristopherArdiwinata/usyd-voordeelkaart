package q2;

import com.adyen.threeds2.R;
import i2.a0;
import kotlin.InterfaceC2541f2;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;

/* JADX INFO: compiled from: SnapFlingBehavior.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JH\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r0\fH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lq2/c;", "Lq2/b;", "", "Li2/o;", "Li2/a0;", "decayAnimationSpec", "<init>", "(Li2/a0;)V", "Lp2/f2;", "scope", "offset", "velocity", "Lkotlin/Function1;", "Ll30/j0;", "onAnimationStep", "Lq2/a;", "b", "(Lp2/f2;FFLz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Li2/a0;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class c implements b<Float, i2.o> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final a0<Float> decayAnimationSpec;

    public c(a0<Float> a0Var) {
        this.decayAnimationSpec = a0Var;
    }

    @Override // q2.b
    public /* bridge */ /* synthetic */ Object a(InterfaceC2541f2 interfaceC2541f2, Float f11, Float f12, z30.l<? super Float, j0> lVar, Continuation continuation) {
        return b(interfaceC2541f2, f11.floatValue(), f12.floatValue(), lVar, continuation);
    }

    public Object b(InterfaceC2541f2 interfaceC2541f2, float f11, float f12, z30.l<? super Float, j0> lVar, Continuation<? super a<Float, i2.o>> continuation) {
        Object objF = m.f(interfaceC2541f2, f11, i2.n.c(0.0f, f12, 0L, 0L, false, 28, null), this.decayAnimationSpec, lVar, continuation);
        return objF == q30.b.f() ? objF : (a) objF;
    }
}
