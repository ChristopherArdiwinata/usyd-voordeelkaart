package kh;

import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.components.core.Configuration;
import com.adyen.checkout.components.core.PaymentMethod;
import com.adyen.checkout.core.Environment;
import com.adyen.checkout.core.exception.ComponentException;
import com.adyen.checkout.googlepay.MerchantInfo;
import com.adyen.checkout.googlepay.ShippingAddressParameters;
import com.adyen.threeds2.R;
import gh.i;
import gh.j;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import of.CommonComponentParams;
import of.CommonComponentParamsMapperData;
import of.DropInOverrideParams;
import of.SessionParams;
import of.h;
import sf.b;
import x60.r;

/* JADX INFO: compiled from: GooglePayComponentParamsMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u001a2\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0015\u001a\u00020\u0014*\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00140\u0017*\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u0017*\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00172\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001e\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001f\u0010 J!\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b$\u0010%J9\u0010,\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010'\u001a\u00020&2\b\u0010)\u001a\u0004\u0018\u00010(2\b\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010.¨\u0006/"}, d2 = {"Lkh/b;", "", "Lof/h;", "commonComponentParamsMapper", "<init>", "(Lof/h;)V", "Lof/g;", "commonComponentParams", "Lgh/i;", "googlePayConfiguration", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "Ldf/i;", "checkoutConfiguration", "Lkh/a;", "h", "(Lof/g;Lgh/i;Lcom/adyen/checkout/components/core/PaymentMethod;Ldf/i;)Lkh/a;", "", "i", "(Lof/g;Lgh/i;Ldf/i;)Z", "", "e", "(Lgh/i;Lcom/adyen/checkout/components/core/PaymentMethod;)Ljava/lang/String;", "", "a", "(Lgh/i;)Ljava/util/List;", "b", "(Lgh/i;Lcom/adyen/checkout/components/core/PaymentMethod;)Ljava/util/List;", "c", "(Lcom/adyen/checkout/components/core/PaymentMethod;)Ljava/util/List;", "brand", "f", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/adyen/checkout/core/Environment;", "environment", "", "d", "(Lcom/adyen/checkout/core/Environment;Lgh/i;)I", "Ljava/util/Locale;", "deviceLocale", "Lof/k;", "dropInOverrideParams", "Lof/r;", "componentSessionParams", "g", "(Ldf/i;Ljava/util/Locale;Lof/k;Lof/r;Lcom/adyen/checkout/components/core/PaymentMethod;)Lkh/a;", "Lof/h;", "googlepay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Amount f44676c = new Amount("USD", 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final h commonComponentParamsMapper;

    public b(h commonComponentParamsMapper) {
        s.i(commonComponentParamsMapper, "commonComponentParamsMapper");
        this.commonComponentParamsMapper = commonComponentParamsMapper;
    }

    private final List<String> a(i iVar) {
        List<String> listE;
        return (iVar == null || (listE = iVar.e()) == null) ? gh.a.f32386a.a() : listE;
    }

    private final List<String> b(i iVar, PaymentMethod paymentMethod) {
        List<String> listF;
        if (iVar != null && (listF = iVar.f()) != null) {
            return listF;
        }
        List<String> listC = c(paymentMethod);
        return listC == null ? gh.b.f32388a.a() : listC;
    }

    private final List<String> c(PaymentMethod paymentMethod) {
        List<String> brands = paymentMethod.getBrands();
        if (brands == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : brands) {
            String strF = f(str);
            if (strF == null) {
                sf.a aVar = sf.a.ERROR;
                b.Companion companion = sf.b.INSTANCE;
                if (companion.a().b(aVar)) {
                    String name = b.class.getName();
                    s.f(name);
                    String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                    if (strC1.length() != 0) {
                        name = r.I0(strC1, "Kt");
                    }
                    sf.b bVarA = companion.a();
                    bVarA.a(aVar, "CO." + name, "skipping brand " + str + ", as it is not an allowed card network.", null);
                }
            }
            if (strF != null) {
                arrayList.add(strF);
            }
        }
        return arrayList;
    }

    private final int d(Environment environment, i googlePayConfiguration) {
        return (googlePayConfiguration != null ? googlePayConfiguration.getGooglePayEnvironment() : null) != null ? googlePayConfiguration.getGooglePayEnvironment().intValue() : s.e(environment, Environment.f13461d) ? 3 : 1;
    }

    private final String e(i iVar, PaymentMethod paymentMethod) {
        String merchantAccount;
        if (iVar != null && (merchantAccount = iVar.getMerchantAccount()) != null) {
            return merchantAccount;
        }
        Configuration configuration = paymentMethod.getConfiguration();
        String gatewayMerchantId = configuration != null ? configuration.getGatewayMerchantId() : null;
        if (gatewayMerchantId != null) {
            return gatewayMerchantId;
        }
        throw new ComponentException("GooglePay merchantAccount not found. Update your API version or pass it manually inside your GooglePayConfiguration", null, 2, null);
    }

    private final String f(String brand) {
        if (s.e(brand, "mc")) {
            return "MASTERCARD";
        }
        List<String> listA = gh.b.f32388a.a();
        Locale locale = Locale.ROOT;
        String upperCase = brand.toUpperCase(locale);
        s.h(upperCase, "toUpperCase(...)");
        if (!listA.contains(upperCase)) {
            return null;
        }
        String upperCase2 = brand.toUpperCase(locale);
        s.h(upperCase2, "toUpperCase(...)");
        return upperCase2;
    }

    private final GooglePayComponentParams h(CommonComponentParams commonComponentParams, i googlePayConfiguration, PaymentMethod paymentMethod, df.i checkoutConfiguration) {
        String totalPriceStatus;
        Boolean isBillingAddressRequired;
        Boolean isShippingAddressRequired;
        Boolean isExistingPaymentMethodRequired;
        Boolean isEmailRequired;
        Boolean isAllowPrepaidCards;
        Amount amount = commonComponentParams.getAmount();
        if (amount == null) {
            amount = f44676c;
        }
        Amount amount2 = amount;
        boolean zI = i(commonComponentParams, googlePayConfiguration, checkoutConfiguration);
        String strE = e(googlePayConfiguration, paymentMethod);
        List<String> listA = a(googlePayConfiguration);
        List<String> listB = b(googlePayConfiguration, paymentMethod);
        List<String> listG = googlePayConfiguration != null ? googlePayConfiguration.g() : null;
        List<String> listK = googlePayConfiguration != null ? googlePayConfiguration.k() : null;
        int iD = d(commonComponentParams.getEnvironment(), googlePayConfiguration);
        if (googlePayConfiguration == null || (totalPriceStatus = googlePayConfiguration.getTotalPriceStatus()) == null) {
            totalPriceStatus = "FINAL";
        }
        String str = totalPriceStatus;
        String countryCode = googlePayConfiguration != null ? googlePayConfiguration.getCountryCode() : null;
        MerchantInfo merchantInfo = googlePayConfiguration != null ? googlePayConfiguration.getMerchantInfo() : null;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = (googlePayConfiguration == null || (isAllowPrepaidCards = googlePayConfiguration.getIsAllowPrepaidCards()) == null) ? false : isAllowPrepaidCards.booleanValue();
        Boolean isAllowCreditCards = googlePayConfiguration != null ? googlePayConfiguration.getIsAllowCreditCards() : null;
        Boolean isAssuranceDetailsRequired = googlePayConfiguration != null ? googlePayConfiguration.getIsAssuranceDetailsRequired() : null;
        boolean zBooleanValue3 = (googlePayConfiguration == null || (isEmailRequired = googlePayConfiguration.getIsEmailRequired()) == null) ? false : isEmailRequired.booleanValue();
        boolean zBooleanValue4 = (googlePayConfiguration == null || (isExistingPaymentMethodRequired = googlePayConfiguration.getIsExistingPaymentMethodRequired()) == null) ? false : isExistingPaymentMethodRequired.booleanValue();
        boolean zBooleanValue5 = (googlePayConfiguration == null || (isShippingAddressRequired = googlePayConfiguration.getIsShippingAddressRequired()) == null) ? false : isShippingAddressRequired.booleanValue();
        ShippingAddressParameters shippingAddressParameters = googlePayConfiguration != null ? googlePayConfiguration.getShippingAddressParameters() : null;
        if (googlePayConfiguration != null && (isBillingAddressRequired = googlePayConfiguration.getIsBillingAddressRequired()) != null) {
            zBooleanValue = isBillingAddressRequired.booleanValue();
        }
        return new GooglePayComponentParams(commonComponentParams, amount2, zI, strE, iD, str, countryCode, merchantInfo, listA, listB, listG, listK, zBooleanValue2, isAllowCreditCards, isAssuranceDetailsRequired, zBooleanValue3, zBooleanValue4, zBooleanValue5, shippingAddressParameters, zBooleanValue, googlePayConfiguration != null ? googlePayConfiguration.getBillingAddressParameters() : null, googlePayConfiguration != null ? googlePayConfiguration.getCheckoutOption() : null, googlePayConfiguration != null ? googlePayConfiguration.getGooglePayButtonStyling() : null);
    }

    private final boolean i(CommonComponentParams commonComponentParams, i googlePayConfiguration, df.i checkoutConfiguration) {
        Boolean isSubmitButtonVisible;
        if (commonComponentParams.getIsCreatedByDropIn()) {
            return false;
        }
        if (googlePayConfiguration != null && (isSubmitButtonVisible = googlePayConfiguration.getIsSubmitButtonVisible()) != null) {
            return isSubmitButtonVisible.booleanValue();
        }
        Boolean isSubmitButtonVisible2 = checkoutConfiguration.getIsSubmitButtonVisible();
        if (isSubmitButtonVisible2 != null) {
            return isSubmitButtonVisible2.booleanValue();
        }
        return false;
    }

    public final GooglePayComponentParams g(df.i checkoutConfiguration, Locale deviceLocale, DropInOverrideParams dropInOverrideParams, SessionParams componentSessionParams, PaymentMethod paymentMethod) {
        s.i(checkoutConfiguration, "checkoutConfiguration");
        s.i(deviceLocale, "deviceLocale");
        s.i(paymentMethod, "paymentMethod");
        CommonComponentParamsMapperData commonComponentParamsMapperDataA = this.commonComponentParamsMapper.a(checkoutConfiguration, deviceLocale, dropInOverrideParams, componentSessionParams);
        return h(commonComponentParamsMapperDataA.getCommonComponentParams(), j.a(checkoutConfiguration), paymentMethod, checkoutConfiguration);
    }
}
