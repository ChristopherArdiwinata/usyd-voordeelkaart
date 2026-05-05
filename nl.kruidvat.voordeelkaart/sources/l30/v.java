package l30;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import l30.u;

/* JADX INFO: compiled from: Result.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u0006*\u0006\u0012\u0002\b\u00030\u0005H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"", "exception", "", "a", "(Ljava/lang/Throwable;)Ljava/lang/Object;", "Ll30/u;", "Ll30/j0;", "b", "(Ljava/lang/Object;)V", "kotlin-stdlib"}, k = 2, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class v {
    public static final Object a(Throwable exception) {
        kotlin.jvm.internal.s.i(exception, "exception");
        return new u.Failure(exception);
    }

    public static final void b(Object obj) {
        if (obj instanceof u.Failure) {
            throw ((u.Failure) obj).exception;
        }
    }
}
