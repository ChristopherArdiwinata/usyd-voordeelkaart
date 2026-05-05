package ke;

import com.adyen.threeds2.R;
import df.i;
import java.util.List;
import java.util.Locale;
import ke.a;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import of.CommonComponentParams;
import of.CommonComponentParamsMapperData;
import of.DropInOverrideParams;
import of.SessionParams;
import of.h;
import pl.g;

/* JADX INFO: compiled from: BoletoComponentParamsMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011¨\u0006\u0013"}, d2 = {"Lke/c;", "", "Lof/h;", "commonComponentParamsMapper", "<init>", "(Lof/h;)V", "Ldf/i;", "checkoutConfiguration", "Ljava/util/Locale;", "deviceLocale", "Lof/k;", "dropInOverrideParams", "Lof/r;", "componentSessionParams", "Lke/b;", "a", "(Ldf/i;Ljava/util/Locale;Lof/k;Lof/r;)Lke/b;", "Lof/h;", "b", "boleto_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List<String> f44355c = u.e("BR");

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final h commonComponentParamsMapper;

    public c(h commonComponentParamsMapper) {
        s.i(commonComponentParamsMapper, "commonComponentParamsMapper");
        this.commonComponentParamsMapper = commonComponentParamsMapper;
    }

    public final BoletoComponentParams a(i checkoutConfiguration, Locale deviceLocale, DropInOverrideParams dropInOverrideParams, SessionParams componentSessionParams) {
        boolean zBooleanValue;
        Boolean isEmailVisible;
        s.i(checkoutConfiguration, "checkoutConfiguration");
        s.i(deviceLocale, "deviceLocale");
        CommonComponentParamsMapperData commonComponentParamsMapperDataA = this.commonComponentParamsMapper.a(checkoutConfiguration, deviceLocale, dropInOverrideParams, componentSessionParams);
        ge.c cVarA = ge.d.a(checkoutConfiguration);
        CommonComponentParams commonComponentParams = commonComponentParamsMapperDataA.getCommonComponentParams();
        if (dropInOverrideParams != null) {
            zBooleanValue = dropInOverrideParams.getIsSubmitButtonVisible();
        } else {
            Boolean isSubmitButtonVisible = cVarA != null ? cVarA.getIsSubmitButtonVisible() : null;
            if (isSubmitButtonVisible != null) {
                zBooleanValue = isSubmitButtonVisible.booleanValue();
            } else {
                Boolean isSubmitButtonVisible2 = checkoutConfiguration.getIsSubmitButtonVisible();
                zBooleanValue = isSubmitButtonVisible2 != null ? isSubmitButtonVisible2.booleanValue() : true;
            }
        }
        return new BoletoComponentParams(commonComponentParams, zBooleanValue, new g.FullAddress("BR", f44355c, a.C0628a.f44349a), (cVarA == null || (isEmailVisible = cVarA.getIsEmailVisible()) == null) ? false : isEmailVisible.booleanValue());
    }
}
