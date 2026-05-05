package lc;

import androidx.view.InterfaceC1403j;
import androidx.view.InterfaceC1417x;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import com.adyen.threeds2.R;
import f70.b2;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;

/* JADX INFO: compiled from: RequestDelegate.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B5\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0011J\u0017\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001bR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001eR\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001fR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010 ¨\u0006!"}, d2 = {"Llc/s;", "Llc/n;", "Landroidx/lifecycle/j;", "Lwb/s;", "imageLoader", "Llc/f;", "initialRequest", "Lpc/b;", "target", "Landroidx/lifecycle/Lifecycle;", "lifecycle", "Lf70/b2;", "job", "<init>", "(Lwb/s;Llc/f;Lpc/b;Landroidx/lifecycle/Lifecycle;Lf70/b2;)V", "Ll30/j0;", "e", "()V", "c", "start", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "Landroidx/lifecycle/LifecycleOwner;", "owner", "onDestroy", "(Landroidx/lifecycle/LifecycleOwner;)V", "Lwb/s;", "b", "Llc/f;", "Lpc/b;", "Landroidx/lifecycle/Lifecycle;", "Lf70/b2;", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class s implements n, InterfaceC1403j {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final wb.s imageLoader;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ImageRequest initialRequest;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pc.b<?> target;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Lifecycle lifecycle;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final b2 job;

    public s(wb.s sVar, ImageRequest imageRequest, pc.b<?> bVar, Lifecycle lifecycle, b2 b2Var) {
        this.imageLoader = sVar;
        this.initialRequest = imageRequest;
        this.target = bVar;
        this.lifecycle = lifecycle;
        this.job = b2Var;
    }

    @Override // lc.n
    public Object a(Continuation<? super j0> continuation) {
        Lifecycle lifecycle = this.lifecycle;
        if (lifecycle == null) {
            return j0.f45804a;
        }
        Object objA = sc.r.a(lifecycle, continuation);
        return objA == q30.b.f() ? objA : j0.f45804a;
    }

    @Override // lc.n
    public void c() {
        if (this.target.getView().isAttachedToWindow()) {
            return;
        }
        u.a(this.target.getView()).c(this);
        throw new CancellationException("'ViewTarget.view' must be attached to a window.");
    }

    public void d() {
        Lifecycle lifecycle;
        b2.a.a(this.job, null, 1, null);
        pc.b<?> bVar = this.target;
        if ((bVar instanceof InterfaceC1417x) && (lifecycle = this.lifecycle) != null) {
            lifecycle.d((InterfaceC1417x) bVar);
        }
        Lifecycle lifecycle2 = this.lifecycle;
        if (lifecycle2 != null) {
            lifecycle2.d(this);
        }
    }

    public final void e() {
        this.imageLoader.d(this.initialRequest);
    }

    @Override // androidx.view.InterfaceC1403j
    public void onDestroy(LifecycleOwner owner) {
        u.a(this.target.getView()).a();
    }

    @Override // lc.n
    public void start() {
        Lifecycle lifecycle;
        Lifecycle lifecycle2 = this.lifecycle;
        if (lifecycle2 != null) {
            lifecycle2.a(this);
        }
        pc.b<?> bVar = this.target;
        if ((bVar instanceof InterfaceC1417x) && (lifecycle = this.lifecycle) != null) {
            sc.r.b(lifecycle, (InterfaceC1417x) bVar);
        }
        u.a(this.target.getView()).c(this);
    }
}
