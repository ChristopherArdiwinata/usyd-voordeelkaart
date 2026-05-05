package tc;

import androidx.view.LifecycleOwner;
import androidx.view.d1;
import androidx.view.e1;
import com.adyen.checkout.components.core.paymentmethod.ACHDirectDebitPaymentMethod;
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
import sf.b;

/* JADX INFO: compiled from: ACHDirectDebitComponent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 62\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u00017B/\b\u0000\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001e\u0010\u0014\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0096\u0001¢\u0006\u0004\b\u0014\u0010\u0015J1\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00162\u0018\u0010\u001a\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0019\u0012\u0004\u0012\u00020\u00120\u0018H\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0012H\u0014¢\u0006\u0004\b \u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010&R \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\"\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010,0+8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0014\u00105\u001a\u0002028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u00104¨\u00068"}, d2 = {"Ltc/b;", "Landroidx/lifecycle/d1;", "Lef/r;", "Lol/e0;", "Lef/i;", "Lbd/a;", "Lwc/b;", "achDirectDebitDelegate", "Ldd/c;", "genericActionDelegate", "Lbd/c;", "actionHandlingComponent", "Lef/l;", "Ltc/c;", "componentEventHandler", "<init>", "(Lwc/b;Ldd/c;Lbd/c;Lef/l;)V", "Lkotlin/Function0;", "Ll30/j0;", "listener", "d", "(Lz30/a;)V", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lkotlin/Function1;", "Lef/s;", "callback", "u", "(Landroidx/lifecycle/LifecycleOwner;Lz30/l;)V", "", "o", "()Z", "s", "()V", "b", "Lwc/b;", "c", "Ldd/c;", "Lbd/c;", "e", "Lef/l;", "t", "()Lef/l;", "Li70/g;", "Lol/j;", "f", "Li70/g;", "k", "()Li70/g;", "viewFlow", "Lnf/b;", "getDelegate", "()Lnf/b;", "delegate", "g", "a", "ach_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b extends d1 implements r, e0, ef.i, bd.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final vc.a f73463h = new vc.a(null, null, null, 7, null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final List<String> f73464i = u.e(ACHDirectDebitPaymentMethod.PAYMENT_METHOD_TYPE);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final wc.b achDirectDebitDelegate;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final dd.c genericActionDelegate;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final bd.c actionHandlingComponent;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final l<ACHDirectDebitComponentState> componentEventHandler;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final i70.g<j> viewFlow;

    public b(wc.b achDirectDebitDelegate, dd.c genericActionDelegate, bd.c actionHandlingComponent, l<ACHDirectDebitComponentState> componentEventHandler) {
        s.i(achDirectDebitDelegate, "achDirectDebitDelegate");
        s.i(genericActionDelegate, "genericActionDelegate");
        s.i(actionHandlingComponent, "actionHandlingComponent");
        s.i(componentEventHandler, "componentEventHandler");
        this.achDirectDebitDelegate = achDirectDebitDelegate;
        this.genericActionDelegate = genericActionDelegate;
        this.actionHandlingComponent = actionHandlingComponent;
        this.componentEventHandler = componentEventHandler;
        this.viewFlow = rl.e.b(e1.a(this), achDirectDebitDelegate.k(), genericActionDelegate.k(), null, null, 24, null);
        achDirectDebitDelegate.q(e1.a(this));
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

    @Override // ef.i
    public boolean o() {
        wc.b bVar = this.achDirectDebitDelegate;
        ol.g gVar = bVar instanceof ol.g ? (ol.g) bVar : null;
        if (gVar != null) {
            return gVar.o();
        }
        return false;
    }

    @Override // androidx.view.d1
    protected void s() {
        super.s();
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = b.class.getName();
            s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onCleared", null);
        }
        this.achDirectDebitDelegate.f();
        this.genericActionDelegate.f();
        this.componentEventHandler.f();
    }

    public final l<ACHDirectDebitComponentState> t() {
        return this.componentEventHandler;
    }

    public final void u(LifecycleOwner lifecycleOwner, z30.l<? super ef.s<ACHDirectDebitComponentState>, j0> callback) {
        s.i(lifecycleOwner, "lifecycleOwner");
        s.i(callback, "callback");
        this.achDirectDebitDelegate.r(lifecycleOwner, e1.a(this), callback);
        this.genericActionDelegate.r(lifecycleOwner, e1.a(this), ef.d.a(callback));
    }
}
