package tb;

import app.cash.paykit.core.utils.ThreadPurpose;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: SingleThreadManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b`\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Ltb/c;", "", "Lapp/cash/paykit/core/utils/ThreadPurpose;", "purpose", "Ljava/lang/Runnable;", "runnable", "Ljava/lang/Thread;", "c", "(Lapp/cash/paykit/core/utils/ThreadPurpose;Ljava/lang/Runnable;)Ljava/lang/Thread;", "Ll30/j0;", "a", "(Lapp/cash/paykit/core/utils/ThreadPurpose;)V", "b", "()V", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface c {
    void a(ThreadPurpose purpose);

    void b();

    Thread c(ThreadPurpose purpose, Runnable runnable);
}
