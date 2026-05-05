package f70;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: CompletableDeferred.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\r8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lf70/y;", "T", "Lf70/g2;", "Lf70/x;", "Lf70/b2;", "parent", "<init>", "(Lf70/b2;)V", "E", "()Ljava/lang/Object;", "a0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "value", "", "v0", "(Ljava/lang/Object;)Z", "", "exception", "g", "(Ljava/lang/Throwable;)Z", "W", "()Z", "onCancelComplete", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class y<T> extends g2 implements x<T> {
    public y(b2 b2Var) {
        super(true);
        k0(b2Var);
    }

    @Override // f70.v0
    public T E() {
        return (T) R();
    }

    @Override // f70.g2
    public boolean W() {
        return true;
    }

    @Override // f70.v0
    public Object a0(Continuation<? super T> continuation) throws Throwable {
        Object objR = r(continuation);
        q30.b.f();
        return objR;
    }

    @Override // f70.x
    public boolean g(Throwable exception) {
        return u0(new c0(exception, false, 2, null));
    }

    @Override // f70.x
    public boolean v0(T value) {
        return u0(value);
    }
}
