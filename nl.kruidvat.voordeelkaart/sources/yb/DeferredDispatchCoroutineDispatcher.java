package yb;

import com.adyen.threeds2.R;
import f70.e1;
import f70.k0;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;

/* JADX INFO: renamed from: yb.g, reason: from toString */
/* JADX INFO: compiled from: DeferredDispatch.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u00052\n\u0010\u0012\u001a\u00060\u0010j\u0002`\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u00052\n\u0010\u0012\u001a\u00060\u0010j\u0002`\u0011H\u0017¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR%\u0010#\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00078F@FX\u0086\u008e\u0002¢\u0006\f\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u000b\u0010%\u001a\u00020$8\u0002X\u0082\u0004¨\u0006&"}, d2 = {"Lyb/g;", "Lf70/k0;", "delegate", "<init>", "(Lf70/k0;)V", "Lp30/h;", "context", "", "T1", "(Lp30/h;)Z", "", "parallelism", "", "name", "V1", "(ILjava/lang/String;)Lf70/k0;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "Ll30/j0;", "R1", "(Lp30/h;Ljava/lang/Runnable;)V", "S1", "toString", "()Ljava/lang/String;", "b", "Lf70/k0;", "X1", "()Lf70/k0;", "currentDispatcher", "<set-?>", "getUnconfined", "()Z", "Z1", "(Z)V", "unconfined", "Lkotlinx/atomicfu/AtomicBoolean;", "_unconfined", "coil-compose-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class DeferredDispatchCoroutineDispatcher extends k0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f90240d = AtomicIntegerFieldUpdater.newUpdater(DeferredDispatchCoroutineDispatcher.class, "c");

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final k0 delegate;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile /* synthetic */ int f90242c = 1;

    public DeferredDispatchCoroutineDispatcher(k0 k0Var) {
        this.delegate = k0Var;
    }

    private final k0 X1() {
        return f90240d.get(this) == 1 ? e1.d() : this.delegate;
    }

    @Override // f70.k0
    public void R1(p30.h context, Runnable block) {
        X1().R1(context, block);
    }

    @Override // f70.k0
    public void S1(p30.h context, Runnable block) {
        X1().S1(context, block);
    }

    @Override // f70.k0
    public boolean T1(p30.h context) {
        return X1().T1(context);
    }

    @Override // f70.k0
    public k0 V1(int parallelism, String name) {
        return X1().V1(parallelism, name);
    }

    public final void Z1(boolean z11) {
        this.f90242c = z11 ? 1 : 0;
    }

    @Override // f70.k0
    /* JADX INFO: renamed from: toString */
    public String getName() {
        return "DeferredDispatchCoroutineDispatcher(delegate=" + this.delegate + ")";
    }
}
