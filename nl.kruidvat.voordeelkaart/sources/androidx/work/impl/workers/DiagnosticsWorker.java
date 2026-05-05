package androidx.work.impl.workers;

import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.c;
import androidx.work.impl.WorkDatabase;
import cb.b;
import com.adyen.threeds2.R;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import ra.w;
import sa.e1;
import za.i0;
import za.j0;
import za.p;
import za.r1;
import za.y;

/* JADX INFO: compiled from: DiagnosticsWorker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/work/impl/workers/DiagnosticsWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "parameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/c$a;", "r", "()Landroidx/work/c$a;", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class DiagnosticsWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsWorker(Context context, WorkerParameters parameters) {
        super(context, parameters);
        s.i(context, "context");
        s.i(parameters, "parameters");
    }

    @Override // androidx.work.Worker
    public c.a r() {
        e1 e1VarP = e1.p(b());
        s.h(e1VarP, "getInstance(...)");
        WorkDatabase workDatabaseU = e1VarP.u();
        s.h(workDatabaseU, "getWorkDatabase(...)");
        j0 j0VarW = workDatabaseU.W();
        y yVarU = workDatabaseU.U();
        r1 r1VarX = workDatabaseU.X();
        p pVarT = workDatabaseU.T();
        List<i0> listC = j0VarW.c(e1VarP.n().getClock().a() - TimeUnit.DAYS.toMillis(1L));
        List<i0> listW = j0VarW.w();
        List<i0> listN = j0VarW.n(200);
        if (!listC.isEmpty()) {
            w.e().f(b.f12595a, "Recently completed work:\n\n");
            w.e().f(b.f12595a, b.d(yVarU, r1VarX, pVarT, listC));
        }
        if (!listW.isEmpty()) {
            w.e().f(b.f12595a, "Running work:\n\n");
            w.e().f(b.f12595a, b.d(yVarU, r1VarX, pVarT, listW));
        }
        if (!listN.isEmpty()) {
            w.e().f(b.f12595a, "Enqueued work:\n\n");
            w.e().f(b.f12595a, b.d(yVarU, r1VarX, pVarT, listN));
        }
        c.a aVarC = c.a.c();
        s.h(aVarC, "success(...)");
        return aVarC;
    }
}
