package kotlin;

import com.adyen.threeds2.R;
import k70.a0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.internal.ChildCancelledException;
import p30.h;

/* JADX INFO: renamed from: j70.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FlowCoroutine.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lj70/l;", "T", "Lk70/a0;", "Lp30/h;", "context", "Lkotlin/coroutines/Continuation;", "uCont", "<init>", "(Lp30/h;Lkotlin/coroutines/Continuation;)V", "", "cause", "", "K", "(Ljava/lang/Throwable;)Z", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C2356l<T> extends a0<T> {
    public C2356l(h hVar, Continuation<? super T> continuation) {
        super(hVar, continuation);
    }

    @Override // f70.g2
    public boolean K(Throwable cause) {
        if (cause instanceof ChildCancelledException) {
            return true;
        }
        return x(cause);
    }
}
