package gh;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.core.Environment;
import com.adyen.checkout.googlepay.BillingAddressParameters;
import com.adyen.checkout.googlepay.MerchantInfo;
import com.adyen.checkout.googlepay.ShippingAddressParameters;
import com.adyen.threeds2.R;
import df.AnalyticsConfiguration;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GooglePayConfiguration.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bE\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B©\u0002\b\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0016\u0012\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0016\u0012\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0016\u0012\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0016\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\r\u0012\b\u0010 \u001a\u0004\u0018\u00010\r\u0012\b\u0010\"\u001a\u0004\u0018\u00010!\u0012\b\u0010#\u001a\u0004\u0018\u00010\r\u0012\b\u0010%\u001a\u0004\u0018\u00010$\u0012\b\u0010&\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010(\u001a\u0004\u0018\u00010'\u0012\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b-\u0010.J \u00103\u001a\u0002022\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b3\u00104R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b;\u0010A\u001a\u0004\bB\u0010CR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\b5\u0010JR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\bK\u0010>\u001a\u0004\bL\u0010@R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b?\u0010M\u001a\u0004\bN\u0010OR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\bP\u0010>\u001a\u0004\bQ\u0010@R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\bR\u0010>\u001a\u0004\bS\u0010@R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR\u001f\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bD\u0010ZR\u001f\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b[\u0010Y\u001a\u0004\bH\u0010ZR\u001f\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\\\u0010Y\u001a\u0004\bK\u0010ZR\u001f\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b]\u0010Y\u001a\u0004\bT\u0010ZR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b^\u0010I\u001a\u0004\b_\u0010JR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b`\u0010I\u001a\u0004\ba\u0010JR\u0019\u0010\u001d\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\bb\u0010I\u001a\u0004\bc\u0010JR\u0019\u0010\u001e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\bd\u0010I\u001a\u0004\be\u0010JR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\bN\u0010I\u001a\u0004\bf\u0010JR\u0019\u0010 \u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\bV\u0010I\u001a\u0004\bg\u0010JR\u0019\u0010\"\u001a\u0004\u0018\u00010!8\u0006¢\u0006\f\n\u0004\bh\u0010i\u001a\u0004\bj\u0010kR\u0019\u0010#\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\bj\u0010I\u001a\u0004\bl\u0010JR\u0019\u0010%\u001a\u0004\u0018\u00010$8\u0006¢\u0006\f\n\u0004\bQ\u0010m\u001a\u0004\bP\u0010nR\u0019\u0010&\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\ba\u0010>\u001a\u0004\bo\u0010@R\u0019\u0010(\u001a\u0004\u0018\u00010'8\u0006¢\u0006\f\n\u0004\bp\u0010q\u001a\u0004\br\u0010sR\u001a\u0010*\u001a\u00020)8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b_\u0010t\u001a\u0004\bu\u0010v¨\u0006w"}, d2 = {"Lgh/i;", "Lef/m;", "Lef/j;", "Ljava/util/Locale;", "shopperLocale", "Lcom/adyen/checkout/core/Environment;", "environment", "", "clientKey", "Ldf/g;", "analyticsConfiguration", "Lcom/adyen/checkout/components/core/Amount;", "amount", "", "isSubmitButtonVisible", "merchantAccount", "", "googlePayEnvironment", "totalPriceStatus", "countryCode", "Lcom/adyen/checkout/googlepay/MerchantInfo;", "merchantInfo", "", "allowedAuthMethods", "allowedCardNetworks", "allowedIssuerCountryCodes", "blockedIssuerCountryCodes", "isAllowPrepaidCards", "isAllowCreditCards", "isAssuranceDetailsRequired", "isEmailRequired", "isExistingPaymentMethodRequired", "isShippingAddressRequired", "Lcom/adyen/checkout/googlepay/ShippingAddressParameters;", "shippingAddressParameters", "isBillingAddressRequired", "Lcom/adyen/checkout/googlepay/BillingAddressParameters;", "billingAddressParameters", "checkoutOption", "Lgh/d;", "googlePayButtonStyling", "Lad/b;", "genericActionConfiguration", "<init>", "(Ljava/util/Locale;Lcom/adyen/checkout/core/Environment;Ljava/lang/String;Ldf/g;Lcom/adyen/checkout/components/core/Amount;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/adyen/checkout/googlepay/MerchantInfo;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/adyen/checkout/googlepay/ShippingAddressParameters;Ljava/lang/Boolean;Lcom/adyen/checkout/googlepay/BillingAddressParameters;Ljava/lang/String;Lgh/d;Lad/b;)V", "describeContents", "()I", "Landroid/os/Parcel;", "parcel", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "a", "Ljava/util/Locale;", "getShopperLocale", "()Ljava/util/Locale;", "b", "Lcom/adyen/checkout/core/Environment;", "d", "()Lcom/adyen/checkout/core/Environment;", "c", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "Ldf/g;", "getAnalyticsConfiguration", "()Ldf/g;", "e", "Lcom/adyen/checkout/components/core/Amount;", "getAmount", "()Lcom/adyen/checkout/components/core/Amount;", "f", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "g", "z", "Ljava/lang/Integer;", "y", "()Ljava/lang/Integer;", "i", m20.a.f49006c, "j", "u", "k", "Lcom/adyen/checkout/googlepay/MerchantInfo;", "A", "()Lcom/adyen/checkout/googlepay/MerchantInfo;", "l", "Ljava/util/List;", "()Ljava/util/List;", "m", "n", "o", "p", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "q", "E", "r", "I", "x", "K", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "Q", "B", "Lcom/adyen/checkout/googlepay/ShippingAddressParameters;", "C", "()Lcom/adyen/checkout/googlepay/ShippingAddressParameters;", "J", "Lcom/adyen/checkout/googlepay/BillingAddressParameters;", "()Lcom/adyen/checkout/googlepay/BillingAddressParameters;", "s", "F", "Lgh/d;", "w", "()Lgh/d;", "Lad/b;", "getGenericActionConfiguration$googlepay_release", "()Lad/b;", "googlepay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
@l30.e
public final class i implements ef.m, ef.j {
    public static final Parcelable.Creator<i> CREATOR = new a();

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final Boolean isShippingAddressRequired;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final ShippingAddressParameters shippingAddressParameters;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final Boolean isBillingAddressRequired;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final BillingAddressParameters billingAddressParameters;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final String checkoutOption;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final GooglePayButtonStyling googlePayButtonStyling;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final ad.b genericActionConfiguration;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Locale shopperLocale;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Environment environment;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String clientKey;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final AnalyticsConfiguration analyticsConfiguration;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Amount amount;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final Boolean isSubmitButtonVisible;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final String merchantAccount;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final Integer googlePayEnvironment;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final String totalPriceStatus;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final String countryCode;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final MerchantInfo merchantInfo;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final List<String> allowedAuthMethods;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final List<String> allowedCardNetworks;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final List<String> allowedIssuerCountryCodes;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final List<String> blockedIssuerCountryCodes;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final Boolean isAllowPrepaidCards;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final Boolean isAllowCreditCards;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final Boolean isAssuranceDetailsRequired;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final Boolean isEmailRequired;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final Boolean isExistingPaymentMethodRequired;

    /* JADX INFO: compiled from: GooglePayConfiguration.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements Parcelable.Creator<i> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final i createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Integer numValueOf;
            Boolean bool;
            Boolean boolValueOf2;
            Boolean boolValueOf3;
            Boolean boolValueOf4;
            Boolean boolValueOf5;
            Boolean boolValueOf6;
            Boolean boolValueOf7;
            Class cls;
            Object objCreateFromParcel;
            Boolean boolValueOf8;
            ShippingAddressParameters shippingAddressParameters;
            Object objCreateFromParcel2;
            BillingAddressParameters billingAddressParameters;
            Object objCreateFromParcel3;
            s.i(parcel, "parcel");
            Locale locale = (Locale) parcel.readSerializable();
            Environment environment = (Environment) parcel.readParcelable(i.class.getClassLoader());
            String string = parcel.readString();
            AnalyticsConfiguration analyticsConfiguration = (AnalyticsConfiguration) parcel.readParcelable(i.class.getClassLoader());
            Amount amount = (Amount) parcel.readParcelable(i.class.getClassLoader());
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf = null;
                bool = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
                bool = null;
            }
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            MerchantInfo merchantInfo = (MerchantInfo) (parcel.readInt() == 0 ? bool : MerchantInfo.CREATOR.createFromParcel(parcel));
            Boolean bool2 = bool;
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            boolean z11 = false;
            ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
            ArrayList<String> arrayListCreateStringArrayList3 = parcel.createStringArrayList();
            ArrayList<String> arrayListCreateStringArrayList4 = parcel.createStringArrayList();
            if (parcel.readInt() == 0) {
                boolValueOf2 = bool2;
            } else {
                boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf3 = bool2;
            } else {
                boolValueOf3 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf4 = bool2;
            } else {
                boolValueOf4 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf5 = bool2;
            } else {
                boolValueOf5 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf6 = bool2;
            } else {
                boolValueOf6 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf7 = bool2;
            } else {
                boolValueOf7 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                cls = i.class;
                objCreateFromParcel = bool2;
            } else {
                cls = i.class;
                objCreateFromParcel = ShippingAddressParameters.CREATOR.createFromParcel(parcel);
            }
            ShippingAddressParameters shippingAddressParameters2 = (ShippingAddressParameters) objCreateFromParcel;
            if (parcel.readInt() == 0) {
                boolValueOf8 = bool2;
            } else {
                if (parcel.readInt() != 0) {
                    z11 = true;
                }
                boolValueOf8 = Boolean.valueOf(z11);
            }
            if (parcel.readInt() == 0) {
                shippingAddressParameters = shippingAddressParameters2;
                objCreateFromParcel2 = bool2;
            } else {
                shippingAddressParameters = shippingAddressParameters2;
                objCreateFromParcel2 = BillingAddressParameters.CREATOR.createFromParcel(parcel);
            }
            BillingAddressParameters billingAddressParameters2 = (BillingAddressParameters) objCreateFromParcel2;
            Class cls2 = cls;
            String string5 = parcel.readString();
            if (parcel.readInt() == 0) {
                billingAddressParameters = billingAddressParameters2;
                objCreateFromParcel3 = bool2;
            } else {
                billingAddressParameters = billingAddressParameters2;
                objCreateFromParcel3 = GooglePayButtonStyling.CREATOR.createFromParcel(parcel);
            }
            return new i(locale, environment, string, analyticsConfiguration, amount, boolValueOf, string2, numValueOf, string3, string4, merchantInfo, arrayListCreateStringArrayList, arrayListCreateStringArrayList2, arrayListCreateStringArrayList3, arrayListCreateStringArrayList4, boolValueOf2, boolValueOf3, boolValueOf4, boolValueOf5, boolValueOf6, boolValueOf7, shippingAddressParameters, boolValueOf8, billingAddressParameters, string5, (GooglePayButtonStyling) objCreateFromParcel3, (ad.b) parcel.readParcelable(cls2.getClassLoader()), null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final i[] newArray(int i11) {
            return new i[i11];
        }
    }

    public /* synthetic */ i(Locale locale, Environment environment, String str, AnalyticsConfiguration analyticsConfiguration, Amount amount, Boolean bool, String str2, Integer num, String str3, String str4, MerchantInfo merchantInfo, List list, List list2, List list3, List list4, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, ShippingAddressParameters shippingAddressParameters, Boolean bool8, BillingAddressParameters billingAddressParameters, String str5, GooglePayButtonStyling googlePayButtonStyling, ad.b bVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(locale, environment, str, analyticsConfiguration, amount, bool, str2, num, str3, str4, merchantInfo, list, list2, list3, list4, bool2, bool3, bool4, bool5, bool6, bool7, shippingAddressParameters, bool8, billingAddressParameters, str5, googlePayButtonStyling, bVar);
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final MerchantInfo getMerchantInfo() {
        return this.merchantInfo;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final ShippingAddressParameters getShippingAddressParameters() {
        return this.shippingAddressParameters;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final String getTotalPriceStatus() {
        return this.totalPriceStatus;
    }

    /* JADX INFO: renamed from: E, reason: from getter */
    public final Boolean getIsAllowCreditCards() {
        return this.isAllowCreditCards;
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    public final Boolean getIsAllowPrepaidCards() {
        return this.isAllowPrepaidCards;
    }

    /* JADX INFO: renamed from: I, reason: from getter */
    public final Boolean getIsAssuranceDetailsRequired() {
        return this.isAssuranceDetailsRequired;
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public final Boolean getIsBillingAddressRequired() {
        return this.isBillingAddressRequired;
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public final Boolean getIsEmailRequired() {
        return this.isEmailRequired;
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public final Boolean getIsExistingPaymentMethodRequired() {
        return this.isExistingPaymentMethodRequired;
    }

    /* JADX INFO: renamed from: Q, reason: from getter */
    public final Boolean getIsShippingAddressRequired() {
        return this.isShippingAddressRequired;
    }

    @Override // ef.j
    /* JADX INFO: renamed from: a, reason: from getter */
    public Boolean getIsSubmitButtonVisible() {
        return this.isSubmitButtonVisible;
    }

    @Override // ef.m
    /* JADX INFO: renamed from: d, reason: from getter */
    public Environment getEnvironment() {
        return this.environment;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final List<String> e() {
        return this.allowedAuthMethods;
    }

    public final List<String> f() {
        return this.allowedCardNetworks;
    }

    public final List<String> g() {
        return this.allowedIssuerCountryCodes;
    }

    @Override // ef.m
    /* JADX INFO: renamed from: h, reason: from getter */
    public String getClientKey() {
        return this.clientKey;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final BillingAddressParameters getBillingAddressParameters() {
        return this.billingAddressParameters;
    }

    public final List<String> k() {
        return this.blockedIssuerCountryCodes;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final String getCheckoutOption() {
        return this.checkoutOption;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final GooglePayButtonStyling getGooglePayButtonStyling() {
        return this.googlePayButtonStyling;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        s.i(parcel, "out");
        parcel.writeSerializable(this.shopperLocale);
        parcel.writeParcelable(this.environment, flags);
        parcel.writeString(this.clientKey);
        parcel.writeParcelable(this.analyticsConfiguration, flags);
        parcel.writeParcelable(this.amount, flags);
        Boolean bool = this.isSubmitButtonVisible;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        parcel.writeString(this.merchantAccount);
        Integer num = this.googlePayEnvironment;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        parcel.writeString(this.totalPriceStatus);
        parcel.writeString(this.countryCode);
        MerchantInfo merchantInfo = this.merchantInfo;
        if (merchantInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            merchantInfo.writeToParcel(parcel, flags);
        }
        parcel.writeStringList(this.allowedAuthMethods);
        parcel.writeStringList(this.allowedCardNetworks);
        parcel.writeStringList(this.allowedIssuerCountryCodes);
        parcel.writeStringList(this.blockedIssuerCountryCodes);
        Boolean bool2 = this.isAllowPrepaidCards;
        if (bool2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.isAllowCreditCards;
        if (bool3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Boolean bool4 = this.isAssuranceDetailsRequired;
        if (bool4 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool4.booleanValue() ? 1 : 0);
        }
        Boolean bool5 = this.isEmailRequired;
        if (bool5 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool5.booleanValue() ? 1 : 0);
        }
        Boolean bool6 = this.isExistingPaymentMethodRequired;
        if (bool6 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool6.booleanValue() ? 1 : 0);
        }
        Boolean bool7 = this.isShippingAddressRequired;
        if (bool7 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool7.booleanValue() ? 1 : 0);
        }
        ShippingAddressParameters shippingAddressParameters = this.shippingAddressParameters;
        if (shippingAddressParameters == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            shippingAddressParameters.writeToParcel(parcel, flags);
        }
        Boolean bool8 = this.isBillingAddressRequired;
        if (bool8 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool8.booleanValue() ? 1 : 0);
        }
        BillingAddressParameters billingAddressParameters = this.billingAddressParameters;
        if (billingAddressParameters == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            billingAddressParameters.writeToParcel(parcel, flags);
        }
        parcel.writeString(this.checkoutOption);
        GooglePayButtonStyling googlePayButtonStyling = this.googlePayButtonStyling;
        if (googlePayButtonStyling == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            googlePayButtonStyling.writeToParcel(parcel, flags);
        }
        parcel.writeParcelable(this.genericActionConfiguration, flags);
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final Integer getGooglePayEnvironment() {
        return this.googlePayEnvironment;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final String getMerchantAccount() {
        return this.merchantAccount;
    }

    private i(Locale locale, Environment environment, String str, AnalyticsConfiguration analyticsConfiguration, Amount amount, Boolean bool, String str2, Integer num, String str3, String str4, MerchantInfo merchantInfo, List<String> list, List<String> list2, List<String> list3, List<String> list4, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, ShippingAddressParameters shippingAddressParameters, Boolean bool8, BillingAddressParameters billingAddressParameters, String str5, GooglePayButtonStyling googlePayButtonStyling, ad.b bVar) {
        this.shopperLocale = locale;
        this.environment = environment;
        this.clientKey = str;
        this.analyticsConfiguration = analyticsConfiguration;
        this.amount = amount;
        this.isSubmitButtonVisible = bool;
        this.merchantAccount = str2;
        this.googlePayEnvironment = num;
        this.totalPriceStatus = str3;
        this.countryCode = str4;
        this.merchantInfo = merchantInfo;
        this.allowedAuthMethods = list;
        this.allowedCardNetworks = list2;
        this.allowedIssuerCountryCodes = list3;
        this.blockedIssuerCountryCodes = list4;
        this.isAllowPrepaidCards = bool2;
        this.isAllowCreditCards = bool3;
        this.isAssuranceDetailsRequired = bool4;
        this.isEmailRequired = bool5;
        this.isExistingPaymentMethodRequired = bool6;
        this.isShippingAddressRequired = bool7;
        this.shippingAddressParameters = shippingAddressParameters;
        this.isBillingAddressRequired = bool8;
        this.billingAddressParameters = billingAddressParameters;
        this.checkoutOption = str5;
        this.googlePayButtonStyling = googlePayButtonStyling;
        this.genericActionConfiguration = bVar;
    }
}
