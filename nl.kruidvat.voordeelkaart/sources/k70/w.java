package k70;

import com.adyen.threeds2.R;
import f70.g1;
import f70.u0;
import f70.x0;
import kotlin.Metadata;

/* JADX INFO: compiled from: NamedDispatcher.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\n\u0010\u000f\u001a\u00060\rj\u0002`\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0013\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\n\u0010\u000f\u001a\u00060\rj\u0002`\u000eH\u0017¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J&\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\u0018H\u0096\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ,\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00162\n\u0010\u000f\u001a\u00060\rj\u0002`\u000e2\u0006\u0010\t\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lk70/w;", "Lf70/k0;", "Lf70/x0;", "dispatcher", "", "name", "<init>", "(Lf70/k0;Ljava/lang/String;)V", "Lp30/h;", "context", "", "T1", "(Lp30/h;)Z", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "Ll30/j0;", "R1", "(Lp30/h;Ljava/lang/Runnable;)V", "S1", "toString", "()Ljava/lang/String;", "", "timeMillis", "Lf70/n;", "continuation", "D0", "(JLf70/n;)V", "Lf70/g1;", "b1", "(JLjava/lang/Runnable;Lp30/h;)Lf70/g1;", "c", "Lf70/k0;", "d", "Ljava/lang/String;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class w extends f70.k0 implements x0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ x0 f43430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final f70.k0 dispatcher;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String name;

    /* JADX WARN: Multi-variable type inference failed */
    public w(f70.k0 k0Var, String str) {
        x0 x0Var = k0Var instanceof x0 ? (x0) k0Var : null;
        this.f43430b = x0Var == null ? u0.a() : x0Var;
        this.dispatcher = k0Var;
        this.name = str;
    }

    @Override // f70.x0
    public void D0(long timeMillis, f70.n<? super l30.j0> continuation) {
        this.f43430b.D0(timeMillis, continuation);
    }

    @Override // f70.k0
    public void R1(p30.h context, Runnable block) {
        this.dispatcher.R1(context, block);
    }

    @Override // f70.k0
    public void S1(p30.h context, Runnable block) {
        this.dispatcher.S1(context, block);
    }

    @Override // f70.k0
    public boolean T1(p30.h context) {
        return this.dispatcher.T1(context);
    }

    @Override // f70.x0
    public g1 b1(long timeMillis, Runnable block, p30.h context) {
        return this.f43430b.b1(timeMillis, block, context);
    }

    @Override // f70.k0
    /* JADX INFO: renamed from: toString, reason: from getter */
    public String getName() {
        return this.name;
    }
}
