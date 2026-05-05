package sa;

import androidx.work.WorkerParameters;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: WorkLauncher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u0006J\u001f\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, d2 = {"Lsa/a1;", "", "Lsa/x;", "workSpecId", "Ll30/j0;", "d", "(Lsa/x;)V", "Landroidx/work/WorkerParameters$a;", "runtimeExtras", "a", "(Lsa/x;Landroidx/work/WorkerParameters$a;)V", "c", "", "reason", "e", "(Lsa/x;I)V", "b", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface a1 {
    void a(x workSpecId, WorkerParameters.a runtimeExtras);

    default void b(x workSpecId, int reason) {
        kotlin.jvm.internal.s.i(workSpecId, "workSpecId");
        e(workSpecId, reason);
    }

    default void c(x workSpecId) {
        kotlin.jvm.internal.s.i(workSpecId, "workSpecId");
        e(workSpecId, -512);
    }

    default void d(x workSpecId) {
        kotlin.jvm.internal.s.i(workSpecId, "workSpecId");
        a(workSpecId, null);
    }

    void e(x workSpecId, int reason);
}
