package yl;

import androidx.view.LifecycleOwner;
import androidx.view.d1;
import androidx.view.e1;
import com.adyen.threeds2.R;
import com.modiface.mfecommon.utils.h;
import i70.g;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import ol.e0;
import ol.j;
import sf.b;
import x60.r;
import z30.l;

/* JADX INFO: compiled from: VoucherComponent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 #2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001$B\u0019\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ+\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\"\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u001c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006%"}, d2 = {"Lyl/e;", "Landroidx/lifecycle/d1;", "Lef/a;", "Lol/e0;", "Lbm/c;", "delegate", "Lef/c;", "actionComponentEventHandler", "<init>", "(Lbm/c;Lef/c;)V", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lkotlin/Function1;", "Lef/b;", "Ll30/j0;", "callback", "v", "(Landroidx/lifecycle/LifecycleOwner;Lz30/l;)V", "s", "()V", "b", "Lbm/c;", "u", "()Lbm/c;", "c", "Lef/c;", "t", "()Lef/c;", "Li70/g;", "Lol/j;", "d", "Li70/g;", "k", "()Li70/g;", "viewFlow", "e", "a", "voucher_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e extends d1 implements ef.a, e0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final mf.a<e, Object, bm.c> f90894f = new am.a(null, null, null, 7, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final bm.c delegate;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final ef.c actionComponentEventHandler;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final g<j> viewFlow;

    public e(bm.c delegate, ef.c actionComponentEventHandler) {
        s.i(delegate, "delegate");
        s.i(actionComponentEventHandler, "actionComponentEventHandler");
        this.delegate = delegate;
        this.actionComponentEventHandler = actionComponentEventHandler;
        this.viewFlow = getDelegate().k();
        getDelegate().q(e1.a(this));
    }

    @Override // ol.e0
    public g<j> k() {
        return this.viewFlow;
    }

    @Override // androidx.view.d1
    protected void s() {
        super.s();
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = e.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onCleared", null);
        }
        getDelegate().f();
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final ef.c getActionComponentEventHandler() {
        return this.actionComponentEventHandler;
    }

    @Override // ef.k
    /* JADX INFO: renamed from: u, reason: from getter */
    public bm.c getDelegate() {
        return this.delegate;
    }

    public final void v(LifecycleOwner lifecycleOwner, l<? super ef.b, j0> callback) {
        s.i(lifecycleOwner, "lifecycleOwner");
        s.i(callback, "callback");
        getDelegate().r(lifecycleOwner, e1.a(this), callback);
    }
}
