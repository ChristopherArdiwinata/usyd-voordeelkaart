package gm;

import com.adyen.checkout.components.core.action.WeChatPaySdkData;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelbase.BaseReq;
import kotlin.Metadata;

/* JADX INFO: compiled from: WeChatPayRequestGenerator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b`\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003J\u001f\u0010\b\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lgm/b;", "Lcom/tencent/mm/opensdk/modelbase/BaseReq;", "T", "", "Lcom/adyen/checkout/components/core/action/WeChatPaySdkData;", "weChatPaySdkData", "", "callbackActivityName", "a", "(Lcom/adyen/checkout/components/core/action/WeChatPaySdkData;Ljava/lang/String;)Lcom/tencent/mm/opensdk/modelbase/BaseReq;", "wechatpay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface b<T extends BaseReq> {
    T a(WeChatPaySdkData weChatPaySdkData, String callbackActivityName);
}
