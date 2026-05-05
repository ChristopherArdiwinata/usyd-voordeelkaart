package lc;

import androidx.view.InterfaceC1403j;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import com.adyen.threeds2.R;
import f70.b2;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;

/* JADX INFO: compiled from: RequestDelegate.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\tH\u0096@¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000bJ\u000f\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u000bJ\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0014R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Llc/j;", "Llc/n;", "Landroidx/lifecycle/j;", "Landroidx/lifecycle/Lifecycle;", "lifecycle", "Lf70/b2;", "job", "<init>", "(Landroidx/lifecycle/Lifecycle;Lf70/b2;)V", "Ll30/j0;", "start", "()V", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "u", "d", "Landroidx/lifecycle/LifecycleOwner;", "owner", "onDestroy", "(Landroidx/lifecycle/LifecycleOwner;)V", "Landroidx/lifecycle/Lifecycle;", "b", "Lf70/b2;", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j implements n, InterfaceC1403j {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Lifecycle lifecycle;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final b2 job;

    public j(Lifecycle lifecycle, b2 b2Var) {
        this.lifecycle = lifecycle;
        this.job = b2Var;
    }

    @Override // lc.n
    public Object a(Continuation<? super j0> continuation) {
        Object objA = sc.r.a(this.lifecycle, continuation);
        return objA == q30.b.f() ? objA : j0.f45804a;
    }

    public void d() {
        b2.a.a(this.job, null, 1, null);
    }

    @Override // androidx.view.InterfaceC1403j
    public void onDestroy(LifecycleOwner owner) {
        d();
    }

    @Override // lc.n
    public void start() {
        this.lifecycle.a(this);
    }

    @Override // lc.n
    public void u() {
        this.lifecycle.d(this);
    }
}
