package ab;

import androidx.core.util.Consumer;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import ra.t0;

/* JADX INFO: compiled from: WorkerExceptionUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u00020\u0005*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/core/util/Consumer;", "Lra/t0;", "info", "", "tag", "Ll30/j0;", "a", "(Landroidx/core/util/Consumer;Lra/t0;Ljava/lang/String;)V", "work-runtime_release"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f0 {
    public static final void a(Consumer<t0> consumer, t0 info, String tag) {
        kotlin.jvm.internal.s.i(consumer, "<this>");
        kotlin.jvm.internal.s.i(info, "info");
        kotlin.jvm.internal.s.i(tag, "tag");
        try {
            consumer.accept(info);
        } catch (Throwable th2) {
            ra.w.e().d(tag, "Exception handler threw an exception", th2);
        }
    }
}
