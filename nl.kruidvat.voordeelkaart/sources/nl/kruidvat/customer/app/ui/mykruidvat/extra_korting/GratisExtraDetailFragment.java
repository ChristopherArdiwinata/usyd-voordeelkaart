package nl.kruidvat.customer.app.ui.mykruidvat.extra_korting;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import com.adyen.threeds2.R;
import kotlin.C1424e;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import nl.kruidvat.customer.app.ui.mykruidvat.extra_korting.GratisExtraDetailFragment;
import o4.m;
import t2.x3;
import z30.a;
import z30.p;
import zc0.g;

/* JADX INFO: compiled from: GratisExtraDetailFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\f"}, d2 = {"Lnl/kruidvat/customer/app/ui/mykruidvat/extra_korting/GratisExtraDetailFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class GratisExtraDetailFragment extends Fragment {
    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 v(final GratisExtraDetailFragment gratisExtraDetailFragment, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(2057709081, i11, -1, "nl.kruidvat.customer.app.ui.mykruidvat.extra_korting.GratisExtraDetailFragment.onCreateView.<anonymous>.<anonymous> (GratisExtraDetailFragment.kt:22)");
            }
            m mVarF = x3.f(m.INSTANCE, 0.0f, 1, null);
            boolean zG = interfaceC3901q.G(gratisExtraDetailFragment);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new a() { // from class: zc0.b
                    @Override // z30.a
                    public final Object invoke() {
                        return GratisExtraDetailFragment.w(this.f92953a);
                    }
                };
                interfaceC3901q.w(objE);
            }
            g.e(mVarF, (a) objE, interfaceC3901q, 6, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 w(GratisExtraDetailFragment gratisExtraDetailFragment) {
        androidx.navigation.fragment.a.a(gratisExtraDetailFragment).V();
        return j0.f45804a;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        s.i(inflater, "inflater");
        Context contextRequireContext = requireContext();
        s.h(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        C1424e.e(composeView, h4.m.c(2057709081, true, new p() { // from class: zc0.a
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return GratisExtraDetailFragment.v(this.f92952a, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
            }
        }));
        return composeView;
    }
}
