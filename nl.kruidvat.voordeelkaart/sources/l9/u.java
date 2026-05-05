package l9;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: InvalidateCallbackTracker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0007\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B-\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u000f\u0010\u0010R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0015R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0018R$\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00078\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001e"}, d2 = {"Ll9/u;", "T", "", "Lkotlin/Function1;", "Ll30/j0;", "callbackInvoker", "Lkotlin/Function0;", "", "invalidGetter", "<init>", "(Lz30/l;Lz30/a;)V", "callback", "c", "(Ljava/lang/Object;)V", "d", "b", "()Z", "a", "Lz30/l;", "Lz30/a;", "Ln9/b;", "Ln9/b;", "lock", "", "Ljava/util/List;", "callbacks", "value", "e", "Z", "invalid", "paging-common"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class u<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final z30.l<T, l30.j0> callbackInvoker;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final z30.a<Boolean> invalidGetter;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final n9.b lock;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final List<T> callbacks;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean invalid;

    /* JADX WARN: Multi-variable type inference failed */
    public u(z30.l<? super T, l30.j0> callbackInvoker, z30.a<Boolean> aVar) {
        kotlin.jvm.internal.s.i(callbackInvoker, "callbackInvoker");
        this.callbackInvoker = callbackInvoker;
        this.invalidGetter = aVar;
        this.lock = new n9.b();
        this.callbacks = new ArrayList();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getInvalid() {
        return this.invalid;
    }

    public final boolean b() {
        if (this.invalid) {
            return false;
        }
        synchronized (this.lock) {
            if (this.invalid) {
                return false;
            }
            this.invalid = true;
            List listK1 = kotlin.collections.u.k1(this.callbacks);
            this.callbacks.clear();
            z30.l<T, l30.j0> lVar = this.callbackInvoker;
            Iterator<T> it = listK1.iterator();
            while (it.hasNext()) {
                lVar.invoke(it.next());
            }
            return true;
        }
    }

    public final void c(T callback) {
        z30.a<Boolean> aVar = this.invalidGetter;
        boolean z11 = true;
        if (aVar != null && aVar.invoke().booleanValue()) {
            b();
        }
        if (this.invalid) {
            this.callbackInvoker.invoke(callback);
            return;
        }
        synchronized (this.lock) {
            if (!this.invalid) {
                this.callbacks.add(callback);
                z11 = false;
            }
        }
        if (z11) {
            this.callbackInvoker.invoke(callback);
        }
    }

    public final void d(T callback) {
        synchronized (this.lock) {
            this.callbacks.remove(callback);
        }
    }

    public /* synthetic */ u(z30.l lVar, z30.a aVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(lVar, (i11 & 2) != 0 ? null : aVar);
    }
}
