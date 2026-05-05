package ab;

import androidx.work.impl.WorkDatabase;
import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import ra.o0;
import za.i0;

/* JADX INFO: compiled from: StatusRunnable.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a/\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\b\u0010\t\u001a;\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00028\u00000\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/work/impl/WorkDatabase;", "Lbb/b;", "executor", "", "name", "Lcom/google/common/util/concurrent/f;", "", "Lra/o0;", "c", "(Landroidx/work/impl/WorkDatabase;Lbb/b;Ljava/lang/String;)Lcom/google/common/util/concurrent/f;", "T", "Lkotlin/Function1;", "block", "e", "(Landroidx/work/impl/WorkDatabase;Lbb/b;Lz30/l;)Lcom/google/common/util/concurrent/f;", "work-runtime_release"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class x {
    public static final com.google.common.util.concurrent.f<List<o0>> c(WorkDatabase workDatabase, bb.b executor, final String name) {
        kotlin.jvm.internal.s.i(workDatabase, "<this>");
        kotlin.jvm.internal.s.i(executor, "executor");
        kotlin.jvm.internal.s.i(name, "name");
        return e(workDatabase, executor, new z30.l() { // from class: ab.v
            @Override // z30.l
            public final Object invoke(Object obj) {
                return x.d(name, (WorkDatabase) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List d(String str, WorkDatabase db2) {
        kotlin.jvm.internal.s.i(db2, "db");
        List<o0> listApply = i0.B.apply(db2.W().m(str));
        kotlin.jvm.internal.s.h(listApply, "apply(...)");
        return listApply;
    }

    private static final <T> com.google.common.util.concurrent.f<T> e(final WorkDatabase workDatabase, bb.b bVar, final z30.l<? super WorkDatabase, ? extends T> lVar) {
        bb.a aVarC = bVar.c();
        kotlin.jvm.internal.s.h(aVarC, "getSerialTaskExecutor(...)");
        return ra.u.f(aVarC, "loadStatusFuture", new z30.a() { // from class: ab.w
            @Override // z30.a
            public final Object invoke() {
                return x.f(lVar, workDatabase);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object f(z30.l lVar, WorkDatabase workDatabase) {
        return lVar.invoke(workDatabase);
    }
}
