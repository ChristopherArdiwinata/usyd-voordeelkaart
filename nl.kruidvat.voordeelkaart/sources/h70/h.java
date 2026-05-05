package h70;

import com.adyen.threeds2.R;
import f70.g2;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.JobCancellationException;
import l30.j0;

/* JADX INFO: compiled from: ChannelCoroutine.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00028\u00000\u0004B-\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\u00032\u000e\u0010\u000f\u001a\n\u0018\u00010\rj\u0004\u0018\u0001`\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00028\u0000H\u0096A¢\u0006\u0004\b\u0016\u0010\u0017J\u001e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u00182\u0006\u0010\u0015\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001b\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0012H\u0096\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ&\u0010\u001f\u001a\u00020\u00032\u0014\u0010\u001e\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020\u00030\u001dH\u0096\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00028\u0000H\u0096A¢\u0006\u0004\b!\u0010\"J\u0016\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0096A¢\u0006\u0004\b#\u0010\"J\u0016\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0096\u0001¢\u0006\u0004\b$\u0010%J\u0016\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000&H\u0096\u0003¢\u0006\u0004\b'\u0010(R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b#\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048F¢\u0006\u0006\u001a\u0004\b,\u0010+R\u0014\u00100\u001a\u00020\b8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b.\u0010/R \u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0018018\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b2\u00103¨\u00065"}, d2 = {"Lh70/h;", "E", "Lf70/a;", "Ll30/j0;", "Lh70/g;", "Lp30/h;", "parentContext", "_channel", "", "initParentJob", "active", "<init>", "(Lp30/h;Lh70/g;ZZ)V", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "cause", "k", "(Ljava/util/concurrent/CancellationException;)V", "", "y", "(Ljava/lang/Throwable;)V", "element", "j", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lh70/k;", "a", "(Ljava/lang/Object;)Ljava/lang/Object;", "i", "(Ljava/lang/Throwable;)Z", "Lkotlin/Function1;", "handler", "l", "(Lz30/l;)V", "h", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "c", "()Ljava/lang/Object;", "Lh70/i;", "iterator", "()Lh70/i;", "Lh70/g;", "h1", "()Lh70/g;", "g1", "channel", "m", "()Z", "isClosedForSend", "Ln70/g;", "b", "()Ln70/g;", "onReceiveCatching", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class h<E> extends f70.a<j0> implements g<E> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final g<E> _channel;

    public h(p30.h hVar, g<E> gVar, boolean z11, boolean z12) {
        super(hVar, z11, z12);
        this._channel = gVar;
    }

    @Override // h70.x
    public Object a(E element) {
        return this._channel.a(element);
    }

    @Override // h70.w
    public n70.g<k<E>> b() {
        return this._channel.b();
    }

    @Override // h70.w
    public Object c() {
        return this._channel.c();
    }

    @Override // h70.w
    public Object d(Continuation<? super k<? extends E>> continuation) {
        Object objD = this._channel.d(continuation);
        q30.b.f();
        return objD;
    }

    @Override // h70.w
    public Object h(Continuation<? super E> continuation) {
        return this._channel.h(continuation);
    }

    protected final g<E> h1() {
        return this._channel;
    }

    @Override // h70.x
    public boolean i(Throwable cause) {
        return this._channel.i(cause);
    }

    @Override // h70.w
    public i<E> iterator() {
        return this._channel.iterator();
    }

    @Override // h70.x
    public Object j(E e11, Continuation<? super j0> continuation) {
        return this._channel.j(e11, continuation);
    }

    @Override // f70.g2, f70.b2
    public final void k(CancellationException cause) {
        if (isCancelled()) {
            return;
        }
        if (cause == null) {
            cause = new JobCancellationException(J(), null, this);
        }
        y(cause);
    }

    @Override // h70.x
    public void l(z30.l<? super Throwable, j0> handler) {
        this._channel.l(handler);
    }

    @Override // h70.x
    public boolean m() {
        return this._channel.m();
    }

    @Override // f70.g2
    public void y(Throwable cause) {
        CancellationException cancellationExceptionO0 = g2.O0(this, cause, null, 1, null);
        this._channel.k(cancellationExceptionO0);
        w(cancellationExceptionO0);
    }

    public final g<E> g1() {
        return this;
    }
}
