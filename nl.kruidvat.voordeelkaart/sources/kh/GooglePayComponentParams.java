package kh;

import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.core.Environment;
import com.adyen.checkout.googlepay.BillingAddressParameters;
import com.adyen.checkout.googlepay.MerchantInfo;
import com.adyen.checkout.googlepay.ShippingAddressParameters;
import com.adyen.threeds2.R;
import gh.GooglePayButtonStyling;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import of.AnalyticsParams;
import of.CommonComponentParams;
import of.j;

/* JADX INFO: renamed from: kh.a, reason: from toString */
/* JADX INFO: compiled from: GooglePayComponentParams.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b8\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\b\u0018\u00002\u00020\u00012\u00020\u0002Bë\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\u0011\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\u0011\u0012\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0011\u0012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0011\u0012\u0006\u0010\u0016\u001a\u00020\u0007\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u0019\u001a\u00020\u0007\u0012\u0006\u0010\u001a\u001a\u00020\u0007\u0012\u0006\u0010\u001b\u001a\u00020\u0007\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\u0006\u0010\u001e\u001a\u00020\u0007\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\b\u0010!\u001a\u0004\u0018\u00010\t\u0012\b\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b(\u0010)J\u001a\u0010+\u001a\u00020\u00072\b\u0010*\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010'R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b1\u0010:\u001a\u0004\b;\u0010)R\u0017\u0010\r\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b<\u00108\u001a\u0004\b=\u0010'R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b>\u00108\u001a\u0004\b?\u0010'R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\u00118\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\b<\u0010FR\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\u00118\u0006¢\u0006\f\n\u0004\bG\u0010E\u001a\u0004\b>\u0010FR\u001f\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bH\u0010E\u001a\u0004\bD\u0010FR\u001f\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bI\u0010E\u001a\u0004\bH\u0010FR\u0017\u0010\u0016\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b?\u00104\u001a\u0004\bJ\u00106R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b9\u0010K\u001a\u0004\bL\u0010MR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\bN\u0010K\u001a\u0004\bO\u0010MR\u0017\u0010\u0019\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b;\u00104\u001a\u0004\bP\u00106R\u0017\u0010\u001a\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\bB\u00104\u001a\u0004\bQ\u00106R\u0017\u0010\u001b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\bR\u00104\u001a\u0004\bS\u00106R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006¢\u0006\f\n\u0004\b=\u0010T\u001a\u0004\bR\u0010UR\u0017\u0010\u001e\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\bL\u00104\u001a\u0004\bV\u00106R\u0019\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006¢\u0006\f\n\u0004\bJ\u0010W\u001a\u0004\bG\u0010XR\u0019\u0010!\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\bO\u00108\u001a\u0004\bI\u0010'R\u0019\u0010#\u001a\u0004\u0018\u00010\"8\u0006¢\u0006\f\n\u0004\bV\u0010Y\u001a\u0004\bN\u0010ZR\u0014\u0010]\u001a\u00020[8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b/\u0010\\R\u0014\u0010^\u001a\u00020\t8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b@\u0010'R\u0014\u0010a\u001a\u00020_8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b7\u0010`R\u0014\u0010b\u001a\u00020\u00078\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b3\u00106R\u0014\u0010e\u001a\u00020c8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b-\u0010d¨\u0006f"}, d2 = {"Lkh/a;", "Lof/j;", "", "Lof/g;", "commonComponentParams", "Lcom/adyen/checkout/components/core/Amount;", "amount", "", "isSubmitButtonVisible", "", "gatewayMerchantId", "", "googlePayEnvironment", "totalPriceStatus", "countryCode", "Lcom/adyen/checkout/googlepay/MerchantInfo;", "merchantInfo", "", "allowedAuthMethods", "allowedCardNetworks", "allowedIssuerCountryCodes", "blockedIssuerCountryCodes", "isAllowPrepaidCards", "isAllowCreditCards", "isAssuranceDetailsRequired", "isEmailRequired", "isExistingPaymentMethodRequired", "isShippingAddressRequired", "Lcom/adyen/checkout/googlepay/ShippingAddressParameters;", "shippingAddressParameters", "isBillingAddressRequired", "Lcom/adyen/checkout/googlepay/BillingAddressParameters;", "billingAddressParameters", "checkoutOption", "Lgh/d;", "googlePayButtonStyling", "<init>", "(Lof/g;Lcom/adyen/checkout/components/core/Amount;ZLjava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/adyen/checkout/googlepay/MerchantInfo;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ZLjava/lang/Boolean;Ljava/lang/Boolean;ZZZLcom/adyen/checkout/googlepay/ShippingAddressParameters;ZLcom/adyen/checkout/googlepay/BillingAddressParameters;Ljava/lang/String;Lgh/d;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lof/g;", "b", "Lcom/adyen/checkout/components/core/Amount;", "e", "()Lcom/adyen/checkout/components/core/Amount;", "c", "Z", "A", "()Z", "d", "Ljava/lang/String;", "n", "I", "p", "f", "s", "g", "m", "h", "Lcom/adyen/checkout/googlepay/MerchantInfo;", "q", "()Lcom/adyen/checkout/googlepay/MerchantInfo;", "i", "Ljava/util/List;", "()Ljava/util/List;", "j", "k", "l", "u", "Ljava/lang/Boolean;", "t", "()Ljava/lang/Boolean;", "o", "v", "x", "y", "r", "z", "Lcom/adyen/checkout/googlepay/ShippingAddressParameters;", "()Lcom/adyen/checkout/googlepay/ShippingAddressParameters;", "w", "Lcom/adyen/checkout/googlepay/BillingAddressParameters;", "()Lcom/adyen/checkout/googlepay/BillingAddressParameters;", "Lgh/d;", "()Lgh/d;", "Lof/b;", "()Lof/b;", "analyticsParams", "clientKey", "Lcom/adyen/checkout/core/Environment;", "()Lcom/adyen/checkout/core/Environment;", "environment", "isCreatedByDropIn", "Ljava/util/Locale;", "()Ljava/util/Locale;", "shopperLocale", "googlepay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GooglePayComponentParams implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final CommonComponentParams commonComponentParams;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final Amount amount;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isSubmitButtonVisible;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final String gatewayMerchantId;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final int googlePayEnvironment;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final String totalPriceStatus;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final String countryCode;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final MerchantInfo merchantInfo;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<String> allowedAuthMethods;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<String> allowedCardNetworks;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<String> allowedIssuerCountryCodes;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<String> blockedIssuerCountryCodes;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isAllowPrepaidCards;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata and from toString */
    private final Boolean isAllowCreditCards;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata and from toString */
    private final Boolean isAssuranceDetailsRequired;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isEmailRequired;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isExistingPaymentMethodRequired;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isShippingAddressRequired;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata and from toString */
    private final ShippingAddressParameters shippingAddressParameters;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isBillingAddressRequired;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata and from toString */
    private final BillingAddressParameters billingAddressParameters;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata and from toString */
    private final String checkoutOption;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata and from toString */
    private final GooglePayButtonStyling googlePayButtonStyling;

    public GooglePayComponentParams(CommonComponentParams commonComponentParams, Amount amount, boolean z11, String gatewayMerchantId, int i11, String totalPriceStatus, String str, MerchantInfo merchantInfo, List<String> allowedAuthMethods, List<String> allowedCardNetworks, List<String> list, List<String> list2, boolean z12, Boolean bool, Boolean bool2, boolean z13, boolean z14, boolean z15, ShippingAddressParameters shippingAddressParameters, boolean z16, BillingAddressParameters billingAddressParameters, String str2, GooglePayButtonStyling googlePayButtonStyling) {
        s.i(commonComponentParams, "commonComponentParams");
        s.i(amount, "amount");
        s.i(gatewayMerchantId, "gatewayMerchantId");
        s.i(totalPriceStatus, "totalPriceStatus");
        s.i(allowedAuthMethods, "allowedAuthMethods");
        s.i(allowedCardNetworks, "allowedCardNetworks");
        this.commonComponentParams = commonComponentParams;
        this.amount = amount;
        this.isSubmitButtonVisible = z11;
        this.gatewayMerchantId = gatewayMerchantId;
        this.googlePayEnvironment = i11;
        this.totalPriceStatus = totalPriceStatus;
        this.countryCode = str;
        this.merchantInfo = merchantInfo;
        this.allowedAuthMethods = allowedAuthMethods;
        this.allowedCardNetworks = allowedCardNetworks;
        this.allowedIssuerCountryCodes = list;
        this.blockedIssuerCountryCodes = list2;
        this.isAllowPrepaidCards = z12;
        this.isAllowCreditCards = bool;
        this.isAssuranceDetailsRequired = bool2;
        this.isEmailRequired = z13;
        this.isExistingPaymentMethodRequired = z14;
        this.isShippingAddressRequired = z15;
        this.shippingAddressParameters = shippingAddressParameters;
        this.isBillingAddressRequired = z16;
        this.billingAddressParameters = billingAddressParameters;
        this.checkoutOption = str2;
        this.googlePayButtonStyling = googlePayButtonStyling;
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public boolean getIsSubmitButtonVisible() {
        return this.isSubmitButtonVisible;
    }

    @Override // of.j
    /* JADX INFO: renamed from: a */
    public Locale getShopperLocale() {
        return this.commonComponentParams.getShopperLocale();
    }

    @Override // of.j
    /* JADX INFO: renamed from: b */
    public AnalyticsParams getAnalyticsParams() {
        return this.commonComponentParams.getAnalyticsParams();
    }

    @Override // of.j
    /* JADX INFO: renamed from: c */
    public boolean getIsCreatedByDropIn() {
        return this.commonComponentParams.getIsCreatedByDropIn();
    }

    @Override // of.j
    /* JADX INFO: renamed from: d */
    public Environment getEnvironment() {
        return this.commonComponentParams.getEnvironment();
    }

    @Override // of.j
    /* JADX INFO: renamed from: e, reason: from getter */
    public Amount getAmount() {
        return this.amount;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GooglePayComponentParams)) {
            return false;
        }
        GooglePayComponentParams googlePayComponentParams = (GooglePayComponentParams) other;
        return s.e(this.commonComponentParams, googlePayComponentParams.commonComponentParams) && s.e(this.amount, googlePayComponentParams.amount) && this.isSubmitButtonVisible == googlePayComponentParams.isSubmitButtonVisible && s.e(this.gatewayMerchantId, googlePayComponentParams.gatewayMerchantId) && this.googlePayEnvironment == googlePayComponentParams.googlePayEnvironment && s.e(this.totalPriceStatus, googlePayComponentParams.totalPriceStatus) && s.e(this.countryCode, googlePayComponentParams.countryCode) && s.e(this.merchantInfo, googlePayComponentParams.merchantInfo) && s.e(this.allowedAuthMethods, googlePayComponentParams.allowedAuthMethods) && s.e(this.allowedCardNetworks, googlePayComponentParams.allowedCardNetworks) && s.e(this.allowedIssuerCountryCodes, googlePayComponentParams.allowedIssuerCountryCodes) && s.e(this.blockedIssuerCountryCodes, googlePayComponentParams.blockedIssuerCountryCodes) && this.isAllowPrepaidCards == googlePayComponentParams.isAllowPrepaidCards && s.e(this.isAllowCreditCards, googlePayComponentParams.isAllowCreditCards) && s.e(this.isAssuranceDetailsRequired, googlePayComponentParams.isAssuranceDetailsRequired) && this.isEmailRequired == googlePayComponentParams.isEmailRequired && this.isExistingPaymentMethodRequired == googlePayComponentParams.isExistingPaymentMethodRequired && this.isShippingAddressRequired == googlePayComponentParams.isShippingAddressRequired && s.e(this.shippingAddressParameters, googlePayComponentParams.shippingAddressParameters) && this.isBillingAddressRequired == googlePayComponentParams.isBillingAddressRequired && s.e(this.billingAddressParameters, googlePayComponentParams.billingAddressParameters) && s.e(this.checkoutOption, googlePayComponentParams.checkoutOption) && s.e(this.googlePayButtonStyling, googlePayComponentParams.googlePayButtonStyling);
    }

    public final List<String> f() {
        return this.allowedAuthMethods;
    }

    public final List<String> g() {
        return this.allowedCardNetworks;
    }

    @Override // of.j
    /* JADX INFO: renamed from: h */
    public String getClientKey() {
        return this.commonComponentParams.getClientKey();
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.commonComponentParams.hashCode() * 31) + this.amount.hashCode()) * 31) + Boolean.hashCode(this.isSubmitButtonVisible)) * 31) + this.gatewayMerchantId.hashCode()) * 31) + Integer.hashCode(this.googlePayEnvironment)) * 31) + this.totalPriceStatus.hashCode()) * 31;
        String str = this.countryCode;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        MerchantInfo merchantInfo = this.merchantInfo;
        int iHashCode3 = (((((iHashCode2 + (merchantInfo == null ? 0 : merchantInfo.hashCode())) * 31) + this.allowedAuthMethods.hashCode()) * 31) + this.allowedCardNetworks.hashCode()) * 31;
        List<String> list = this.allowedIssuerCountryCodes;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.blockedIssuerCountryCodes;
        int iHashCode5 = (((iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31) + Boolean.hashCode(this.isAllowPrepaidCards)) * 31;
        Boolean bool = this.isAllowCreditCards;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isAssuranceDetailsRequired;
        int iHashCode7 = (((((((iHashCode6 + (bool2 == null ? 0 : bool2.hashCode())) * 31) + Boolean.hashCode(this.isEmailRequired)) * 31) + Boolean.hashCode(this.isExistingPaymentMethodRequired)) * 31) + Boolean.hashCode(this.isShippingAddressRequired)) * 31;
        ShippingAddressParameters shippingAddressParameters = this.shippingAddressParameters;
        int iHashCode8 = (((iHashCode7 + (shippingAddressParameters == null ? 0 : shippingAddressParameters.hashCode())) * 31) + Boolean.hashCode(this.isBillingAddressRequired)) * 31;
        BillingAddressParameters billingAddressParameters = this.billingAddressParameters;
        int iHashCode9 = (iHashCode8 + (billingAddressParameters == null ? 0 : billingAddressParameters.hashCode())) * 31;
        String str2 = this.checkoutOption;
        int iHashCode10 = (iHashCode9 + (str2 == null ? 0 : str2.hashCode())) * 31;
        GooglePayButtonStyling googlePayButtonStyling = this.googlePayButtonStyling;
        return iHashCode10 + (googlePayButtonStyling != null ? googlePayButtonStyling.hashCode() : 0);
    }

    public final List<String> i() {
        return this.allowedIssuerCountryCodes;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final BillingAddressParameters getBillingAddressParameters() {
        return this.billingAddressParameters;
    }

    public final List<String> k() {
        return this.blockedIssuerCountryCodes;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getCheckoutOption() {
        return this.checkoutOption;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getGatewayMerchantId() {
        return this.gatewayMerchantId;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final GooglePayButtonStyling getGooglePayButtonStyling() {
        return this.googlePayButtonStyling;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final int getGooglePayEnvironment() {
        return this.googlePayEnvironment;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final MerchantInfo getMerchantInfo() {
        return this.merchantInfo;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final ShippingAddressParameters getShippingAddressParameters() {
        return this.shippingAddressParameters;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final String getTotalPriceStatus() {
        return this.totalPriceStatus;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final Boolean getIsAllowCreditCards() {
        return this.isAllowCreditCards;
    }

    public String toString() {
        return "GooglePayComponentParams(commonComponentParams=" + this.commonComponentParams + ", amount=" + this.amount + ", isSubmitButtonVisible=" + this.isSubmitButtonVisible + ", gatewayMerchantId=" + this.gatewayMerchantId + ", googlePayEnvironment=" + this.googlePayEnvironment + ", totalPriceStatus=" + this.totalPriceStatus + ", countryCode=" + this.countryCode + ", merchantInfo=" + this.merchantInfo + ", allowedAuthMethods=" + this.allowedAuthMethods + ", allowedCardNetworks=" + this.allowedCardNetworks + ", allowedIssuerCountryCodes=" + this.allowedIssuerCountryCodes + ", blockedIssuerCountryCodes=" + this.blockedIssuerCountryCodes + ", isAllowPrepaidCards=" + this.isAllowPrepaidCards + ", isAllowCreditCards=" + this.isAllowCreditCards + ", isAssuranceDetailsRequired=" + this.isAssuranceDetailsRequired + ", isEmailRequired=" + this.isEmailRequired + ", isExistingPaymentMethodRequired=" + this.isExistingPaymentMethodRequired + ", isShippingAddressRequired=" + this.isShippingAddressRequired + ", shippingAddressParameters=" + this.shippingAddressParameters + ", isBillingAddressRequired=" + this.isBillingAddressRequired + ", billingAddressParameters=" + this.billingAddressParameters + ", checkoutOption=" + this.checkoutOption + ", googlePayButtonStyling=" + this.googlePayButtonStyling + ")";
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final boolean getIsAllowPrepaidCards() {
        return this.isAllowPrepaidCards;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final Boolean getIsAssuranceDetailsRequired() {
        return this.isAssuranceDetailsRequired;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final boolean getIsBillingAddressRequired() {
        return this.isBillingAddressRequired;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final boolean getIsEmailRequired() {
        return this.isEmailRequired;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final boolean getIsExistingPaymentMethodRequired() {
        return this.isExistingPaymentMethodRequired;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final boolean getIsShippingAddressRequired() {
        return this.isShippingAddressRequired;
    }
}
