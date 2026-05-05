package q70;

import com.adyen.threeds2.R;
import f70.g1;
import f70.k0;
import f70.k2;
import f70.u0;
import f70.x0;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import l30.j0;
import l30.m;
import l30.n;
import p30.h;

/* JADX INFO: compiled from: TestMainDispatcher.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u0000 .2\u00020\u00012\u00020\u0002:\u0002/\u001dB\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\n\u0010\f\u001a\u00060\nj\u0002`\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0013\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\n\u0010\f\u001a\u00060\nj\u0002`\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u000fJ%\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00142\n\u0010\f\u001a\u00060\nj\u0002`\u000b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u001b\u0010!\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001e\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b&\u0010 R\u0014\u0010*\u001a\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0014\u0010-\u001a\u00020\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u00060"}, d2 = {"Lq70/c;", "Lf70/k2;", "Lf70/x0;", "Lkotlin/Function0;", "Lf70/k0;", "createInnerMain", "<init>", "(Lz30/a;)V", "Lp30/h;", "context", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "Ll30/j0;", "R1", "(Lp30/h;Ljava/lang/Runnable;)V", "", "T1", "(Lp30/h;)Z", "S1", "", "timeMillis", "Lf70/n;", "continuation", "D0", "(JLf70/n;)V", "Lf70/g1;", "b1", "(JLjava/lang/Runnable;Lp30/h;)Lf70/g1;", "b", "Ll30/m;", "b2", "()Lf70/k0;", "mainDispatcher", "Lq70/c$b;", "c", "Lq70/c$b;", "delegate", "a2", "dispatcher", "Z1", "()Lf70/x0;", "delay", "X1", "()Lf70/k2;", "immediate", "d", "a", "kotlinx-coroutines-test"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c extends k2 implements x0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final m mainDispatcher;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private b<k0> delegate = new b<>(null, "Dispatchers.Main");

    /* JADX INFO: compiled from: TestMainDispatcher.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\f\u001a\u00060\nj\u0002`\u000b2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR$\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u00008F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00148\u0002X\u0082\u0004R\u000b\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004R\u0013\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00148\u0002X\u0082\u0004R\u0013\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00148\u0002X\u0082\u0004R\u0011\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u00148\u0002X\u0082\u0004¨\u0006\u001b"}, d2 = {"Lq70/c$b;", "T", "", "initialValue", "", "name", "<init>", "(Ljava/lang/Object;Ljava/lang/String;)V", "", "location", "Ljava/lang/IllegalStateException;", "Lkotlin/IllegalStateException;", "a", "(Ljava/lang/Throwable;)Ljava/lang/IllegalStateException;", "Ljava/lang/String;", "value", "e", "()Ljava/lang/Object;", "setValue", "(Ljava/lang/Object;)V", "Lkotlinx/atomicfu/AtomicRef;", "reader", "Lkotlinx/atomicfu/AtomicInt;", "readers", "writer", "exceptionWhenReading", "_value", "kotlinx-coroutines-test"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class b<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final /* synthetic */ AtomicReferenceFieldUpdater f62556b = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "reader$volatile");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ AtomicIntegerFieldUpdater f62557c = AtomicIntegerFieldUpdater.newUpdater(b.class, "readers$volatile");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ AtomicReferenceFieldUpdater f62558d = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "writer$volatile");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ AtomicReferenceFieldUpdater f62559e = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "exceptionWhenReading$volatile");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final /* synthetic */ AtomicReferenceFieldUpdater f62560f = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "_value$volatile");
        private volatile /* synthetic */ Object _value$volatile;

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final String name;
        private volatile /* synthetic */ Object exceptionWhenReading$volatile;
        private volatile /* synthetic */ Object reader$volatile;
        private volatile /* synthetic */ int readers$volatile;
        private volatile /* synthetic */ Object writer$volatile;

        public b(T t11, String str) {
            this.name = str;
            this._value$volatile = t11;
        }

        private final IllegalStateException a(Throwable location) {
            return new IllegalStateException(this.name + " is used concurrently with setting it", location);
        }

        public final T e() {
            f62556b.set(this, new Throwable("reader location"));
            f62557c.incrementAndGet(this);
            Throwable th2 = (Throwable) f62558d.get(this);
            if (th2 != null) {
                f62559e.set(this, a(th2));
            }
            T t11 = (T) f62560f.get(this);
            f62557c.decrementAndGet(this);
            return t11;
        }
    }

    public c(z30.a<? extends k0> aVar) {
        this.mainDispatcher = n.b(aVar);
    }

    private final x0 Z1() {
        h hVarA2 = a2();
        x0 x0Var = hVarA2 instanceof x0 ? (x0) hVarA2 : null;
        return x0Var == null ? u0.a() : x0Var;
    }

    private final k0 a2() {
        k0 k0VarE = this.delegate.e();
        return k0VarE == null ? b2() : k0VarE;
    }

    private final k0 b2() {
        return (k0) this.mainDispatcher.getValue();
    }

    @Override // f70.x0
    public void D0(long timeMillis, f70.n<? super j0> continuation) {
        Z1().D0(timeMillis, continuation);
    }

    @Override // f70.k0
    public void R1(h context, Runnable block) {
        a2().R1(context, block);
    }

    @Override // f70.k0
    public void S1(h context, Runnable block) {
        a2().S1(context, block);
    }

    @Override // f70.k0
    public boolean T1(h context) {
        return a2().T1(context);
    }

    @Override // f70.k2
    /* JADX INFO: renamed from: X1 */
    public k2 Z1() {
        k2 k2VarZ1;
        k0 k0VarA2 = a2();
        k2 k2Var = k0VarA2 instanceof k2 ? (k2) k0VarA2 : null;
        return (k2Var == null || (k2VarZ1 = k2Var.Z1()) == null) ? this : k2VarZ1;
    }

    @Override // f70.x0
    public g1 b1(long timeMillis, Runnable block, h context) {
        return Z1().b1(timeMillis, block, context);
    }
}
