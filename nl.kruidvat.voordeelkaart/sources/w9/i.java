package w9;

import com.adyen.threeds2.R;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import x60.r;

/* JADX INFO: compiled from: ConnectionPoolImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0003\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0011\u001a\u00020\u00102\n\u0010\u000f\u001a\u00060\rj\u0002`\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0013H\u0096\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0010H\u0096\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u00102\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0096A¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0096\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010#\u001a\u00020\u00102\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0096\u0001¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010+\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00102\u001a\u00020 8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b0\u00101¨\u00063"}, d2 = {"Lw9/i;", "Lfa/b;", "Lo70/a;", "delegate", "lock", "<init>", "(Lfa/b;Lo70/a;)V", "Lp30/h;", "context", "u", "(Lp30/h;)Lw9/i;", "z", "()Lw9/i;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "builder", "Ll30/j0;", "s", "(Ljava/lang/StringBuilder;)V", "", "toString", "()Ljava/lang/String;", "sql", "Lfa/d;", "P1", "(Ljava/lang/String;)Lfa/d;", "close", "()V", "", "owner", "g", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "e", "(Ljava/lang/Object;)Z", "k", "(Ljava/lang/Object;)V", "a", "Lfa/b;", "b", "Lo70/a;", "c", "Lp30/h;", "acquireCoroutineContext", "", "d", "Ljava/lang/Throwable;", "acquireThrowable", "f", "()Z", "isLocked", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class i implements fa.b, o70.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final fa.b delegate;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final o70.a lock;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private p30.h acquireCoroutineContext;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Throwable acquireThrowable;

    public i(fa.b delegate, o70.a lock) {
        s.i(delegate, "delegate");
        s.i(lock, "lock");
        this.delegate = delegate;
        this.lock = lock;
    }

    @Override // fa.b
    public fa.d P1(String sql) {
        s.i(sql, "sql");
        return this.delegate.P1(sql);
    }

    @Override // fa.b, java.lang.AutoCloseable
    public void close() {
        this.delegate.close();
    }

    @Override // o70.a
    public boolean e(Object owner) {
        return this.lock.e(owner);
    }

    @Override // o70.a
    public boolean f() {
        return this.lock.f();
    }

    @Override // o70.a
    public Object g(Object obj, Continuation<? super j0> continuation) {
        return this.lock.g(obj, continuation);
    }

    @Override // o70.a
    public void k(Object owner) {
        this.lock.k(owner);
    }

    public final void s(StringBuilder builder) {
        s.i(builder, "builder");
        if (this.acquireCoroutineContext == null && this.acquireThrowable == null) {
            builder.append("\t\tStatus: Free connection");
            builder.append('\n');
            return;
        }
        builder.append("\t\tStatus: Acquired connection");
        builder.append('\n');
        p30.h hVar = this.acquireCoroutineContext;
        if (hVar != null) {
            builder.append("\t\tCoroutine: " + hVar);
            builder.append('\n');
        }
        Throwable th2 = this.acquireThrowable;
        if (th2 != null) {
            builder.append("\t\tAcquired:");
            builder.append('\n');
            Iterator it = u.j0(r.x0(l30.g.c(th2)), 1).iterator();
            while (it.hasNext()) {
                builder.append("\t\t" + ((String) it.next()));
                builder.append('\n');
            }
        }
    }

    public String toString() {
        return this.delegate.toString();
    }

    public final i u(p30.h context) {
        s.i(context, "context");
        this.acquireCoroutineContext = context;
        this.acquireThrowable = new Throwable();
        return this;
    }

    public final i z() {
        this.acquireCoroutineContext = null;
        this.acquireThrowable = null;
        return this;
    }

    public /* synthetic */ i(fa.b bVar, o70.a aVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, (i11 & 2) != 0 ? o70.g.b(false, 1, null) : aVar);
    }
}
