package lb;

import android.os.Handler;
import android.os.Looper;
import androidx.view.InterfaceC1403j;
import androidx.view.LifecycleOwner;
import androidx.view.o0;
import com.adyen.threeds2.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u0;

/* JADX INFO: compiled from: CashAppPayLifecycleObserverImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0006J\u0017\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0006R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015R0\u0010\u001a\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00170\u0016j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u0017`\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Llb/h;", "Landroidx/lifecycle/j;", "Lhb/d;", "Landroidx/lifecycle/LifecycleOwner;", "processLifecycleOwner", "<init>", "(Landroidx/lifecycle/LifecycleOwner;)V", "Ljava/lang/Runnable;", "action", "Ll30/j0;", "h", "(Ljava/lang/Runnable;)V", "Llb/e;", "newInstance", "a", "(Llb/e;)V", "instanceToRemove", "b", "owner", "onStart", "onStop", "Landroidx/lifecycle/LifecycleOwner;", "Ljava/util/ArrayList;", "Ljava/lang/ref/WeakReference;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "payKitInstances", "Landroid/os/Handler;", "c", "Landroid/os/Handler;", "mainHandler", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h implements InterfaceC1403j, hb.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LifecycleOwner processLifecycleOwner;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<WeakReference<e>> payKitInstances;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Handler mainHandler;

    public h(LifecycleOwner processLifecycleOwner) {
        s.i(processLifecycleOwner, "processLifecycleOwner");
        this.processLifecycleOwner = processLifecycleOwner;
        this.payKitInstances = new ArrayList<>();
        this.mainHandler = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(h this$0) {
        s.i(this$0, "this$0");
        this$0.processLifecycleOwner.getLifecycle().a(this$0);
    }

    private final void h(Runnable action) {
        if (s.e(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            action.run();
        } else {
            this.mainHandler.post(action);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(h this$0) {
        s.i(this$0, "this$0");
        this$0.processLifecycleOwner.getLifecycle().d(this$0);
    }

    @Override // hb.d
    public void a(e newInstance) {
        s.i(newInstance, "newInstance");
        if (this.payKitInstances.isEmpty()) {
            h(new Runnable() { // from class: lb.f
                @Override // java.lang.Runnable
                public final void run() {
                    h.e(this.f47229a);
                }
            });
        }
        this.payKitInstances.add(new WeakReference<>(newInstance));
    }

    @Override // hb.d
    public void b(e instanceToRemove) {
        Object next;
        s.i(instanceToRemove, "instanceToRemove");
        Iterator<T> it = this.payKitInstances.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (s.e(((WeakReference) next).get(), instanceToRemove)) {
                    break;
                }
            }
        }
        u0.a(this.payKitInstances).remove((WeakReference) next);
        if (this.payKitInstances.isEmpty()) {
            h(new Runnable() { // from class: lb.g
                @Override // java.lang.Runnable
                public final void run() {
                    h.i(this.f47230a);
                }
            });
        }
    }

    @Override // androidx.view.InterfaceC1403j
    public void onStart(LifecycleOwner owner) {
        s.i(owner, "owner");
        super.onStart(owner);
        Iterator<T> it = this.payKitInstances.iterator();
        while (it.hasNext()) {
            e eVar = (e) ((WeakReference) it.next()).get();
            if (eVar != null) {
                eVar.b();
            }
        }
    }

    @Override // androidx.view.InterfaceC1403j
    public void onStop(LifecycleOwner owner) {
        s.i(owner, "owner");
        super.onStop(owner);
        Iterator<T> it = this.payKitInstances.iterator();
        while (it.hasNext()) {
            e eVar = (e) ((WeakReference) it.next()).get();
            if (eVar != null) {
                eVar.d();
            }
        }
    }

    public /* synthetic */ h(LifecycleOwner lifecycleOwner, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? o0.INSTANCE.a() : lifecycleOwner);
    }
}
