package il;

import al.f;
import al.g;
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

/* JADX INFO: compiled from: TwintComponentParamsMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J=\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0014\u001a\u00020\u00132\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J1\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001b¨\u0006\u001c"}, d2 = {"Lil/b;", "", "Lof/h;", "commonComponentParamsMapper", "<init>", "(Lof/h;)V", "Lof/g;", "commonComponentParams", "Lof/r;", "sessionParams", "Lof/k;", "dropInOverrideParams", "Lal/f;", "twintConfiguration", "Ldf/i;", "checkoutConfiguration", "Lil/a;", "c", "(Lof/g;Lof/r;Lof/k;Lal/f;Ldf/i;)Lil/a;", "", "a", "(Lof/r;Lal/f;)Z", "Ljava/util/Locale;", "deviceLocale", "componentSessionParams", "b", "(Ldf/i;Ljava/util/Locale;Lof/k;Lof/r;)Lil/a;", "Lof/h;", "twint_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final h commonComponentParamsMapper;

    public b(h commonComponentParamsMapper) {
        s.i(commonComponentParamsMapper, "commonComponentParamsMapper");
        this.commonComponentParamsMapper = commonComponentParamsMapper;
    }

    private final boolean a(SessionParams sessionParams, f twintConfiguration) {
        Boolean enableStoreDetails;
        if (sessionParams != null && (enableStoreDetails = sessionParams.getEnableStoreDetails()) != null) {
            return enableStoreDetails.booleanValue();
        }
        Boolean showStorePaymentField = twintConfiguration != null ? twintConfiguration.getShowStorePaymentField() : null;
        if (showStorePaymentField != null) {
            return showStorePaymentField.booleanValue();
        }
        return true;
    }

    private final TwintComponentParams c(CommonComponentParams commonComponentParams, SessionParams sessionParams, DropInOverrideParams dropInOverrideParams, f twintConfiguration, i checkoutConfiguration) {
        boolean zBooleanValue;
        df.b actionHandlingMethod;
        if (dropInOverrideParams != null) {
            zBooleanValue = dropInOverrideParams.getIsSubmitButtonVisible();
        } else {
            Boolean isSubmitButtonVisible = twintConfiguration != null ? twintConfiguration.getIsSubmitButtonVisible() : null;
            zBooleanValue = (isSubmitButtonVisible == null && (isSubmitButtonVisible = checkoutConfiguration.getIsSubmitButtonVisible()) == null) ? true : isSubmitButtonVisible.booleanValue();
        }
        boolean zA = a(sessionParams, twintConfiguration);
        if (twintConfiguration == null || (actionHandlingMethod = twintConfiguration.getActionHandlingMethod()) == null) {
            actionHandlingMethod = df.b.PREFER_NATIVE;
        }
        return new TwintComponentParams(commonComponentParams, zBooleanValue, zA, actionHandlingMethod);
    }

    public final TwintComponentParams b(i checkoutConfiguration, Locale deviceLocale, DropInOverrideParams dropInOverrideParams, SessionParams componentSessionParams) {
        s.i(checkoutConfiguration, "checkoutConfiguration");
        s.i(deviceLocale, "deviceLocale");
        CommonComponentParamsMapperData commonComponentParamsMapperDataA = this.commonComponentParamsMapper.a(checkoutConfiguration, deviceLocale, dropInOverrideParams, componentSessionParams);
        return c(commonComponentParamsMapperDataA.getCommonComponentParams(), commonComponentParamsMapperDataA.getSessionParams(), dropInOverrideParams, g.a(checkoutConfiguration), checkoutConfiguration);
    }
}
