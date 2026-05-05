package nj;

import androidx.view.LifecycleOwner;
import androidx.view.d1;
import androidx.view.e1;
import com.adyen.threeds2.R;
import ef.l;
import ef.r;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import l30.j0;
import ol.e0;
import ol.j;

/* JADX INFO: compiled from: PayByBankUSComponent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 22\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u00013B/\b\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001e\u0010\u0013\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0096\u0001¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00152\u0018\u0010\u0019\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u0018\u0012\u0004\u0012\u00020\u00110\u0017H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\"R \u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\"\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0'8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00064"}, d2 = {"Lnj/a;", "Landroidx/lifecycle/d1;", "Lef/r;", "Lol/e0;", "Lbd/a;", "Lpj/c;", "payByBankUSDelegate", "Ldd/c;", "genericActionDelegate", "Lbd/c;", "actionHandlingComponent", "Lef/l;", "Lnj/b;", "componentEventHandler", "<init>", "(Lpj/c;Ldd/c;Lbd/c;Lef/l;)V", "Lkotlin/Function0;", "Ll30/j0;", "listener", "d", "(Lz30/a;)V", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lkotlin/Function1;", "Lef/s;", "callback", "u", "(Landroidx/lifecycle/LifecycleOwner;Lz30/l;)V", "s", "()V", "b", "Lpj/c;", "c", "Ldd/c;", "Lbd/c;", "e", "Lef/l;", "t", "()Lef/l;", "Li70/g;", "Lol/j;", "f", "Li70/g;", "k", "()Li70/g;", "viewFlow", "Lnf/b;", "getDelegate", "()Lnf/b;", "delegate", "g", "a", "paybybank-us_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a extends d1 implements r, e0, bd.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final qj.a f52752h = new qj.a(null, null, null, 7, null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final List<String> f52753i = u.e("paybybank_AIS_DD");

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pj.c payByBankUSDelegate;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final dd.c genericActionDelegate;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final bd.c actionHandlingComponent;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final l<PayByBankUSComponentState> componentEventHandler;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final i70.g<j> viewFlow;

    public a(pj.c payByBankUSDelegate, dd.c genericActionDelegate, bd.c actionHandlingComponent, l<PayByBankUSComponentState> componentEventHandler) {
        s.i(payByBankUSDelegate, "payByBankUSDelegate");
        s.i(genericActionDelegate, "genericActionDelegate");
        s.i(actionHandlingComponent, "actionHandlingComponent");
        s.i(componentEventHandler, "componentEventHandler");
        this.payByBankUSDelegate = payByBankUSDelegate;
        this.genericActionDelegate = genericActionDelegate;
        this.actionHandlingComponent = actionHandlingComponent;
        this.componentEventHandler = componentEventHandler;
        this.viewFlow = rl.e.b(e1.a(this), payByBankUSDelegate.k(), genericActionDelegate.k(), null, null, 24, null);
        payByBankUSDelegate.q(e1.a(this));
        genericActionDelegate.q(e1.a(this));
        componentEventHandler.q(e1.a(this));
    }

    @Override // bd.a
    public void d(z30.a<j0> listener) {
        s.i(listener, "listener");
        this.actionHandlingComponent.d(listener);
    }

    @Override // ef.k
    public nf.b getDelegate() {
        return this.actionHandlingComponent.a();
    }

    @Override // ol.e0
    public i70.g<j> k() {
        return this.viewFlow;
    }

    @Override // androidx.view.d1
    protected void s() {
        super.s();
        this.payByBankUSDelegate.f();
        this.genericActionDelegate.f();
        this.componentEventHandler.f();
    }

    public final l<PayByBankUSComponentState> t() {
        return this.componentEventHandler;
    }

    public final void u(LifecycleOwner lifecycleOwner, z30.l<? super ef.s<PayByBankUSComponentState>, j0> callback) {
        s.i(lifecycleOwner, "lifecycleOwner");
        s.i(callback, "callback");
        this.payByBankUSDelegate.r(lifecycleOwner, e1.a(this), callback);
        this.genericActionDelegate.r(lifecycleOwner, e1.a(this), ef.d.a(callback));
    }
}
