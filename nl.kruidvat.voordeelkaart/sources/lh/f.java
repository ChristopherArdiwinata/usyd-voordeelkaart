package lh;

import com.adyen.checkout.components.core.action.Action;
import com.adyen.checkout.components.core.paymentmethod.GooglePayPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.PaymentMethodDetails;
import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.checkout.googlepay.MerchantInfo;
import com.adyen.checkout.googlepay.SoftwareInfo;
import com.adyen.checkout.googlepay.internal.data.model.CardParameters;
import com.adyen.checkout.googlepay.internal.data.model.GooglePayPaymentMethodModel;
import com.adyen.checkout.googlepay.internal.data.model.IsReadyToPayRequestModel;
import com.adyen.checkout.googlepay.internal.data.model.PaymentDataRequestModel;
import com.adyen.checkout.googlepay.internal.data.model.PaymentMethodTokenizationSpecification;
import com.adyen.checkout.googlepay.internal.data.model.TokenizationParameters;
import com.adyen.checkout.googlepay.internal.data.model.TransactionInfoModel;
import com.adyen.threeds2.R;
import com.adyen.threeds2.ThreeDS2Service;
import com.modiface.mfecommon.utils.h;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.List;
import java.util.Locale;
import kh.GooglePayComponentParams;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import org.json.JSONException;
import org.json.JSONObject;
import sf.b;
import tr.i;
import tr.j;
import tr.v;
import x60.r;

/* JADX INFO: compiled from: GooglePayUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001:\u0002\r\u0017B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\r\u001a\u00020\f*\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\"2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\u00020%2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b&\u0010'J\u0015\u0010)\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b)\u0010*J\u0015\u0010.\u001a\u00020-2\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b.\u0010/J7\u00104\u001a\u0004\u0018\u0001032\b\u0010,\u001a\u0004\u0018\u00010+2\b\u00100\u001a\u0004\u0018\u00010-2\b\u00101\u001a\u0004\u0018\u00010-2\b\u00102\u001a\u0004\u0018\u00010-¢\u0006\u0004\b4\u00105J\u001d\u00107\u001a\b\u0012\u0004\u0012\u00020\u0013062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b7\u00108R\u0014\u0010;\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010:¨\u0006<"}, d2 = {"Llh/f;", "", "<init>", "()V", "Lkh/a;", "params", "Lcom/adyen/checkout/googlepay/internal/data/model/IsReadyToPayRequestModel;", "g", "(Lkh/a;)Lcom/adyen/checkout/googlepay/internal/data/model/IsReadyToPayRequestModel;", "Lcom/adyen/checkout/googlepay/internal/data/model/PaymentDataRequestModel;", "i", "(Lkh/a;)Lcom/adyen/checkout/googlepay/internal/data/model/PaymentDataRequestModel;", "Lcom/adyen/checkout/googlepay/MerchantInfo;", "a", "(Lcom/adyen/checkout/googlepay/MerchantInfo;Lkh/a;)Lcom/adyen/checkout/googlepay/MerchantInfo;", "Lpf/d;", "Llh/f$a;", "o", "(Lpf/d;)Llh/f$a;", "Lcom/adyen/checkout/googlepay/internal/data/model/GooglePayPaymentMethodModel;", "c", "(Lkh/a;)Lcom/adyen/checkout/googlepay/internal/data/model/GooglePayPaymentMethodModel;", "Lcom/adyen/checkout/googlepay/internal/data/model/CardParameters;", "b", "(Lkh/a;)Lcom/adyen/checkout/googlepay/internal/data/model/CardParameters;", "Lcom/adyen/checkout/googlepay/internal/data/model/PaymentMethodTokenizationSpecification;", "j", "(Lkh/a;)Lcom/adyen/checkout/googlepay/internal/data/model/PaymentMethodTokenizationSpecification;", "Lcom/adyen/checkout/googlepay/internal/data/model/TokenizationParameters;", "d", "(Lkh/a;)Lcom/adyen/checkout/googlepay/internal/data/model/TokenizationParameters;", "Lcom/adyen/checkout/googlepay/internal/data/model/TransactionInfoModel;", "k", "(Lkh/a;)Lcom/adyen/checkout/googlepay/internal/data/model/TransactionInfoModel;", "Ltr/v$a;", "l", "(Lkh/a;)Ltr/v$a;", "Ltr/e;", "f", "(Lkh/a;)Ltr/e;", "Ltr/j;", "h", "(Lkh/a;)Ltr/j;", "Ltr/i;", "paymentData", "", "m", "(Ltr/i;)Ljava/lang/String;", Action.PAYMENT_METHOD_TYPE, PaymentMethodDetails.CHECKOUT_ATTEMPT_ID, PaymentMethodDetails.SDK_DATA, "Lcom/adyen/checkout/components/core/paymentmethod/GooglePayPaymentMethod;", "e", "(Ltr/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/adyen/checkout/components/core/paymentmethod/GooglePayPaymentMethod;", "", "n", "(Lkh/a;)Ljava/util/List;", "Ljava/text/DecimalFormat;", "Ljava/text/DecimalFormat;", "GOOGLE_PAY_DECIMAL_FORMAT", "googlepay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f48394a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final DecimalFormat GOOGLE_PAY_DECIMAL_FORMAT = new DecimalFormat("0.##", new DecimalFormatSymbols(Locale.ROOT));

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: GooglePayUtils.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\n\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Llh/f$a;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "ANDROID", "FLUTTER", "REACT_NATIVE", "googlepay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class a {
        private static final /* synthetic */ r30.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a ANDROID = new a("ANDROID", 0, "android");
        public static final a FLUTTER = new a("FLUTTER", 1, "flutter");
        public static final a REACT_NATIVE = new a("REACT_NATIVE", 2, "react-native");
        private final String value;

        static {
            a[] aVarArrA = a();
            $VALUES = aVarArrA;
            $ENTRIES = r30.b.a(aVarArrA);
        }

        private a(String str, int i11, String str2) {
            this.value = str2;
        }

        private static final /* synthetic */ a[] a() {
            return new a[]{ANDROID, FLUTTER, REACT_NATIVE};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getValue() {
            return this.value;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: GooglePayUtils.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\t\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Llh/f$b;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "DROP_IN", "COMPONENTS", "googlepay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class b {
        private static final /* synthetic */ r30.a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        private final String value;
        public static final b DROP_IN = new b("DROP_IN", 0, "adyen-dropin");
        public static final b COMPONENTS = new b("COMPONENTS", 1, "adyen-components");

        static {
            b[] bVarArrA = a();
            $VALUES = bVarArrA;
            $ENTRIES = r30.b.a(bVarArrA);
        }

        private b(String str, int i11, String str2) {
            this.value = str2;
        }

        private static final /* synthetic */ b[] a() {
            return new b[]{DROP_IN, COMPONENTS};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: GooglePayUtils.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f48396a;

        static {
            int[] iArr = new int[pf.d.values().length];
            try {
                iArr[pf.d.ANDROID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[pf.d.FLUTTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[pf.d.REACT_NATIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f48396a = iArr;
        }
    }

    private f() {
    }

    private final MerchantInfo a(MerchantInfo merchantInfo, GooglePayComponentParams googlePayComponentParams) {
        MerchantInfo merchantInfoCopy$default;
        b bVar = googlePayComponentParams.getIsCreatedByDropIn() ? b.DROP_IN : b.COMPONENTS;
        pf.e eVar = pf.e.f61435a;
        SoftwareInfo softwareInfo = new SoftwareInfo(o(eVar.a()).getValue() + "/" + bVar.getValue(), eVar.b());
        return (merchantInfo == null || (merchantInfoCopy$default = MerchantInfo.copy$default(merchantInfo, null, null, softwareInfo, 3, null)) == null) ? new MerchantInfo(null, null, softwareInfo, 3, null) : merchantInfoCopy$default;
    }

    private final CardParameters b(GooglePayComponentParams params) {
        return new CardParameters(params.f(), params.g(), params.getIsAllowPrepaidCards(), params.getIsAllowCreditCards(), params.i(), params.k(), params.getIsAssuranceDetailsRequired(), params.getIsBillingAddressRequired(), params.getBillingAddressParameters());
    }

    private final GooglePayPaymentMethodModel c(GooglePayComponentParams params) {
        return new GooglePayPaymentMethodModel("CARD", b(params), j(params));
    }

    private final TokenizationParameters d(GooglePayComponentParams params) {
        return new TokenizationParameters("adyen", params.getGatewayMerchantId());
    }

    private final IsReadyToPayRequestModel g(GooglePayComponentParams params) {
        return new IsReadyToPayRequestModel(2, 0, n(params), params.getIsExistingPaymentMethodRequired());
    }

    private final PaymentDataRequestModel i(GooglePayComponentParams params) {
        return new PaymentDataRequestModel(2, 0, a(params.getMerchantInfo(), params), n(params), k(params), params.getIsEmailRequired(), params.getIsShippingAddressRequired(), params.getShippingAddressParameters());
    }

    private final PaymentMethodTokenizationSpecification j(GooglePayComponentParams params) {
        return new PaymentMethodTokenizationSpecification("PAYMENT_GATEWAY", d(params));
    }

    private final TransactionInfoModel k(GooglePayComponentParams params) {
        TransactionInfoModel transactionInfoModel = new TransactionInfoModel(params.getAmount().getCurrency(), params.getCountryCode(), null, params.getTotalPriceStatus(), null, null, params.getCheckoutOption(), 52, null);
        if (!s.e(params.getTotalPriceStatus(), "NOT_CURRENTLY_KNOWN")) {
            transactionInfoModel.setTotalPrice(GOOGLE_PAY_DECIMAL_FORMAT.format(pf.b.c(params.getAmount()).setScale(2, RoundingMode.HALF_UP)));
        }
        return transactionInfoModel;
    }

    private final a o(pf.d dVar) {
        int i11 = c.f48396a[dVar.ordinal()];
        if (i11 == 1) {
            return a.ANDROID;
        }
        if (i11 == 2) {
            return a.FLUTTER;
        }
        if (i11 == 3) {
            return a.REACT_NATIVE;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final GooglePayPaymentMethod e(i paymentData, String paymentMethodType, String checkoutAttemptId, String sdkData) {
        Throwable th2;
        sf.a aVar;
        sf.b bVarA;
        StringBuilder sb2;
        String sDKVersion = null;
        if (paymentData == null) {
            return null;
        }
        GooglePayPaymentMethod googlePayPaymentMethod = new GooglePayPaymentMethod(paymentMethodType, checkoutAttemptId, sdkData, null, null, null, 56, null);
        try {
            JSONObject jSONObject = new JSONObject(paymentData.g()).getJSONObject("paymentMethodData");
            googlePayPaymentMethod.setGooglePayToken(jSONObject.getJSONObject("tokenizationData").getString("token"));
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("info");
            if (jSONObjectOptJSONObject != null && !jSONObjectOptJSONObject.isNull("cardNetwork")) {
                googlePayPaymentMethod.setGooglePayCardNetwork(jSONObjectOptJSONObject.getString("cardNetwork"));
            }
        } catch (JSONException e11) {
            sf.a aVar2 = sf.a.ERROR;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar2)) {
                String name = GooglePayPaymentMethod.class.getName();
                s.f(name);
                String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = r.I0(strC1, "Kt");
                }
                companion.a().a(aVar2, "CO." + name, "Failed to find Google Pay token.", e11);
            }
        }
        try {
            sDKVersion = ThreeDS2Service.INSTANCE.getSDKVersion();
        } catch (ClassNotFoundException e12) {
            th2 = e12;
            aVar = sf.a.WARN;
            b.Companion companion2 = sf.b.INSTANCE;
            if (companion2.a().b(aVar)) {
                bVarA = companion2.a();
                sb2 = new StringBuilder();
                sb2.append("CO.");
                sb2.append("runCompileOnly");
                bVarA.a(aVar, sb2.toString(), "Class not found. Are you missing a dependency?", th2);
            }
        } catch (NoClassDefFoundError e13) {
            th2 = e13;
            aVar = sf.a.WARN;
            b.Companion companion3 = sf.b.INSTANCE;
            if (companion3.a().b(aVar)) {
                bVarA = companion3.a();
                sb2 = new StringBuilder();
                sb2.append("CO.");
                sb2.append("runCompileOnly");
                bVarA.a(aVar, sb2.toString(), "Class not found. Are you missing a dependency?", th2);
            }
        }
        googlePayPaymentMethod.setThreeDS2SdkVersion(sDKVersion);
        return googlePayPaymentMethod;
    }

    public final tr.e f(GooglePayComponentParams params) {
        s.i(params, "params");
        String string = IsReadyToPayRequestModel.SERIALIZER.a(g(params)).toString();
        s.h(string, "toString(...)");
        tr.e eVarF = tr.e.f(string);
        s.h(eVarF, "fromJson(...)");
        return eVarF;
    }

    public final j h(GooglePayComponentParams params) {
        s.i(params, "params");
        String string = PaymentDataRequestModel.SERIALIZER.a(i(params)).toString();
        s.h(string, "toString(...)");
        j jVarF = j.f(string);
        s.h(jVarF, "fromJson(...)");
        return jVarF;
    }

    public final v.a l(GooglePayComponentParams params) {
        s.i(params, "params");
        v.a aVarA = new v.a.C1115a().b(params.getGooglePayEnvironment()).a();
        s.h(aVarA, "build(...)");
        return aVarA;
    }

    public final String m(i paymentData) throws CheckoutException {
        s.i(paymentData, "paymentData");
        try {
            String string = new JSONObject(paymentData.g()).getJSONObject("paymentMethodData").getJSONObject("tokenizationData").getString("token");
            s.f(string);
            return string;
        } catch (JSONException e11) {
            throw new CheckoutException("Failed to find Google Pay token.", e11);
        }
    }

    public final List<GooglePayPaymentMethodModel> n(GooglePayComponentParams params) {
        s.i(params, "params");
        return u.e(c(params));
    }
}
