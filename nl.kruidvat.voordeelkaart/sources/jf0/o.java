package jf0;

import com.adyen.threeds2.R;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* JADX INFO: compiled from: ForwardingTimeout.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\u0002\u001a\u00020\u00018G@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001c\u0010\u0016\"\u0004\b\u001d\u0010\u0004¨\u0006\u001e"}, d2 = {"Ljf0/o;", "Ljf0/o0;", "delegate", "<init>", "(Ljf0/o0;)V", "j", "(Ljf0/o0;)Ljf0/o;", "", "timeout", "Ljava/util/concurrent/TimeUnit;", "unit", "g", "(JLjava/util/concurrent/TimeUnit;)Ljf0/o0;", "", "e", "()Z", "c", "()J", "deadlineNanoTime", "d", "(J)Ljf0/o0;", "b", "()Ljf0/o0;", "a", "Ll30/j0;", "f", "()V", "Ljf0/o0;", "i", "setDelegate", "okio"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class o extends o0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private o0 delegate;

    public o(o0 delegate) {
        kotlin.jvm.internal.s.i(delegate, "delegate");
        this.delegate = delegate;
    }

    @Override // jf0.o0
    public o0 a() {
        return this.delegate.a();
    }

    @Override // jf0.o0
    public o0 b() {
        return this.delegate.b();
    }

    @Override // jf0.o0
    public long c() {
        return this.delegate.c();
    }

    @Override // jf0.o0
    public o0 d(long deadlineNanoTime) {
        return this.delegate.d(deadlineNanoTime);
    }

    @Override // jf0.o0
    /* JADX INFO: renamed from: e */
    public boolean getHasDeadline() {
        return this.delegate.getHasDeadline();
    }

    @Override // jf0.o0
    public void f() throws IOException {
        this.delegate.f();
    }

    @Override // jf0.o0
    public o0 g(long timeout, TimeUnit unit) {
        kotlin.jvm.internal.s.i(unit, "unit");
        return this.delegate.g(timeout, unit);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final o0 getDelegate() {
        return this.delegate;
    }

    public final o j(o0 delegate) {
        kotlin.jvm.internal.s.i(delegate, "delegate");
        this.delegate = delegate;
        return this;
    }
}
