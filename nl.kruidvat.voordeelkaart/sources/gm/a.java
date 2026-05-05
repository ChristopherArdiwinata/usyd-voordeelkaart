package gm;

import com.adyen.checkout.components.core.action.WeChatPaySdkData;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelpay.PayReq;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: WeChatPayRequestGenerator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lgm/a;", "Lgm/b;", "Lcom/tencent/mm/opensdk/modelpay/PayReq;", "<init>", "()V", "Lcom/adyen/checkout/components/core/action/WeChatPaySdkData;", "weChatPaySdkData", "", "callbackActivityName", "b", "(Lcom/adyen/checkout/components/core/action/WeChatPaySdkData;Ljava/lang/String;)Lcom/tencent/mm/opensdk/modelpay/PayReq;", "wechatpay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a implements b<PayReq> {
    @Override // gm.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PayReq a(WeChatPaySdkData weChatPaySdkData, String callbackActivityName) {
        s.i(weChatPaySdkData, "weChatPaySdkData");
        s.i(callbackActivityName, "callbackActivityName");
        PayReq payReq = new PayReq();
        payReq.appId = weChatPaySdkData.getAppid();
        payReq.partnerId = weChatPaySdkData.getPartnerid();
        payReq.prepayId = weChatPaySdkData.getPrepayid();
        payReq.packageValue = weChatPaySdkData.getPackageValue();
        payReq.nonceStr = weChatPaySdkData.getNoncestr();
        payReq.timeStamp = weChatPaySdkData.getTimestamp();
        payReq.sign = weChatPaySdkData.getSign();
        PayReq.Options options = new PayReq.Options();
        payReq.options = options;
        options.callbackClassName = callbackActivityName;
        return payReq;
    }
}
