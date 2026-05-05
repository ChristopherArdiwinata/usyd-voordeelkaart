package gh;

import androidx.view.LifecycleOwner;
import androidx.view.d1;
import androidx.view.e1;
import com.adyen.threeds2.R;
import ef.r;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import l30.j0;
import ol.e0;
import sf.b;

/* JADX INFO: compiled from: GooglePayComponent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 82\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u00019B/\b\u0000\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u001e\u0010\u0015\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0096\u0001¢\u0006\u0004\b\u0015\u0010\u0016J1\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00172\u0018\u0010\u001b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u001a\u0012\u0004\u0012\u00020\u00130\u0019H\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0013H\u0014¢\u0006\u0004\b#\u0010\u001fR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010(R \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\"\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010.0-8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0014\u00107\u001a\u0002048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u00106¨\u0006:"}, d2 = {"Lgh/g;", "Landroidx/lifecycle/d1;", "Lef/r;", "", "Lef/i;", "Lol/e0;", "Lbd/a;", "Ljh/f;", "googlePayDelegate", "Ldd/c;", "genericActionDelegate", "Lbd/c;", "actionHandlingComponent", "Lef/l;", "Lgh/h;", "componentEventHandler", "<init>", "(Ljh/f;Ldd/c;Lbd/c;Lef/l;)V", "Lkotlin/Function0;", "Ll30/j0;", "listener", "d", "(Lz30/a;)V", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lkotlin/Function1;", "Lef/s;", "callback", "u", "(Landroidx/lifecycle/LifecycleOwner;Lz30/l;)V", "v", "()V", "", "o", "()Z", "s", "b", "Ljh/f;", "c", "Ldd/c;", "Lbd/c;", "e", "Lef/l;", "t", "()Lef/l;", "Li70/g;", "Lol/j;", "f", "Li70/g;", "k", "()Li70/g;", "viewFlow", "Lnf/b;", "getDelegate", "()Lnf/b;", "delegate", "g", "a", "googlepay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g extends d1 implements r, ef.i, e0, bd.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ih.a f32395h = new ih.a(null, null, null, 7, null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final List<String> f32396i = u.q("googlepay", "paywithgoogle");

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final jh.f googlePayDelegate;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final dd.c genericActionDelegate;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final bd.c actionHandlingComponent;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final ef.l<GooglePayComponentState> componentEventHandler;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final i70.g<ol.j> viewFlow;

    public g(jh.f googlePayDelegate, dd.c genericActionDelegate, bd.c actionHandlingComponent, ef.l<GooglePayComponentState> componentEventHandler) {
        s.i(googlePayDelegate, "googlePayDelegate");
        s.i(genericActionDelegate, "genericActionDelegate");
        s.i(actionHandlingComponent, "actionHandlingComponent");
        s.i(componentEventHandler, "componentEventHandler");
        this.googlePayDelegate = googlePayDelegate;
        this.genericActionDelegate = genericActionDelegate;
        this.actionHandlingComponent = actionHandlingComponent;
        this.componentEventHandler = componentEventHandler;
        this.viewFlow = rl.e.b(e1.a(this), googlePayDelegate.k(), genericActionDelegate.k(), null, null, 24, null);
        googlePayDelegate.q(e1.a(this));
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
    public i70.g<ol.j> k() {
        return this.viewFlow;
    }

    @Override // ef.i
    public boolean o() {
        nf.b delegate = getDelegate();
        ol.g gVar = delegate instanceof ol.g ? (ol.g) delegate : null;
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
            String name = g.class.getName();
            s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onCleared", null);
        }
        this.googlePayDelegate.f();
        this.genericActionDelegate.f();
        this.componentEventHandler.f();
    }

    public final ef.l<GooglePayComponentState> t() {
        return this.componentEventHandler;
    }

    public final void u(LifecycleOwner lifecycleOwner, z30.l<? super ef.s<GooglePayComponentState>, j0> callback) {
        s.i(lifecycleOwner, "lifecycleOwner");
        s.i(callback, "callback");
        this.googlePayDelegate.r(lifecycleOwner, e1.a(this), callback);
        this.genericActionDelegate.r(lifecycleOwner, e1.a(this), ef.d.a(callback));
    }

    public void v() {
        j0 j0Var;
        nf.b delegate = getDelegate();
        ol.g gVar = delegate instanceof ol.g ? (ol.g) delegate : null;
        if (gVar != null) {
            gVar.l();
            j0Var = j0.f45804a;
        } else {
            j0Var = null;
        }
        if (j0Var == null) {
            sf.a aVar = sf.a.ERROR;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = g.class.getName();
                s.f(name);
                String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = x60.r.I0(strC1, "Kt");
                }
                companion.a().a(aVar, "CO." + name, "Component is currently not submittable, ignoring.", null);
            }
        }
    }
}
