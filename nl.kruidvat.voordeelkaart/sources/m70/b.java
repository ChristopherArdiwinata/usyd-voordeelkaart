package m70;

import com.adyen.threeds2.R;
import f70.k0;
import f70.r1;
import java.util.concurrent.Executor;
import k70.f0;
import k70.h0;
import kotlin.Metadata;

/* JADX INFO: compiled from: Dispatcher.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\bÀ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\n\u0010\u0014\u001a\u00060\u0005j\u0002`\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\n\u0010\u0014\u001a\u00060\u0005j\u0002`\u0013H\u0017¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lm70/b;", "Lf70/r1;", "Ljava/util/concurrent/Executor;", "<init>", "()V", "Ljava/lang/Runnable;", "command", "Ll30/j0;", "execute", "(Ljava/lang/Runnable;)V", "", "parallelism", "", "name", "Lf70/k0;", "V1", "(ILjava/lang/String;)Lf70/k0;", "Lp30/h;", "context", "Lkotlinx/coroutines/Runnable;", "block", "R1", "(Lp30/h;Ljava/lang/Runnable;)V", "S1", "close", "toString", "()Ljava/lang/String;", "d", "Lf70/k0;", "default", "X1", "()Ljava/util/concurrent/Executor;", "executor", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b extends r1 implements Executor {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f49554c = new b();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final k0 default = k0.W1(k.f49572b, h0.e("kotlinx.coroutines.io.parallelism", f40.k.f(64, f0.a()), 0, 0, 12, null), null, 2, null);

    private b() {
    }

    @Override // f70.k0
    public void R1(p30.h context, Runnable block) {
        default.R1(context, block);
    }

    @Override // f70.k0
    public void S1(p30.h context, Runnable block) {
        default.S1(context, block);
    }

    @Override // f70.k0
    public k0 V1(int parallelism, String name) {
        return k.f49572b.V1(parallelism, name);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable command) {
        R1(p30.i.f60821a, command);
    }

    @Override // f70.k0
    /* JADX INFO: renamed from: toString */
    public String getName() {
        return "Dispatchers.IO";
    }

    @Override // f70.r1
    /* JADX INFO: renamed from: X1 */
    public Executor getExecutor() {
        return this;
    }
}
