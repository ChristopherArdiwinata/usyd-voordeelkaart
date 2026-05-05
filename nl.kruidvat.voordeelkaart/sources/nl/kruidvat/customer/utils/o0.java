package nl.kruidvat.customer.utils;

import android.content.Context;
import androidx.view.InterfaceC1403j;
import androidx.view.LifecycleOwner;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import nl.kruidvat.customer.app.core.KVUtils;

/* JADX INFO: compiled from: WaitingRoomCoordinator.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lnl/kruidvat/customer/utils/o0;", "Landroidx/lifecycle/j;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "shouldShow", "isBackgroundedWithWaitingRoom", "Lkotlin/Function0;", "Ll30/j0;", "onProceed", "a", "(ZZLz30/a;)Z", "Landroidx/lifecycle/LifecycleOwner;", "owner", "onStop", "(Landroidx/lifecycle/LifecycleOwner;)V", "onStart", "Landroid/content/Context;", "", "b", "J", "backgroundedAtMs", "c", "Z", "shouldRefresh", "d", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o0 implements InterfaceC1403j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f54880e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private long backgroundedAtMs;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean shouldRefresh;

    public o0(Context context) {
        kotlin.jvm.internal.s.i(context, "context");
        this.context = context;
        androidx.view.o0.INSTANCE.a().getLifecycle().a(this);
    }

    public final boolean a(boolean shouldShow, boolean isBackgroundedWithWaitingRoom, z30.a<l30.j0> onProceed) {
        kotlin.jvm.internal.s.i(onProceed, "onProceed");
        if (!shouldShow || isBackgroundedWithWaitingRoom || !this.shouldRefresh) {
            return false;
        }
        onProceed.invoke();
        return true;
    }

    @Override // androidx.view.InterfaceC1403j
    public /* bridge */ void f(LifecycleOwner lifecycleOwner) {
        super.f(lifecycleOwner);
    }

    @Override // androidx.view.InterfaceC1403j
    public /* bridge */ void onDestroy(LifecycleOwner lifecycleOwner) {
        super.onDestroy(lifecycleOwner);
    }

    @Override // androidx.view.InterfaceC1403j
    public /* bridge */ void onPause(LifecycleOwner lifecycleOwner) {
        super.onPause(lifecycleOwner);
    }

    @Override // androidx.view.InterfaceC1403j
    public /* bridge */ void onResume(LifecycleOwner lifecycleOwner) {
        super.onResume(lifecycleOwner);
    }

    @Override // androidx.view.InterfaceC1403j
    public void onStart(LifecycleOwner owner) {
        kotlin.jvm.internal.s.i(owner, "owner");
        super.onStart(owner);
        if (this.backgroundedAtMs == 0) {
            return;
        }
        if (System.currentTimeMillis() - this.backgroundedAtMs >= (KVUtils.f52869a.f(this.context) != null ? r7.getBackgroundDelayRefresh() : 3600000L)) {
            this.shouldRefresh = true;
        }
        this.backgroundedAtMs = 0L;
    }

    @Override // androidx.view.InterfaceC1403j
    public void onStop(LifecycleOwner owner) {
        kotlin.jvm.internal.s.i(owner, "owner");
        super.onStop(owner);
        this.backgroundedAtMs = System.currentTimeMillis();
    }
}
