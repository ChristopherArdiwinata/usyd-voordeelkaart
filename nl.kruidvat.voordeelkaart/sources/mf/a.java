package mf;

import android.app.Application;
import androidx.fragment.app.Fragment;
import androidx.view.LifecycleOwner;
import androidx.view.g1;
import androidx.view.s0;
import ba.h;
import com.adyen.checkout.components.core.action.Action;
import com.adyen.threeds2.R;
import df.i;
import ef.a;
import ef.m;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import nf.a;
import pf.l;

/* JADX INFO: compiled from: ActionComponentProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u0003*\b\b\u0002\u0010\u0006*\u00020\u00052\b\u0012\u0004\u0012\u00028\u00000\u0007J3\u0010\u0010\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011JK\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001e\u001a\u00028\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u0018H'¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H&¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H&¢\u0006\u0004\b%\u0010$¨\u0006&"}, d2 = {"Lmf/a;", "Lef/a;", "ComponentT", "Lef/m;", "ConfigurationT", "Lnf/a;", "DelegateT", "", "Landroidx/fragment/app/Fragment;", "fragment", "Ldf/i;", "checkoutConfiguration", "Ldf/a;", "callback", "", "key", "b", "(Landroidx/fragment/app/Fragment;Ldf/i;Ldf/a;Ljava/lang/String;)Lef/a;", "Lba/h;", "savedStateRegistryOwner", "Landroidx/lifecycle/g1;", "viewModelStoreOwner", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Landroid/app/Application;", "application", "a", "(Lba/h;Landroidx/lifecycle/g1;Landroidx/lifecycle/LifecycleOwner;Landroid/app/Application;Ldf/i;Ldf/a;Ljava/lang/String;)Lef/a;", "Landroidx/lifecycle/s0;", "savedStateHandle", "e", "(Ldf/i;Landroidx/lifecycle/s0;Landroid/app/Application;)Lnf/a;", "Lcom/adyen/checkout/components/core/action/Action;", "action", "", "c", "(Lcom/adyen/checkout/components/core/action/Action;)Z", "d", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface a<ComponentT extends ef.a, ConfigurationT extends m, DelegateT extends nf.a> {

    /* JADX INFO: renamed from: mf.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ActionComponentProvider.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class C0744a {
        public static <ComponentT extends ef.a, ConfigurationT extends m, DelegateT extends nf.a> ComponentT a(a<ComponentT, ConfigurationT, DelegateT> aVar, Fragment fragment, i checkoutConfiguration, df.a callback, String str) {
            s.i(fragment, "fragment");
            s.i(checkoutConfiguration, "checkoutConfiguration");
            s.i(callback, "callback");
            LifecycleOwner viewLifecycleOwner = fragment.getViewLifecycleOwner();
            s.h(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            return (ComponentT) aVar.a(fragment, fragment, viewLifecycleOwner, l.a(fragment), checkoutConfiguration, callback, str);
        }

        public static /* synthetic */ ef.a b(a aVar, Fragment fragment, i iVar, df.a aVar2, String str, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: get");
            }
            if ((i11 & 8) != 0) {
                str = null;
            }
            return aVar.b(fragment, iVar, aVar2, str);
        }
    }

    ComponentT a(h savedStateRegistryOwner, g1 viewModelStoreOwner, LifecycleOwner lifecycleOwner, Application application, i checkoutConfiguration, df.a callback, String key);

    ComponentT b(Fragment fragment, i checkoutConfiguration, df.a callback, String key);

    boolean c(Action action);

    boolean d(Action action);

    DelegateT e(i checkoutConfiguration, s0 savedStateHandle, Application application);
}
