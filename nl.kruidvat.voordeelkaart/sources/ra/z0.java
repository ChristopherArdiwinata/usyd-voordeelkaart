package ra;

import androidx.concurrent.futures.c;
import com.adyen.threeds2.R;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;

/* JADX INFO: compiled from: Worker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a-\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"T", "Ljava/util/concurrent/Executor;", "Lkotlin/Function0;", "block", "Lcom/google/common/util/concurrent/f;", "e", "(Ljava/util/concurrent/Executor;Lz30/a;)Lcom/google/common/util/concurrent/f;", "work-runtime_release"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class z0 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> com.google.common.util.concurrent.f<T> e(final Executor executor, final z30.a<? extends T> aVar) {
        com.google.common.util.concurrent.f<T> fVarA = androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: ra.w0
            @Override // androidx.concurrent.futures.c.InterfaceC0062c
            public final Object a(c.a aVar2) {
                return z0.f(executor, aVar, aVar2);
            }
        });
        kotlin.jvm.internal.s.h(fVarA, "getFuture(...)");
        return fVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 f(Executor executor, final z30.a aVar, final c.a it) {
        kotlin.jvm.internal.s.i(it, "it");
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        it.a(new Runnable() { // from class: ra.x0
            @Override // java.lang.Runnable
            public final void run() {
                z0.g(atomicBoolean);
            }
        }, h.INSTANCE);
        executor.execute(new Runnable() { // from class: ra.y0
            @Override // java.lang.Runnable
            public final void run() {
                z0.h(atomicBoolean, it, aVar);
            }
        });
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(AtomicBoolean atomicBoolean) {
        atomicBoolean.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(AtomicBoolean atomicBoolean, c.a aVar, z30.a aVar2) {
        if (atomicBoolean.get()) {
            return;
        }
        try {
            aVar.c(aVar2.invoke());
        } catch (Throwable th2) {
            aVar.f(th2);
        }
    }
}
