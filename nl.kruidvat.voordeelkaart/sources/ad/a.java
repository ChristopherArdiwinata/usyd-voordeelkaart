package ad;

import android.app.Activity;
import android.content.Intent;
import androidx.view.LifecycleOwner;
import androidx.view.d1;
import androidx.view.e1;
import com.adyen.checkout.components.core.action.Action;
import com.adyen.threeds2.R;
import com.modiface.mfecommon.utils.h;
import dd.c;
import i70.g;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import ol.e0;
import ol.j;
import sf.b;
import x60.r;
import z30.l;

/* JADX INFO: compiled from: GenericActionComponent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000  2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u00013B\u0019\b\u0000\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u0012\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010 \u001a\u00020\u00102\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00100\u001eH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010\t\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0014\u0010-\u001a\u00020*8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u001c\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010/0.8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u00101¨\u00064"}, d2 = {"Lad/a;", "Landroidx/lifecycle/d1;", "Lef/a;", "Lol/e0;", "", "Lbd/a;", "Ldd/c;", "genericActionDelegate", "Lef/c;", "actionComponentEventHandler", "<init>", "(Ldd/c;Lef/c;)V", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lkotlin/Function1;", "Lef/b;", "Ll30/j0;", "callback", "y", "(Landroidx/lifecycle/LifecycleOwner;Lz30/l;)V", "Lcom/adyen/checkout/components/core/action/Action;", "action", "Landroid/app/Activity;", "activity", "v", "(Lcom/adyen/checkout/components/core/action/Action;Landroid/app/Activity;)V", "Landroid/content/Intent;", "intent", "w", "(Landroid/content/Intent;)V", "Lkotlin/Function0;", "listener", "d", "(Lz30/a;)V", "s", "()V", "b", "Ldd/c;", "c", "Lef/c;", "t", "()Lef/c;", "Lnf/a;", "u", "()Lnf/a;", "delegate", "Li70/g;", "Lol/j;", "k", "()Li70/g;", "viewFlow", "a", "action-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a extends d1 implements ef.a, e0, bd.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final mf.a<a, b, c> f1579e = new cd.b(null, null, null, 7, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final c genericActionDelegate;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final ef.c actionComponentEventHandler;

    public a(c genericActionDelegate, ef.c actionComponentEventHandler) {
        s.i(genericActionDelegate, "genericActionDelegate");
        s.i(actionComponentEventHandler, "actionComponentEventHandler");
        this.genericActionDelegate = genericActionDelegate;
        this.actionComponentEventHandler = actionComponentEventHandler;
        genericActionDelegate.q(e1.a(this));
    }

    @Override // bd.a
    public void d(z30.a<j0> listener) {
        s.i(listener, "listener");
        this.genericActionDelegate.d(listener);
    }

    @Override // ol.e0
    public g<j> k() {
        return this.genericActionDelegate.k();
    }

    @Override // androidx.view.d1
    protected void s() {
        super.s();
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = a.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onCleared", null);
        }
        this.genericActionDelegate.f();
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final ef.c getActionComponentEventHandler() {
        return this.actionComponentEventHandler;
    }

    @Override // ef.k
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public nf.a getDelegate() {
        return this.genericActionDelegate.getDelegate();
    }

    public void v(Action action, Activity activity) {
        s.i(action, "action");
        s.i(activity, "activity");
        this.genericActionDelegate.K(action, activity);
    }

    public void w(Intent intent) {
        s.i(intent, "intent");
        this.genericActionDelegate.h(intent);
    }

    public final void y(LifecycleOwner lifecycleOwner, l<? super ef.b, j0> callback) {
        s.i(lifecycleOwner, "lifecycleOwner");
        s.i(callback, "callback");
        this.genericActionDelegate.r(lifecycleOwner, e1.a(this), callback);
    }
}
