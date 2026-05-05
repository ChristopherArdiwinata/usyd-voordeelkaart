package dm;

import android.app.Application;
import com.adyen.checkout.components.core.PaymentMethod;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import df.i;
import df.k;
import ef.u;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: WeChatPayProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Ldm/b;", "Lef/u;", "", "<init>", "()V", "Landroid/app/Application;", "applicationContext", "", "a", "(Landroid/app/Application;)Z", "application", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "Ldf/i;", "checkoutConfiguration", "Ldf/k;", "callback", "Ll30/j0;", "b", "(Landroid/app/Application;Lcom/adyen/checkout/components/core/PaymentMethod;Ldf/i;Ldf/k;)V", "wechatpay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b implements u<Object> {
    private final boolean a(Application applicationContext) {
        IWXAPI iwxapiCreateWXAPI = WXAPIFactory.createWXAPI(applicationContext, null, true);
        boolean zIsWXAppInstalled = iwxapiCreateWXAPI.isWXAppInstalled();
        boolean z11 = 570425345 <= iwxapiCreateWXAPI.getWXAppSupportAPI();
        iwxapiCreateWXAPI.detach();
        return zIsWXAppInstalled && z11;
    }

    @Override // ef.u
    public void b(Application application, PaymentMethod paymentMethod, i checkoutConfiguration, k callback) {
        s.i(application, "application");
        s.i(paymentMethod, "paymentMethod");
        s.i(checkoutConfiguration, "checkoutConfiguration");
        s.i(callback, "callback");
        callback.g(a(application), paymentMethod);
    }
}
