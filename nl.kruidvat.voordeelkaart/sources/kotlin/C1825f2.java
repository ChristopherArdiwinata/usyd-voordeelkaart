package kotlin;

import android.view.View;
import com.adyen.threeds2.R;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import w60.k;
import z30.l;

/* JADX INFO: renamed from: e9.f2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Navigation.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\bJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\b¨\u0006\u000f"}, d2 = {"Le9/f2;", "", "<init>", "()V", "Landroid/view/View;", "view", "Le9/m0;", "c", "(Landroid/view/View;)Le9/m0;", "controller", "Ll30/j0;", "h", "(Landroid/view/View;Le9/m0;)V", "d", "g", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1825f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1825f2 f25116a = new C1825f2();

    private C1825f2() {
    }

    public static final C1851m0 c(View view) {
        s.i(view, "view");
        C1851m0 c1851m0D = f25116a.d(view);
        if (c1851m0D != null) {
            return c1851m0D;
        }
        throw new IllegalStateException("View " + view + " does not have a NavController set");
    }

    private final C1851m0 d(View view) {
        return (C1851m0) k.K(k.T(k.n(view, new l() { // from class: e9.d2
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C1825f2.e((View) obj);
            }
        }), new l() { // from class: e9.e2
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C1825f2.f((View) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View e(View it) {
        s.i(it, "it");
        Object parent = it.getParent();
        if (parent instanceof View) {
            return (View) parent;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C1851m0 f(View it) {
        s.i(it, "it");
        return f25116a.g(it);
    }

    private final C1851m0 g(View view) {
        Object tag = view.getTag(C1853m2.f25189a);
        if (tag instanceof WeakReference) {
            return (C1851m0) ((WeakReference) tag).get();
        }
        if (tag instanceof C1851m0) {
            return (C1851m0) tag;
        }
        return null;
    }

    public static final void h(View view, C1851m0 controller) {
        s.i(view, "view");
        view.setTag(C1853m2.f25189a, controller);
    }
}
