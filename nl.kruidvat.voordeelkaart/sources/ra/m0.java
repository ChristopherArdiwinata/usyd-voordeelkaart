package ra;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: Tracer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a3\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\b"}, d2 = {"T", "Lra/l0;", "", "label", "Lkotlin/Function0;", "block", "a", "(Lra/l0;Ljava/lang/String;Lz30/a;)Ljava/lang/Object;", "work-runtime_release"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m0 {
    public static final <T> T a(l0 l0Var, String label, z30.a<? extends T> block) {
        kotlin.jvm.internal.s.i(l0Var, "<this>");
        kotlin.jvm.internal.s.i(label, "label");
        kotlin.jvm.internal.s.i(block, "block");
        boolean zIsEnabled = l0Var.isEnabled();
        if (zIsEnabled) {
            try {
                l0Var.a(label);
            } catch (Throwable th2) {
                kotlin.jvm.internal.q.b(1);
                if (zIsEnabled) {
                    l0Var.d();
                }
                kotlin.jvm.internal.q.a(1);
                throw th2;
            }
        }
        T tInvoke = block.invoke();
        kotlin.jvm.internal.q.b(1);
        if (zIsEnabled) {
            l0Var.d();
        }
        kotlin.jvm.internal.q.a(1);
        return tInvoke;
    }
}
