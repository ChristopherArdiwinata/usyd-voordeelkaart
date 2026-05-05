package androidx.compose.ui.viewinterop;

import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import l30.j0;
import n5.h1;
import n5.q1;
import o4.m;
import t4.o0;
import t4.q0;
import t4.s;
import t4.v;
import t4.z;

/* JADX INFO: compiled from: FocusGroupNode.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0005J\u000f\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0005R$\u0010\u001b\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010#\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R#\u0010*\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u000b0$8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R#\u0010-\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u000b0$8\u0006¢\u0006\f\n\u0004\b+\u0010'\u001a\u0004\b,\u0010)¨\u0006."}, d2 = {"Landroidx/compose/ui/viewinterop/j;", "Lo4/m$c;", "Lt4/z;", "Landroid/view/ViewTreeObserver$OnGlobalFocusChangeListener;", "<init>", "()V", "Lt4/o0;", "Z2", "()Lt4/o0;", "Lt4/v;", "focusProperties", "Ll30/j0;", "j2", "(Lt4/v;)V", "Landroid/view/View;", "oldFocus", "newFocus", "onGlobalFocusChanged", "(Landroid/view/View;Landroid/view/View;)V", "I2", "J2", "p", "Landroid/view/View;", "a3", "()Landroid/view/View;", "setFocusedChild", "(Landroid/view/View;)V", "focusedChild", "Landroid/view/ViewTreeObserver;", "q", "Landroid/view/ViewTreeObserver;", "getAttachedViewTreeObserver", "()Landroid/view/ViewTreeObserver;", "setAttachedViewTreeObserver", "(Landroid/view/ViewTreeObserver;)V", "attachedViewTreeObserver", "Lkotlin/Function1;", "Lt4/h;", "r", "Lz30/l;", "getOnEnter", "()Lz30/l;", "onEnter", "x", "getOnExit", "onExit", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class j extends m.c implements z, ViewTreeObserver.OnGlobalFocusChangeListener {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private View focusedChild;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private ViewTreeObserver attachedViewTreeObserver;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final z30.l<t4.h, j0> onEnter = new a();

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final z30.l<t4.h, j0> onExit = new b();

    /* JADX INFO: compiled from: FocusGroupNode.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lt4/h;", "Ll30/j0;", "a", "(Lt4/h;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends u implements z30.l<t4.h, j0> {
        a() {
            super(1);
        }

        public final void a(t4.h hVar) {
            View viewG = h.g(j.this);
            if (viewG.isFocused() || viewG.hasFocus()) {
                return;
            }
            if (t4.l.b(viewG, t4.l.c(hVar.getRequestedFocusDirection()), h.f(n5.k.r(j.this).getFocusOwner(), n5.l.a(j.this), viewG))) {
                return;
            }
            hVar.a();
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(t4.h hVar) {
            a(hVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: FocusGroupNode.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lt4/h;", "Ll30/j0;", "a", "(Lt4/h;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends u implements z30.l<t4.h, j0> {
        b() {
            super(1);
        }

        public final void a(t4.h hVar) {
            View viewFindNextFocusFromRect;
            View viewG = h.g(j.this);
            if (o4.i.isViewFocusFixEnabled) {
                if (viewG.hasFocus() || viewG.isFocused()) {
                    viewG.clearFocus();
                    return;
                }
                return;
            }
            if (o4.i.isBypassUnfocusableComposeViewEnabled || !viewG.hasFocus()) {
                return;
            }
            s focusOwner = n5.k.r(j.this).getFocusOwner();
            View viewA = n5.l.a(j.this);
            if (!(viewG instanceof ViewGroup)) {
                if (!viewA.requestFocus()) {
                    throw new IllegalStateException("host view did not take focus");
                }
                return;
            }
            Rect rectF = h.f(focusOwner, viewA, viewG);
            Integer numC = t4.l.c(hVar.getRequestedFocusDirection());
            int iIntValue = numC != null ? numC.intValue() : 130;
            FocusFinder focusFinder = FocusFinder.getInstance();
            j jVar = j.this;
            if (jVar.getFocusedChild() != null) {
                kotlin.jvm.internal.s.g(viewA, "null cannot be cast to non-null type android.view.ViewGroup");
                viewFindNextFocusFromRect = focusFinder.findNextFocus((ViewGroup) viewA, jVar.getFocusedChild(), iIntValue);
            } else {
                kotlin.jvm.internal.s.g(viewA, "null cannot be cast to non-null type android.view.ViewGroup");
                viewFindNextFocusFromRect = focusFinder.findNextFocusFromRect((ViewGroup) viewA, rectF, iIntValue);
            }
            if (viewFindNextFocusFromRect == null || !h.d(viewG, viewFindNextFocusFromRect)) {
                if (!viewA.requestFocus()) {
                    throw new IllegalStateException("host view did not take focus");
                }
            } else {
                viewFindNextFocusFromRect.requestFocus(iIntValue, rectF);
                hVar.a();
            }
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(t4.h hVar) {
            a(hVar);
            return j0.f45804a;
        }
    }

    private final o0 Z2() {
        int iA = h1.a(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
        if (!getNode().getIsAttached()) {
            k5.a.c("visitLocalDescendants called on an unattached node");
        }
        m.c node = getNode();
        if ((node.getAggregateChildKindSet() & iA) != 0) {
            boolean z11 = false;
            for (m.c child = node.getChild(); child != null; child = child.getChild()) {
                if ((child.getKindSet() & iA) != 0) {
                    m.c cVarJ = child;
                    b4.c cVar = null;
                    while (cVarJ != null) {
                        if (cVarJ instanceof o0) {
                            o0 o0Var = (o0) cVarJ;
                            if (z11) {
                                return o0Var;
                            }
                            z11 = true;
                        } else if ((cVarJ.getKindSet() & iA) != 0 && (cVarJ instanceof n5.m)) {
                            int i11 = 0;
                            for (m.c delegate = ((n5.m) cVarJ).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                if ((delegate.getKindSet() & iA) != 0) {
                                    i11++;
                                    if (i11 == 1) {
                                        cVarJ = delegate;
                                    } else {
                                        if (cVar == null) {
                                            cVar = new b4.c(new m.c[16], 0);
                                        }
                                        if (cVarJ != null) {
                                            cVar.b(cVarJ);
                                            cVarJ = null;
                                        }
                                        cVar.b(delegate);
                                    }
                                }
                            }
                            if (i11 == 1) {
                            }
                        }
                        cVarJ = n5.k.j(cVar);
                    }
                }
            }
        }
        throw new IllegalStateException("Could not find focus target of embedded view wrapper");
    }

    @Override // o4.m.c
    public void I2() {
        super.I2();
        ViewTreeObserver viewTreeObserver = n5.l.a(this).getViewTreeObserver();
        this.attachedViewTreeObserver = viewTreeObserver;
        viewTreeObserver.addOnGlobalFocusChangeListener(this);
    }

    @Override // o4.m.c
    public void J2() {
        ViewTreeObserver viewTreeObserver = this.attachedViewTreeObserver;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnGlobalFocusChangeListener(this);
        }
        this.attachedViewTreeObserver = null;
        n5.l.a(this).getViewTreeObserver().removeOnGlobalFocusChangeListener(this);
        this.focusedChild = null;
        super.J2();
    }

    /* JADX INFO: renamed from: a3, reason: from getter */
    public final View getFocusedChild() {
        return this.focusedChild;
    }

    @Override // t4.z
    public void j2(v focusProperties) {
        focusProperties.j(false);
        focusProperties.p(this.onEnter);
        focusProperties.f(this.onExit);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public void onGlobalFocusChanged(View oldFocus, View newFocus) {
        if (n5.k.q(this).getOwner() == null) {
            return;
        }
        View viewG = h.g(this);
        s focusOwner = n5.k.r(this).getFocusOwner();
        q1 q1VarR = n5.k.r(this);
        boolean z11 = (oldFocus == null || kotlin.jvm.internal.s.e(oldFocus, q1VarR) || !h.d(viewG, oldFocus)) ? false : true;
        boolean z12 = (newFocus == null || kotlin.jvm.internal.s.e(newFocus, q1VarR) || !h.d(viewG, newFocus)) ? false : true;
        if (z11 && z12) {
            this.focusedChild = newFocus;
            return;
        }
        if (z12) {
            this.focusedChild = newFocus;
            o0 o0VarZ2 = Z2();
            if (o0VarZ2.d0().b()) {
                return;
            }
            q0.i(o0VarZ2);
            return;
        }
        if (!z11) {
            this.focusedChild = null;
            return;
        }
        this.focusedChild = null;
        if (Z2().d0().a()) {
            focusOwner.t(false, true, false, t4.g.INSTANCE.c());
        }
    }
}
