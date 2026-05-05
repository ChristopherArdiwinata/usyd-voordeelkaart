package mf;

import android.app.Application;
import androidx.fragment.app.Fragment;
import androidx.view.LifecycleOwner;
import androidx.view.g1;
import ba.h;
import com.adyen.checkout.components.core.OrderRequest;
import com.adyen.checkout.components.core.PaymentMethod;
import com.adyen.threeds2.R;
import df.i;
import df.l;
import df.o;
import ef.m;
import ef.r;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: PaymentComponentProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u0003*\f\b\u0002\u0010\u0006*\u0006\u0012\u0002\b\u00030\u0005*\u000e\b\u0003\u0010\b*\b\u0012\u0004\u0012\u00028\u00020\u00072\b\u0012\u0004\u0012\u00028\u00000\tJM\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00028\u00032\u0010\b\u0002\u0010\u0013\u001a\n\u0018\u00010\u0011j\u0004\u0018\u0001`\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017Ja\u0010!\u001a\u00028\u00002\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00028\u00032\u000e\u0010\u0013\u001a\n\u0018\u00010\u0011j\u0004\u0018\u0001`\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H&¢\u0006\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lmf/c;", "Lef/r;", "ComponentT", "Lef/m;", "ConfigurationT", "Ldf/o;", "ComponentStateT", "Ldf/l;", "ComponentCallbackT", "", "Landroidx/fragment/app/Fragment;", "fragment", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "Ldf/i;", "checkoutConfiguration", "callback", "Lcom/adyen/checkout/components/core/OrderRequest;", "Lcom/adyen/checkout/components/core/Order;", "order", "", "key", "a", "(Landroidx/fragment/app/Fragment;Lcom/adyen/checkout/components/core/PaymentMethod;Ldf/i;Ldf/l;Lcom/adyen/checkout/components/core/OrderRequest;Ljava/lang/String;)Lef/r;", "Lba/h;", "savedStateRegistryOwner", "Landroidx/lifecycle/g1;", "viewModelStoreOwner", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Landroid/app/Application;", "application", "componentCallback", "d", "(Lba/h;Landroidx/lifecycle/g1;Landroidx/lifecycle/LifecycleOwner;Lcom/adyen/checkout/components/core/PaymentMethod;Ldf/i;Landroid/app/Application;Ldf/l;Lcom/adyen/checkout/components/core/OrderRequest;Ljava/lang/String;)Lef/r;", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface c<ComponentT extends r, ConfigurationT extends m, ComponentStateT extends o<?>, ComponentCallbackT extends l<ComponentStateT>> {

    /* JADX INFO: compiled from: PaymentComponentProvider.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {
        public static <ComponentT extends r, ConfigurationT extends m, ComponentStateT extends o<?>, ComponentCallbackT extends l<ComponentStateT>> ComponentT a(c<ComponentT, ConfigurationT, ComponentStateT, ComponentCallbackT> cVar, Fragment fragment, PaymentMethod paymentMethod, i checkoutConfiguration, ComponentCallbackT callback, OrderRequest orderRequest, String str) {
            s.i(fragment, "fragment");
            s.i(paymentMethod, "paymentMethod");
            s.i(checkoutConfiguration, "checkoutConfiguration");
            s.i(callback, "callback");
            LifecycleOwner viewLifecycleOwner = fragment.getViewLifecycleOwner();
            s.h(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            return (ComponentT) cVar.d(fragment, fragment, viewLifecycleOwner, paymentMethod, checkoutConfiguration, pf.l.a(fragment), callback, orderRequest, str);
        }

        public static /* synthetic */ r b(c cVar, Fragment fragment, PaymentMethod paymentMethod, i iVar, l lVar, OrderRequest orderRequest, String str, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: get");
            }
            if ((i11 & 16) != 0) {
                orderRequest = null;
            }
            if ((i11 & 32) != 0) {
                str = null;
            }
            return cVar.a(fragment, paymentMethod, iVar, lVar, orderRequest, str);
        }
    }

    ComponentT a(Fragment fragment, PaymentMethod paymentMethod, i checkoutConfiguration, ComponentCallbackT callback, OrderRequest order, String key);

    ComponentT d(h savedStateRegistryOwner, g1 viewModelStoreOwner, LifecycleOwner lifecycleOwner, PaymentMethod paymentMethod, i checkoutConfiguration, Application application, ComponentCallbackT componentCallback, OrderRequest order, String key);
}
