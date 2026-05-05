package ab;

import androidx.work.impl.WorkDatabase;
import com.adyen.threeds2.R;
import java.util.concurrent.Callable;
import kotlin.Metadata;

/* JADX INFO: compiled from: IdGenerator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lab/k;", "", "Landroidx/work/impl/WorkDatabase;", "workDatabase", "<init>", "(Landroidx/work/impl/WorkDatabase;)V", "", "minInclusive", "maxInclusive", "b", "(II)I", "a", "Landroidx/work/impl/WorkDatabase;", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final WorkDatabase workDatabase;

    public k(WorkDatabase workDatabase) {
        kotlin.jvm.internal.s.i(workDatabase, "workDatabase");
        this.workDatabase = workDatabase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer c(k kVar, int i11, int i12) {
        int iD = l.d(kVar.workDatabase, "next_job_scheduler_id");
        if (i11 > iD || iD > i12) {
            l.e(kVar.workDatabase, "next_job_scheduler_id", i11 + 1);
        } else {
            i11 = iD;
        }
        return Integer.valueOf(i11);
    }

    public final int b(final int minInclusive, final int maxInclusive) {
        Object objN = this.workDatabase.N(new Callable() { // from class: ab.j
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return k.c(this.f1344a, minInclusive, maxInclusive);
            }
        });
        kotlin.jvm.internal.s.h(objN, "runInTransaction(...)");
        return ((Number) objN).intValue();
    }
}
