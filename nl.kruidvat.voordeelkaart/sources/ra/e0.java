package ra;

import androidx.concurrent.futures.c;
import com.adyen.threeds2.R;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import ra.a0;

/* JADX INFO: compiled from: Operation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a5\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lra/l0;", "tracer", "", "label", "Ljava/util/concurrent/Executor;", "executor", "Lkotlin/Function0;", "Ll30/j0;", "block", "Lra/a0;", "c", "(Lra/l0;Ljava/lang/String;Ljava/util/concurrent/Executor;Lz30/a;)Lra/a0;", "work-runtime_release"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e0 {
    public static final a0 c(final l0 tracer, final String label, final Executor executor, final z30.a<l30.j0> block) {
        kotlin.jvm.internal.s.i(tracer, "tracer");
        kotlin.jvm.internal.s.i(label, "label");
        kotlin.jvm.internal.s.i(executor, "executor");
        kotlin.jvm.internal.s.i(block, "block");
        final androidx.view.k0 k0Var = new androidx.view.k0(a0.f64854b);
        com.google.common.util.concurrent.f fVarA = androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: ra.c0
            @Override // androidx.concurrent.futures.c.InterfaceC0062c
            public final Object a(c.a aVar) {
                return e0.d(executor, tracer, label, block, k0Var, aVar);
            }
        });
        kotlin.jvm.internal.s.h(fVarA, "getFuture(...)");
        return new b0(k0Var, fVarA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 d(Executor executor, final l0 l0Var, final String str, final z30.a aVar, final androidx.view.k0 k0Var, final c.a completer) {
        kotlin.jvm.internal.s.i(completer, "completer");
        executor.execute(new Runnable() { // from class: ra.d0
            @Override // java.lang.Runnable
            public final void run() {
                e0.e(l0Var, str, aVar, k0Var, completer);
            }
        });
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(l0 l0Var, String str, z30.a aVar, androidx.view.k0 k0Var, c.a aVar2) {
        boolean zIsEnabled = l0Var.isEnabled();
        if (zIsEnabled) {
            try {
                l0Var.a(str);
            } finally {
                if (zIsEnabled) {
                    l0Var.d();
                }
            }
        }
        try {
            aVar.invoke();
            a0.b.c cVar = a0.f64853a;
            k0Var.l(cVar);
            aVar2.c(cVar);
        } catch (Throwable th2) {
            k0Var.l(new a0.b.a(th2));
            aVar2.f(th2);
        }
        l30.j0 j0Var = l30.j0.f45804a;
    }
}
