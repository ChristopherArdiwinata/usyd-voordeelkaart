package lh;

import com.adyen.threeds2.R;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: TaskExtensions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Llh/a;", "Ljava/util/concurrent/Executor;", "<init>", "()V", "Ljava/lang/Runnable;", "runnable", "Ll30/j0;", "execute", "(Ljava/lang/Runnable;)V", "googlepay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class a implements Executor {
    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        s.i(runnable, "runnable");
        runnable.run();
    }
}
