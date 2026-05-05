package kotlin;

import com.adyen.threeds2.R;
import f2.h1;
import java.util.Set;
import kotlin.Metadata;
import l30.j0;
import n4.g;
import p30.h;
import z30.a;
import z30.p;

/* JADX INFO: renamed from: z3.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CompositionContext.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H ¢\u0006\u0004\b\t\u0010\nJ3\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H ¢\u0006\u0004\b\u000f\u0010\u0010J3\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH ¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u000eH ¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H ¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001c\u001a\u00020\u00072\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0010¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001eH\u0010¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001eH\u0010¢\u0006\u0004\b\"\u0010!J\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H ¢\u0006\u0004\b#\u0010\u0018J\u000f\u0010%\u001a\u00020$H\u0010¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0007H\u0010¢\u0006\u0004\b'\u0010\u0003J\u000f\u0010(\u001a\u00020\u0007H\u0010¢\u0006\u0004\b(\u0010\u0003J\u0017\u0010+\u001a\u00020\u00072\u0006\u0010*\u001a\u00020)H ¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00072\u0006\u0010*\u001a\u00020)H ¢\u0006\u0004\b-\u0010,J+\u00102\u001a\u00020\u00072\u0006\u0010*\u001a\u00020)2\u0006\u0010/\u001a\u00020.2\n\u00101\u001a\u0006\u0012\u0002\b\u000300H ¢\u0006\u0004\b2\u00103J\u0019\u00104\u001a\u0004\u0018\u00010.2\u0006\u0010*\u001a\u00020)H\u0010¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H ¢\u0006\u0004\b6\u0010\u0018J\u001d\u00109\u001a\u0002082\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b9\u0010:R\u0018\u0010?\u001a\u00060;j\u0002`<8 X \u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0014\u0010C\u001a\u00020@8 X \u0004¢\u0006\u0006\u001a\u0004\bA\u0010BR\u0014\u0010E\u001a\u00020@8 X \u0004¢\u0006\u0006\u001a\u0004\bD\u0010BR\u0014\u0010G\u001a\u00020@8 X \u0004¢\u0006\u0006\u001a\u0004\bF\u0010BR\u0014\u0010I\u001a\u00020@8 X \u0004¢\u0006\u0006\u001a\u0004\bH\u0010BR\u0016\u0010M\u001a\u0004\u0018\u00010J8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\bK\u0010LR\u0014\u0010Q\u001a\u00020N8&X¦\u0004¢\u0006\u0006\u001a\u0004\bO\u0010PR\u0016\u0010\u0005\u001a\u0004\u0018\u00010R8 X \u0004¢\u0006\u0006\u001a\u0004\bS\u0010T¨\u0006U"}, d2 = {"Lz3/e0;", "", "<init>", "()V", "Lz3/w0;", "composition", "Lkotlin/Function0;", "Ll30/j0;", "content", "a", "(Lz3/w0;Lz30/p;)V", "Lz3/n4;", "shouldPause", "Lf2/h1;", "Lz3/p3;", "b", "(Lz3/w0;Lz3/n4;Lz30/p;)Lf2/h1;", "invalidScopes", "r", "(Lz3/w0;Lz3/n4;Lf2/h1;)Lf2/h1;", "scope", "u", "(Lz3/p3;)V", "o", "(Lz3/w0;)V", "", "Ln4/g;", "table", "s", "(Ljava/util/Set;)V", "Lz3/q;", "composer", "t", "(Lz3/q;)V", "y", "z", "Lz3/e3;", "j", "()Lz3/e3;", "x", "d", "Lz3/e2;", "reference", "n", "(Lz3/e2;)V", "c", "Lz3/d2;", "data", "Lz3/d;", "applier", "p", "(Lz3/e2;Lz3/d2;Lz3/d;)V", "q", "(Lz3/e2;)Lz3/d2;", "v", "action", "Lz3/h;", "w", "(Lz30/a;)Lz3/h;", "", "Landroidx/compose/runtime/CompositeKeyHashCode;", "h", "()J", "compositeKeyHashCode", "", "f", "()Z", "collectingParameterInformation", "g", "collectingSourceInformation", "e", "collectingCallByInformation", "m", "stackTraceEnabled", "Lz3/q0;", "l", "()Lz3/q0;", "observerHolder", "Lp30/h;", "k", "()Lp30/h;", "effectCoroutineContext", "Lz3/d0;", "i", "()Lz3/d0;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class AbstractC3818e0 {
    public abstract void a(InterfaceC3944w0 composition, p<? super InterfaceC3901q, ? super Integer, j0> content);

    public abstract h1<C3898p3> b(InterfaceC3944w0 composition, InterfaceC3885n4 shouldPause, p<? super InterfaceC3901q, ? super Integer, j0> content);

    public abstract void c(C3820e2 reference);

    public abstract boolean e();

    public abstract boolean f();

    public abstract boolean g();

    public abstract long h();

    public abstract InterfaceC3811d0 i();

    public InterfaceC3821e3 j() {
        return C3825f0.f91503a;
    }

    /* JADX INFO: renamed from: k */
    public abstract h getEffectCoroutineContext();

    public C3902q0 l() {
        return null;
    }

    public abstract boolean m();

    public abstract void n(C3820e2 reference);

    public abstract void o(InterfaceC3944w0 composition);

    public abstract void p(C3820e2 reference, C3813d2 data, InterfaceC3810d<?> applier);

    public C3813d2 q(C3820e2 reference) {
        return null;
    }

    public abstract h1<C3898p3> r(InterfaceC3944w0 composition, InterfaceC3885n4 shouldPause, h1<C3898p3> invalidScopes);

    public abstract void u(C3898p3 scope);

    public abstract void v(InterfaceC3944w0 composition);

    public abstract InterfaceC3838h w(a<j0> action);

    public abstract void z(InterfaceC3944w0 composition);

    public void d() {
    }

    public void x() {
    }

    public void s(Set<g> table) {
    }

    public void t(InterfaceC3901q composer) {
    }

    public void y(InterfaceC3901q composer) {
    }
}
