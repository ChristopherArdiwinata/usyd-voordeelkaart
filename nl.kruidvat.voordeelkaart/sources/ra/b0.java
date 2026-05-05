package ra;

import androidx.view.AbstractC1396f0;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import ra.a0;

/* JADX INFO: compiled from: Operation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lra/b0;", "Lra/a0;", "Landroidx/lifecycle/f0;", "Lra/a0$b;", "state", "Lcom/google/common/util/concurrent/f;", "Lra/a0$b$c;", "future", "<init>", "(Landroidx/lifecycle/f0;Lcom/google/common/util/concurrent/f;)V", "a", "()Lcom/google/common/util/concurrent/f;", "c", "Landroidx/lifecycle/f0;", "d", "Lcom/google/common/util/concurrent/f;", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class b0 implements a0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final AbstractC1396f0<a0.b> state;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final com.google.common.util.concurrent.f<a0.b.c> future;

    public b0(AbstractC1396f0<a0.b> state, com.google.common.util.concurrent.f<a0.b.c> future) {
        kotlin.jvm.internal.s.i(state, "state");
        kotlin.jvm.internal.s.i(future, "future");
        this.state = state;
        this.future = future;
    }

    @Override // ra.a0
    public com.google.common.util.concurrent.f<a0.b.c> a() {
        return this.future;
    }
}
