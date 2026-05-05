package f70;

import com.adyen.threeds2.R;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: NonCancellable.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0097@¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\r\u001a\u00060\u000bj\u0002`\fH\u0017¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0014\u001a\u00020\u00132\u0018\u0010\u0012\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\b0\u000fj\u0002`\u0011H\u0017¢\u0006\u0004\b\u0014\u0010\u0015J9\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0018\u0010\u0012\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\b0\u000fj\u0002`\u0011H\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\b2\u000e\u0010\u001a\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\fH\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0017¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$R\u001a\u0010'\u001a\u00020\u00058VX\u0097\u0004¢\u0006\f\u0012\u0004\b&\u0010\u0004\u001a\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\u00020\u00058VX\u0097\u0004¢\u0006\f\u0012\u0004\b)\u0010\u0004\u001a\u0004\b(\u0010\u0007¨\u0006*"}, d2 = {"Lf70/m2;", "Lp30/a;", "Lf70/b2;", "<init>", "()V", "", "start", "()Z", "Ll30/j0;", "X0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", m20.a.f49005b, "()Ljava/util/concurrent/CancellationException;", "Lkotlin/Function1;", "", "Lkotlinx/coroutines/CompletionHandler;", "handler", "Lf70/g1;", "W0", "(Lz30/l;)Lf70/g1;", "onCancelling", "invokeImmediately", "h0", "(ZZLz30/l;)Lf70/g1;", "cause", "k", "(Ljava/util/concurrent/CancellationException;)V", "Lf70/w;", "child", "Lf70/u;", "T0", "(Lf70/w;)Lf70/u;", "", "toString", "()Ljava/lang/String;", "e", "isActive$annotations", "isActive", "isCancelled", "isCancelled$annotations", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m2 extends p30.a implements b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m2 f27541a = new m2();

    private m2() {
        super(b2.INSTANCE);
    }

    @Override // f70.b2
    @l30.e
    public CancellationException S() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // f70.b2
    @l30.e
    public u T0(w child) {
        return n2.f27544a;
    }

    @Override // f70.b2
    @l30.e
    public g1 W0(z30.l<? super Throwable, l30.j0> handler) {
        return n2.f27544a;
    }

    @Override // f70.b2
    @l30.e
    public Object X0(Continuation<? super l30.j0> continuation) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // f70.b2
    public boolean e() {
        return true;
    }

    @Override // f70.b2
    @l30.e
    public g1 h0(boolean onCancelling, boolean invokeImmediately, z30.l<? super Throwable, l30.j0> handler) {
        return n2.f27544a;
    }

    @Override // f70.b2
    public boolean isCancelled() {
        return false;
    }

    @Override // f70.b2
    @l30.e
    public boolean start() {
        return false;
    }

    public String toString() {
        return "NonCancellable";
    }

    @Override // f70.b2
    @l30.e
    public void k(CancellationException cause) {
    }
}
