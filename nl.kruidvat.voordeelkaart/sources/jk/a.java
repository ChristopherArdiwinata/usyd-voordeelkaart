package jk;

import androidx.view.LifecycleOwner;
import androidx.view.d1;
import androidx.view.e1;
import com.adyen.threeds2.R;
import com.modiface.mfecommon.utils.h;
import i70.g;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import mk.c;
import ol.e0;
import ol.j;
import sf.b;
import x60.r;
import z30.l;

/* JADX INFO: compiled from: RedirectComponent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 $2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0003:\u0001%B\u0019\b\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ+\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\b\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\"\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006&"}, d2 = {"Ljk/a;", "Landroidx/lifecycle/d1;", "Lef/a;", "", "Lol/e0;", "Lmk/c;", "delegate", "Lef/c;", "actionComponentEventHandler", "<init>", "(Lmk/c;Lef/c;)V", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lkotlin/Function1;", "Lef/b;", "Ll30/j0;", "callback", "v", "(Landroidx/lifecycle/LifecycleOwner;Lz30/l;)V", "s", "()V", "b", "Lmk/c;", "u", "()Lmk/c;", "c", "Lef/c;", "t", "()Lef/c;", "Li70/g;", "Lol/j;", "d", "Li70/g;", "k", "()Li70/g;", "viewFlow", "e", "a", "redirect_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a extends d1 implements ef.a, e0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final mf.a<a, Object, c> f42254f = new lk.a(null, null, null, 7, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final c delegate;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final ef.c actionComponentEventHandler;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final g<j> viewFlow;

    public a(c delegate, ef.c actionComponentEventHandler) {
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
        b.Companion companion = b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = a.class.getName();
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
    public c getDelegate() {
        return this.delegate;
    }

    public final void v(LifecycleOwner lifecycleOwner, l<? super ef.b, j0> callback) {
        s.i(lifecycleOwner, "lifecycleOwner");
        s.i(callback, "callback");
        getDelegate().r(lifecycleOwner, e1.a(this), callback);
    }
}
