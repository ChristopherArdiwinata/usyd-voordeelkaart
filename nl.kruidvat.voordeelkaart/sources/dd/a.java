package dd;

import android.app.Application;
import androidx.view.s0;
import com.adyen.checkout.components.core.action.Action;
import com.adyen.checkout.components.core.action.AwaitAction;
import com.adyen.checkout.components.core.action.BaseThreeds2Action;
import com.adyen.checkout.components.core.action.QrCodeAction;
import com.adyen.checkout.components.core.action.RedirectAction;
import com.adyen.checkout.components.core.action.SdkAction;
import com.adyen.checkout.components.core.action.VoucherAction;
import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.threeds2.R;
import df.i;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import of.DropInOverrideParams;

/* JADX INFO: compiled from: ActionDelegateProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u000e\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Ldd/a;", "", "Lff/b;", "analyticsManager", "Lof/k;", "dropInOverrideParams", "Lxf/c;", "localeProvider", "<init>", "(Lff/b;Lof/k;Lxf/c;)V", "Lcom/adyen/checkout/components/core/action/Action;", "action", "Lmf/a;", "b", "(Lcom/adyen/checkout/components/core/action/Action;)Lmf/a;", "Ldf/i;", "checkoutConfiguration", "Landroidx/lifecycle/s0;", "savedStateHandle", "Landroid/app/Application;", "application", "Lnf/a;", "a", "(Lcom/adyen/checkout/components/core/action/Action;Ldf/i;Landroidx/lifecycle/s0;Landroid/app/Application;)Lnf/a;", "Lff/b;", "Lof/k;", "c", "Lxf/c;", "action-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ff.b analyticsManager;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final DropInOverrideParams dropInOverrideParams;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final xf.c localeProvider;

    public a(ff.b bVar, DropInOverrideParams dropInOverrideParams, xf.c localeProvider) {
        s.i(localeProvider, "localeProvider");
        this.analyticsManager = bVar;
        this.dropInOverrideParams = dropInOverrideParams;
        this.localeProvider = localeProvider;
    }

    private final mf.a<?, ?, ?> b(Action action) {
        String paymentMethodType = action.getPaymentMethodType();
        if (s.e(paymentMethodType, "twint")) {
            return new dl.a(this.analyticsManager, this.dropInOverrideParams, this.localeProvider);
        }
        if (s.e(paymentMethodType, "wechatpaySDK")) {
            return new em.a(this.analyticsManager, this.dropInOverrideParams, this.localeProvider);
        }
        throw new CheckoutException("Can't find delegate for action: " + action.getType() + " and type: " + action.getPaymentMethodType(), null, 2, null);
    }

    public final nf.a a(Action action, i checkoutConfiguration, s0 savedStateHandle, Application application) {
        mf.a<?, ?, ?> aVarB;
        s.i(action, "action");
        s.i(checkoutConfiguration, "checkoutConfiguration");
        s.i(savedStateHandle, "savedStateHandle");
        s.i(application, "application");
        if (action instanceof AwaitAction) {
            aVarB = new nd.a(this.analyticsManager, this.dropInOverrideParams, this.localeProvider);
        } else if (action instanceof QrCodeAction) {
            aVarB = new fk.a(this.analyticsManager, this.dropInOverrideParams, this.localeProvider);
        } else if (action instanceof RedirectAction) {
            aVarB = new lk.a(this.analyticsManager, this.dropInOverrideParams, this.localeProvider);
        } else if (action instanceof BaseThreeds2Action) {
            aVarB = new id.a(this.analyticsManager, this.dropInOverrideParams, this.localeProvider);
        } else if (action instanceof VoucherAction) {
            aVarB = new am.a(this.analyticsManager, this.dropInOverrideParams, this.localeProvider);
        } else {
            if (!(action instanceof SdkAction)) {
                throw new CheckoutException("Can't find delegate for action: " + action.getType(), null, 2, null);
            }
            aVarB = b(action);
        }
        return aVarB.e(checkoutConfiguration, savedStateHandle, application);
    }

    public /* synthetic */ a(ff.b bVar, DropInOverrideParams dropInOverrideParams, xf.c cVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, dropInOverrideParams, (i11 & 4) != 0 ? new xf.c() : cVar);
    }
}
