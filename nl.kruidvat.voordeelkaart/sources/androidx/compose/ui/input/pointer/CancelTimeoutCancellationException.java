package androidx.compose.ui.input.pointer;

import androidx.compose.ui.internal.PlatformOptimizedCancellationException;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: SuspendingPointerInputFilter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/input/pointer/CancelTimeoutCancellationException;", "Landroidx/compose/ui/internal/PlatformOptimizedCancellationException;", "<init>", "()V", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class CancelTimeoutCancellationException extends PlatformOptimizedCancellationException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CancelTimeoutCancellationException f4403a = new CancelTimeoutCancellationException();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f4404b = 8;

    private CancelTimeoutCancellationException() {
        super(null, 1, null);
    }
}
