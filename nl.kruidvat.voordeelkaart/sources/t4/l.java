package t4;

import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import com.adyen.threeds2.R;
import f5.a;
import kotlin.Metadata;
import t4.g;

/* JADX INFO: compiled from: FocusInteropUtils.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0005\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0000*\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\b\u001a\u0004\u0018\u00010\u0002*\u00020\u0007H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001b\u0010\u0011\u001a\u00020\u0010*\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a'\u0010\u0017\u001a\u00020\u0016*\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\"\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001a\"\u0014\u0010\u001d\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001c¨\u0006\u001e"}, d2 = {"", "androidDirection", "Lt4/g;", "d", "(I)Lt4/g;", "c", "(I)Ljava/lang/Integer;", "Lf5/b;", "e", "(Landroid/view/KeyEvent;)Lt4/g;", "androidLayoutDirection", "Ll6/u;", "f", "(I)Ll6/u;", "Landroid/view/View;", "view", "Lu4/g;", "a", "(Landroid/view/View;Landroid/view/View;)Lu4/g;", "direction", "Landroid/graphics/Rect;", "rect", "", "b", "(Landroid/view/View;Ljava/lang/Integer;Landroid/graphics/Rect;)Z", "", "[I", "tempCoordinates", "Landroid/graphics/Rect;", "tempRect", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f70953a = new int[2];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Rect f70954b = new Rect();

    public static final u4.g a(View view, View view2) {
        int[] iArr = f70953a;
        view.getLocationInWindow(iArr);
        int i11 = iArr[0];
        int i12 = iArr[1];
        view2.getLocationInWindow(iArr);
        float f11 = i11 - iArr[0];
        float f12 = i12 - iArr[1];
        Rect rect = f70954b;
        view.getFocusedRect(rect);
        int i13 = rect.left;
        return new u4.g(i13 + f11, rect.top + f12, f11 + i13 + rect.width(), f12 + rect.top + rect.height());
    }

    public static final boolean b(View view, Integer num, Rect rect) {
        if (num == null) {
            return view.requestFocus();
        }
        if (!(view instanceof ViewGroup)) {
            return view.requestFocus(num.intValue(), rect);
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.isFocused()) {
            return true;
        }
        if (viewGroup.isFocusable() && !viewGroup.hasFocus()) {
            return viewGroup.requestFocus(num.intValue(), rect);
        }
        if (view instanceof androidx.compose.ui.platform.r) {
            return ((androidx.compose.ui.platform.r) view).requestFocus(num.intValue(), rect);
        }
        if (rect != null) {
            View viewFindNextFocusFromRect = FocusFinder.getInstance().findNextFocusFromRect(viewGroup, rect, num.intValue());
            return viewFindNextFocusFromRect != null ? viewFindNextFocusFromRect.requestFocus(num.intValue(), rect) : viewGroup.requestFocus(num.intValue(), rect);
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(viewGroup, viewGroup.hasFocus() ? viewGroup.findFocus() : null, num.intValue());
        return viewFindNextFocus != null ? viewFindNextFocus.requestFocus(num.intValue()) : view.requestFocus(num.intValue());
    }

    public static final Integer c(int i11) {
        g.Companion companion = g.INSTANCE;
        if (g.l(i11, companion.h())) {
            return 33;
        }
        if (g.l(i11, companion.a())) {
            return 130;
        }
        if (g.l(i11, companion.d())) {
            return 17;
        }
        if (g.l(i11, companion.g())) {
            return 66;
        }
        if (g.l(i11, companion.e())) {
            return 2;
        }
        return g.l(i11, companion.f()) ? 1 : null;
    }

    public static final g d(int i11) {
        if (i11 == 1) {
            return g.i(g.INSTANCE.f());
        }
        if (i11 == 2) {
            return g.i(g.INSTANCE.e());
        }
        if (i11 == 17) {
            return g.i(g.INSTANCE.d());
        }
        if (i11 == 33) {
            return g.i(g.INSTANCE.h());
        }
        if (i11 == 66) {
            return g.i(g.INSTANCE.g());
        }
        if (i11 != 130) {
            return null;
        }
        return g.i(g.INSTANCE.a());
    }

    public static final g e(KeyEvent keyEvent) {
        long jA = f5.d.a(keyEvent);
        a.Companion companion = f5.a.INSTANCE;
        if (f5.a.G(jA, companion.u())) {
            return g.i(g.INSTANCE.f());
        }
        if (f5.a.G(jA, companion.t())) {
            return g.i(g.INSTANCE.e());
        }
        if (f5.a.G(jA, companion.A())) {
            return g.i(f5.d.f(keyEvent) ? g.INSTANCE.f() : g.INSTANCE.e());
        }
        if (f5.a.G(jA, companion.l())) {
            return g.i(g.INSTANCE.g());
        }
        if (f5.a.G(jA, companion.k())) {
            return g.i(g.INSTANCE.d());
        }
        if (f5.a.G(jA, companion.m()) || f5.a.G(jA, companion.x())) {
            return g.i(g.INSTANCE.h());
        }
        if (f5.a.G(jA, companion.j()) || f5.a.G(jA, companion.w())) {
            return g.i(g.INSTANCE.a());
        }
        if (f5.a.G(jA, companion.i()) || f5.a.G(jA, companion.n()) || f5.a.G(jA, companion.v())) {
            return g.i(g.INSTANCE.b());
        }
        if (f5.a.G(jA, companion.b()) || f5.a.G(jA, companion.o())) {
            return g.i(g.INSTANCE.c());
        }
        return null;
    }

    public static final l6.u f(int i11) {
        if (i11 == 0) {
            return l6.u.Ltr;
        }
        if (i11 != 1) {
            return null;
        }
        return l6.u.Rtl;
    }
}
