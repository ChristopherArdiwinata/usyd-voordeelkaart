package sh;

import com.adyen.checkout.components.core.PaymentMethod;
import com.adyen.threeds2.R;
import df.i;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import of.CommonComponentParams;
import of.CommonComponentParamsMapperData;
import of.DropInOverrideParams;
import of.SessionParams;
import of.h;
import ph.c;
import ph.d;

/* JADX INFO: compiled from: InstantComponentParamsMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J9\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lsh/b;", "", "Lof/h;", "commonComponentParamsMapper", "<init>", "(Lof/h;)V", "Ldf/i;", "checkoutConfiguration", "Ljava/util/Locale;", "deviceLocale", "Lof/k;", "dropInOverrideParams", "Lof/r;", "componentSessionParams", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "Lsh/a;", "a", "(Ldf/i;Ljava/util/Locale;Lof/k;Lof/r;Lcom/adyen/checkout/components/core/PaymentMethod;)Lsh/a;", "Lof/h;", "instant_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final h commonComponentParamsMapper;

    public b(h commonComponentParamsMapper) {
        s.i(commonComponentParamsMapper, "commonComponentParamsMapper");
        this.commonComponentParamsMapper = commonComponentParamsMapper;
    }

    public final InstantComponentParams a(i checkoutConfiguration, Locale deviceLocale, DropInOverrideParams dropInOverrideParams, SessionParams componentSessionParams, PaymentMethod paymentMethod) {
        c cVarB;
        df.b actionHandlingMethod;
        s.i(checkoutConfiguration, "checkoutConfiguration");
        s.i(deviceLocale, "deviceLocale");
        s.i(paymentMethod, "paymentMethod");
        CommonComponentParamsMapperData commonComponentParamsMapperDataA = this.commonComponentParamsMapper.a(checkoutConfiguration, deviceLocale, dropInOverrideParams, componentSessionParams);
        String type = paymentMethod.getType();
        if (type == null || (cVarB = d.a(checkoutConfiguration, type)) == null) {
            cVarB = d.b(checkoutConfiguration, null, 1, null);
        }
        CommonComponentParams commonComponentParams = commonComponentParamsMapperDataA.getCommonComponentParams();
        if (cVarB == null || (actionHandlingMethod = cVarB.getActionHandlingMethod()) == null) {
            actionHandlingMethod = df.b.PREFER_NATIVE;
        }
        return new InstantComponentParams(commonComponentParams, actionHandlingMethod);
    }
}
