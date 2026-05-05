package l10;

import androidx.view.InterfaceC1403j;
import androidx.view.LifecycleOwner;
import androidx.view.o0;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import z30.l;

/* JADX INFO: compiled from: AppBackgroundTimer.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0016R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u0016\u0010\u001f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Ll10/a;", "Landroidx/lifecycle/j;", "Lkotlin/Function0;", "Ll30/j0;", "onTimerFinished", "Lkotlin/Function1;", "", "onAppForegrounded", "<init>", "(Lz30/a;Lz30/l;)V", "", "timeoutMillis", "b", "(J)V", "a", "()V", "Landroidx/lifecycle/LifecycleOwner;", "owner", "onStart", "(Landroidx/lifecycle/LifecycleOwner;)V", "onStop", "onDestroy", "Lz30/a;", "Lz30/l;", "c", "J", "backgroundedAtMs", "d", "timeoutMs", "e", "Z", "wasInBackground", "waiting-room_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a implements InterfaceC1403j {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final z30.a<j0> onTimerFinished;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final l<Boolean, j0> onAppForegrounded;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private long backgroundedAtMs;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private long timeoutMs;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean wasInBackground;

    /* JADX WARN: Multi-variable type inference failed */
    public a(z30.a<j0> onTimerFinished, l<? super Boolean, j0> onAppForegrounded) {
        s.i(onTimerFinished, "onTimerFinished");
        s.i(onAppForegrounded, "onAppForegrounded");
        this.onTimerFinished = onTimerFinished;
        this.onAppForegrounded = onAppForegrounded;
        o0.INSTANCE.a().getLifecycle().a(this);
    }

    public final void a() {
        this.timeoutMs = 0L;
        this.backgroundedAtMs = 0L;
        this.wasInBackground = false;
        o0.INSTANCE.a().getLifecycle().d(this);
    }

    public final void b(long timeoutMillis) {
        this.timeoutMs = timeoutMillis;
    }

    @Override // androidx.view.InterfaceC1403j
    public /* bridge */ void f(LifecycleOwner lifecycleOwner) {
        super.f(lifecycleOwner);
    }

    @Override // androidx.view.InterfaceC1403j
    public void onDestroy(LifecycleOwner owner) {
        s.i(owner, "owner");
        super.onDestroy(owner);
        a();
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
        s.i(owner, "owner");
        super.onStart(owner);
        if (this.wasInBackground) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.backgroundedAtMs;
            long j11 = this.timeoutMs;
            boolean z11 = j11 > 0 && jCurrentTimeMillis >= j11;
            if (z11) {
                this.onTimerFinished.invoke();
            }
            this.onAppForegrounded.invoke(Boolean.valueOf(z11));
            this.wasInBackground = false;
        }
    }

    @Override // androidx.view.InterfaceC1403j
    public void onStop(LifecycleOwner owner) {
        s.i(owner, "owner");
        super.onStop(owner);
        this.wasInBackground = true;
        this.backgroundedAtMs = System.currentTimeMillis();
    }
}
