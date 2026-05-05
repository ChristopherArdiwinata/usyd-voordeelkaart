package androidx.view;

import android.view.View;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import r7.b;
import y8.c;

/* JADX INFO: renamed from: androidx.lifecycle.i1, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: compiled from: ViewTreeViewModelStoreOwner.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroid/view/View;", "Landroidx/lifecycle/g1;", "viewModelStoreOwner", "Ll30/j0;", "b", "(Landroid/view/View;Landroidx/lifecycle/g1;)V", "a", "(Landroid/view/View;)Landroidx/lifecycle/g1;", "lifecycle-viewmodel"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1402i1 {
    public static final g1 a(View view) {
        s.i(view, "<this>");
        while (view != null) {
            Object tag = view.getTag(c.f90205a);
            g1 g1Var = tag instanceof g1 ? (g1) tag : null;
            if (g1Var != null) {
                return g1Var;
            }
            Object objA = b.a(view);
            view = objA instanceof View ? (View) objA : null;
        }
        return null;
    }

    public static final void b(View view, g1 g1Var) {
        s.i(view, "<this>");
        view.setTag(c.f90205a, g1Var);
    }
}
