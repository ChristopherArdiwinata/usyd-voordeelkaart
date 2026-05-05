package xc;

import com.adyen.threeds2.R;
import df.i;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import of.CommonComponentParams;
import of.CommonComponentParamsMapperData;
import of.DropInOverrideParams;
import of.SessionParams;
import of.h;
import pl.g;
import tc.a;
import xc.e;

/* JADX INFO: compiled from: ACHDirectDebitComponentParamsMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u001a2\u00020\u0001:\u0001\u0015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J=\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0015\u001a\u00020\u0014*\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J1\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001c¨\u0006\u001d"}, d2 = {"Lxc/b;", "", "Lof/h;", "commonComponentParamsMapper", "<init>", "(Lof/h;)V", "Lof/g;", "commonComponentParams", "Lof/r;", "sessionParams", "Lof/k;", "dropInOverrideParams", "Ltc/d;", "achDirectDebitConfiguration", "Ldf/i;", "checkoutConfiguration", "Lxc/a;", "c", "(Lof/g;Lof/r;Lof/k;Ltc/d;Ldf/i;)Lxc/a;", "Ltc/a;", "Lpl/g;", "a", "(Ltc/a;)Lpl/g;", "Ljava/util/Locale;", "deviceLocale", "componentSessionParams", "b", "(Ldf/i;Ljava/util/Locale;Lof/k;Lof/r;)Lxc/a;", "Lof/h;", "ach_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List<String> f86825c = u.q("US", "PR");

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final h commonComponentParamsMapper;

    public b(h commonComponentParamsMapper) {
        s.i(commonComponentParamsMapper, "commonComponentParamsMapper");
        this.commonComponentParamsMapper = commonComponentParamsMapper;
    }

    private final g a(tc.a aVar) {
        if (aVar instanceof a.b) {
            return g.c.f61626a;
        }
        if (aVar instanceof a.FullAddress) {
            return new g.FullAddress(null, ((a.FullAddress) aVar).a(), e.a.f86839a, 1, null);
        }
        throw new NoWhenBranchMatchedException();
    }

    private final ACHDirectDebitComponentParams c(CommonComponentParams commonComponentParams, SessionParams sessionParams, DropInOverrideParams dropInOverrideParams, tc.d achDirectDebitConfiguration, i checkoutConfiguration) {
        boolean zBooleanValue;
        g fullAddress;
        Boolean enableStoreDetails;
        tc.a addressConfiguration;
        boolean zBooleanValue2 = true;
        if (dropInOverrideParams != null) {
            zBooleanValue = dropInOverrideParams.getIsSubmitButtonVisible();
        } else {
            Boolean isSubmitButtonVisible = achDirectDebitConfiguration != null ? achDirectDebitConfiguration.getIsSubmitButtonVisible() : null;
            zBooleanValue = (isSubmitButtonVisible == null && (isSubmitButtonVisible = checkoutConfiguration.getIsSubmitButtonVisible()) == null) ? true : isSubmitButtonVisible.booleanValue();
        }
        if (achDirectDebitConfiguration == null || (addressConfiguration = achDirectDebitConfiguration.getAddressConfiguration()) == null || (fullAddress = a(addressConfiguration)) == null) {
            fullAddress = new g.FullAddress(null, f86825c, e.a.f86839a, 1, null);
        }
        if (sessionParams == null || (enableStoreDetails = sessionParams.getEnableStoreDetails()) == null) {
            Boolean isStorePaymentFieldVisible = achDirectDebitConfiguration != null ? achDirectDebitConfiguration.getIsStorePaymentFieldVisible() : null;
            if (isStorePaymentFieldVisible != null) {
                zBooleanValue2 = isStorePaymentFieldVisible.booleanValue();
            }
        } else {
            zBooleanValue2 = enableStoreDetails.booleanValue();
        }
        return new ACHDirectDebitComponentParams(commonComponentParams, zBooleanValue, fullAddress, zBooleanValue2);
    }

    public final ACHDirectDebitComponentParams b(i checkoutConfiguration, Locale deviceLocale, DropInOverrideParams dropInOverrideParams, SessionParams componentSessionParams) {
        s.i(checkoutConfiguration, "checkoutConfiguration");
        s.i(deviceLocale, "deviceLocale");
        CommonComponentParamsMapperData commonComponentParamsMapperDataA = this.commonComponentParamsMapper.a(checkoutConfiguration, deviceLocale, dropInOverrideParams, componentSessionParams);
        return c(commonComponentParamsMapperDataA.getCommonComponentParams(), commonComponentParamsMapperDataA.getSessionParams(), dropInOverrideParams, tc.e.a(checkoutConfiguration), checkoutConfiguration);
    }
}
