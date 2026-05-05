package ch;

import com.adyen.threeds2.R;
import df.i;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import of.CommonComponentParams;
import of.DropInOverrideParams;
import of.SessionParams;
import of.h;
import xg.e;
import xg.f;

/* JADX INFO: compiled from: GiftCardComponentParamsMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lch/b;", "", "Lof/h;", "commonComponentParamsMapper", "<init>", "(Lof/h;)V", "Ldf/i;", "checkoutConfiguration", "Ljava/util/Locale;", "deviceLocale", "Lof/k;", "dropInOverrideParams", "Lof/r;", "componentSessionParams", "Lch/a;", "a", "(Ldf/i;Ljava/util/Locale;Lof/k;Lof/r;)Lch/a;", "Lof/h;", "giftcard_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final h commonComponentParamsMapper;

    public b(h commonComponentParamsMapper) {
        s.i(commonComponentParamsMapper, "commonComponentParamsMapper");
        this.commonComponentParamsMapper = commonComponentParamsMapper;
    }

    public final GiftCardComponentParams a(i checkoutConfiguration, Locale deviceLocale, DropInOverrideParams dropInOverrideParams, SessionParams componentSessionParams) {
        boolean zBooleanValue;
        Boolean isPinRequired;
        s.i(checkoutConfiguration, "checkoutConfiguration");
        s.i(deviceLocale, "deviceLocale");
        CommonComponentParams commonComponentParams = this.commonComponentParamsMapper.a(checkoutConfiguration, deviceLocale, dropInOverrideParams, componentSessionParams).getCommonComponentParams();
        e eVarA = f.a(checkoutConfiguration);
        boolean zBooleanValue2 = true;
        if (dropInOverrideParams != null) {
            zBooleanValue = dropInOverrideParams.getIsSubmitButtonVisible();
        } else {
            Boolean isSubmitButtonVisible = eVarA != null ? eVarA.getIsSubmitButtonVisible() : null;
            if (isSubmitButtonVisible != null) {
                zBooleanValue = isSubmitButtonVisible.booleanValue();
            } else {
                Boolean isSubmitButtonVisible2 = checkoutConfiguration.getIsSubmitButtonVisible();
                zBooleanValue = isSubmitButtonVisible2 != null ? isSubmitButtonVisible2.booleanValue() : true;
            }
        }
        if (eVarA != null && (isPinRequired = eVarA.getIsPinRequired()) != null) {
            zBooleanValue2 = isPinRequired.booleanValue();
        }
        return new GiftCardComponentParams(commonComponentParams, zBooleanValue, zBooleanValue2, false);
    }
}
