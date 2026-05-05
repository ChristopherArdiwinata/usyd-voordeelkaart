package yb;

import com.adyen.threeds2.R;
import f70.k0;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: DeferredDispatch.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\b\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lyb/f;", "Lyb/i;", "Lp30/h;", "context", "<init>", "(Lp30/h;)V", "old", "new", "a", "(Lp30/h;Lp30/h;)Lyb/i;", "coil-compose-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class f extends ForwardingCoroutineContext {
    public f(p30.h hVar) {
        super(hVar);
    }

    @Override // yb.ForwardingCoroutineContext
    public ForwardingCoroutineContext a(p30.h old, p30.h hVar) {
        k0 k0VarE = o.e(old);
        k0 k0VarE2 = o.e(hVar);
        if ((k0VarE instanceof DeferredDispatchCoroutineDispatcher) && !s.e(k0VarE, k0VarE2)) {
            ((DeferredDispatchCoroutineDispatcher) k0VarE).Z1(false);
        }
        return new f(hVar);
    }
}
