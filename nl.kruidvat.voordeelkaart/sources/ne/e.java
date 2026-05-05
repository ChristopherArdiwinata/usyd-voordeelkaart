package ne;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.core.Environment;
import com.adyen.threeds2.R;
import df.AnalyticsConfiguration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import sf.CardBrand;

/* JADX INFO: compiled from: CardConfiguration.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b7\b\u0007\u0018\u0000 `2\u00020\u00012\u00020\u0002:\u0002-1B·\u0001\b\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\u0012\u0010\u0013\u001a\u000e\u0012\b\u0012\u00060\u0011j\u0002`\u0012\u0018\u00010\u0010\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J \u0010+\u001a\u00020*2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020$HÖ\u0001¢\u0006\u0004\b+\u0010,R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b3\u00109\u001a\u0004\b:\u0010;R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\b-\u0010BR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\bC\u0010A\u001a\u0004\bD\u0010BR#\u0010\u0013\u001a\u000e\u0012\b\u0012\u00060\u0011j\u0002`\u0012\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b7\u0010E\u001a\u0004\bF\u0010GR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\bH\u00106\u001a\u0004\bI\u00108R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\bJ\u0010A\u001a\u0004\bK\u0010BR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\bI\u0010A\u001a\u0004\bL\u0010BR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\bM\u0010A\u001a\u0004\bN\u0010BR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bH\u0010UR\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bC\u0010XR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b@\u0010[R\u001a\u0010!\u001a\u00020 8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_¨\u0006a"}, d2 = {"Lne/e;", "Lef/m;", "Lef/j;", "Ljava/util/Locale;", "shopperLocale", "Lcom/adyen/checkout/core/Environment;", "environment", "", "clientKey", "Ldf/g;", "analyticsConfiguration", "Lcom/adyen/checkout/components/core/Amount;", "amount", "", "isSubmitButtonVisible", "isHolderNameRequired", "", "Lsf/c;", "Lcom/adyen/checkout/card/CardBrand;", "supportedCardBrands", "shopperReference", "isStorePaymentFieldVisible", "isHideCvc", "isHideCvcStoredCard", "Lne/o;", "socialSecurityNumberVisibility", "Lne/i;", "kcpAuthVisibility", "Lne/g;", "installmentConfiguration", "Lne/a;", "addressConfiguration", "Lad/b;", "genericActionConfiguration", "<init>", "(Ljava/util/Locale;Lcom/adyen/checkout/core/Environment;Ljava/lang/String;Ldf/g;Lcom/adyen/checkout/components/core/Amount;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lne/o;Lne/i;Lne/g;Lne/a;Lad/b;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "parcel", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "a", "Ljava/util/Locale;", "getShopperLocale", "()Ljava/util/Locale;", "b", "Lcom/adyen/checkout/core/Environment;", "d", "()Lcom/adyen/checkout/core/Environment;", "c", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "Ldf/g;", "getAnalyticsConfiguration", "()Ldf/g;", "e", "Lcom/adyen/checkout/components/core/Amount;", "getAmount", "()Lcom/adyen/checkout/components/core/Amount;", "f", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "g", "z", "Ljava/util/List;", "u", "()Ljava/util/List;", "i", "k", "j", "A", "w", "l", "y", "m", "Lne/o;", "s", "()Lne/o;", "n", "Lne/i;", "()Lne/i;", "o", "Lne/g;", "()Lne/g;", "p", "Lne/a;", "()Lne/a;", "q", "Lad/b;", "getGenericActionConfiguration$card_release", "()Lad/b;", "r", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
@l30.e
public final class e implements ef.m, ef.j {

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
    private final Boolean isHolderNameRequired;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final List<CardBrand> supportedCardBrands;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final String shopperReference;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final Boolean isStorePaymentFieldVisible;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final Boolean isHideCvc;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final Boolean isHideCvcStoredCard;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final o socialSecurityNumberVisibility;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final i kcpAuthVisibility;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final InstallmentConfiguration installmentConfiguration;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final ne.a addressConfiguration;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final ad.b genericActionConfiguration;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<e> CREATOR = new c();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final List<CardBrand> f52500x = u.q(new CardBrand(sf.d.VISA), new CardBrand(sf.d.AMERICAN_EXPRESS), new CardBrand(sf.d.MASTERCARD));

    /* JADX INFO: compiled from: CardConfiguration.kt */
    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0003B!\b\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0013\u0010\u000fJ\u000f\u0010\u0014\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0014\u0010\u0015R.\u0010\u001f\u001a\u000e\u0012\b\u0012\u00060\u0017j\u0002`\u0018\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010\"\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010'\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010!\u001a\u0004\b'\u0010#\"\u0004\b(\u0010%R$\u0010.\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u0010/\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010!\u001a\u0004\b/\u0010#\"\u0004\b0\u0010%R$\u00101\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010!\u001a\u0004\b1\u0010#\"\u0004\b2\u0010%R*\u00103\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0011\u0010!\u0012\u0004\b5\u00106\u001a\u0004\b3\u0010#\"\u0004\b4\u0010%R$\u0010>\u001a\u0004\u0018\u0001078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R$\u0010F\u001a\u0004\u0018\u00010?8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER$\u0010N\u001a\u0004\u0018\u00010G8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR$\u0010V\u001a\u0004\u0018\u00010O8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010U¨\u0006W"}, d2 = {"Lne/e$a;", "Lbd/b;", "Lne/e;", "", "Landroid/content/Context;", "context", "Lcom/adyen/checkout/core/Environment;", "environment", "", "clientKey", "<init>", "(Landroid/content/Context;Lcom/adyen/checkout/core/Environment;Ljava/lang/String;)V", "", "holderNameRequired", "l", "(Z)Lne/e$a;", "showStorePaymentField", "m", "hideCvc", "k", "j", "()Lne/e;", "", "Lsf/c;", "Lcom/adyen/checkout/card/CardBrand;", "g", "Ljava/util/List;", "getSupportedCardBrands", "()Ljava/util/List;", "setSupportedCardBrands", "(Ljava/util/List;)V", "supportedCardBrands", "h", "Ljava/lang/Boolean;", "isHolderNameRequired", "()Ljava/lang/Boolean;", "setHolderNameRequired", "(Ljava/lang/Boolean;)V", "i", "isStorePaymentFieldVisible", "setStorePaymentFieldVisible", "Ljava/lang/String;", "getShopperReference", "()Ljava/lang/String;", "setShopperReference", "(Ljava/lang/String;)V", "shopperReference", "isHideCvc", "setHideCvc", "isHideCvcStoredCard", "setHideCvcStoredCard", "isSubmitButtonVisible", "setSubmitButtonVisible", "isSubmitButtonVisible$annotations", "()V", "Lne/o;", "n", "Lne/o;", "getSocialSecurityNumberVisibility", "()Lne/o;", "setSocialSecurityNumberVisibility", "(Lne/o;)V", "socialSecurityNumberVisibility", "Lne/i;", "o", "Lne/i;", "getKcpAuthVisibility", "()Lne/i;", "setKcpAuthVisibility", "(Lne/i;)V", "kcpAuthVisibility", "Lne/g;", "p", "Lne/g;", "getInstallmentConfiguration", "()Lne/g;", "setInstallmentConfiguration", "(Lne/g;)V", "installmentConfiguration", "Lne/a;", "q", "Lne/a;", "getAddressConfiguration", "()Lne/a;", "setAddressConfiguration", "(Lne/a;)V", "addressConfiguration", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    @l30.e
    public static final class a extends bd.b<e, a> {

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private List<CardBrand> supportedCardBrands;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private Boolean isHolderNameRequired;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private Boolean isStorePaymentFieldVisible;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        private String shopperReference;

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
        private Boolean isHideCvc;

        /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
        private Boolean isHideCvcStoredCard;

        /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
        private Boolean isSubmitButtonVisible;

        /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
        private o socialSecurityNumberVisibility;

        /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
        private i kcpAuthVisibility;

        /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
        private InstallmentConfiguration installmentConfiguration;

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private ne.a addressConfiguration;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        @l30.e
        public a(Context context, Environment environment, String clientKey) {
            super(context, environment, clientKey);
            s.i(context, "context");
            s.i(environment, "environment");
            s.i(clientKey, "clientKey");
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // ef.h
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public e b() {
            return new e(getShopperLocale(), getEnvironment(), getClientKey(), getAnalyticsConfiguration(), getAmount(), this.isSubmitButtonVisible, this.isHolderNameRequired, this.supportedCardBrands, this.shopperReference, this.isStorePaymentFieldVisible, this.isHideCvc, this.isHideCvcStoredCard, this.socialSecurityNumberVisibility, this.kcpAuthVisibility, this.installmentConfiguration, this.addressConfiguration, getGenericActionConfigurationBuilder().a(), null);
        }

        @l30.e
        public final a k(boolean hideCvc) {
            this.isHideCvc = Boolean.valueOf(hideCvc);
            return this;
        }

        @l30.e
        public final a l(boolean holderNameRequired) {
            this.isHolderNameRequired = Boolean.valueOf(holderNameRequired);
            return this;
        }

        @l30.e
        public final a m(boolean showStorePaymentField) {
            this.isStorePaymentFieldVisible = Boolean.valueOf(showStorePaymentField);
            return this;
        }
    }

    /* JADX INFO: renamed from: ne.e$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CardConfiguration.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\u0007\u001a\f\u0012\b\u0012\u00060\u0005j\u0002`\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lne/e$b;", "", "<init>", "()V", "", "Lsf/c;", "Lcom/adyen/checkout/card/CardBrand;", "DEFAULT_SUPPORTED_CARDS_LIST", "Ljava/util/List;", "a", "()Ljava/util/List;", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List<CardBrand> a() {
            return e.f52500x;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: CardConfiguration.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements Parcelable.Creator<e> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final e createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            s.i(parcel, "parcel");
            Locale locale = (Locale) parcel.readSerializable();
            Environment environment = (Environment) parcel.readParcelable(e.class.getClassLoader());
            String string = parcel.readString();
            AnalyticsConfiguration analyticsConfiguration = (AnalyticsConfiguration) parcel.readParcelable(e.class.getClassLoader());
            Amount amount = (Amount) parcel.readParcelable(e.class.getClassLoader());
            Boolean boolValueOf = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            Boolean boolValueOf2 = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                arrayList = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList.add(parcel.readParcelable(e.class.getClassLoader()));
                }
            }
            return new e(locale, environment, string, analyticsConfiguration, amount, boolValueOf, boolValueOf2, arrayList, parcel.readString(), parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), parcel.readInt() == 0 ? null : o.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : i.valueOf(parcel.readString()), parcel.readInt() != 0 ? InstallmentConfiguration.CREATOR.createFromParcel(parcel) : null, (ne.a) parcel.readParcelable(e.class.getClassLoader()), (ad.b) parcel.readParcelable(e.class.getClassLoader()), null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final e[] newArray(int i11) {
            return new e[i11];
        }
    }

    public /* synthetic */ e(Locale locale, Environment environment, String str, AnalyticsConfiguration analyticsConfiguration, Amount amount, Boolean bool, Boolean bool2, List list, String str2, Boolean bool3, Boolean bool4, Boolean bool5, o oVar, i iVar, InstallmentConfiguration installmentConfiguration, ne.a aVar, ad.b bVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(locale, environment, str, analyticsConfiguration, amount, bool, bool2, list, str2, bool3, bool4, bool5, oVar, iVar, installmentConfiguration, aVar, bVar);
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final Boolean getIsStorePaymentFieldVisible() {
        return this.isStorePaymentFieldVisible;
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

    /* JADX INFO: renamed from: f, reason: from getter */
    public final ne.a getAddressConfiguration() {
        return this.addressConfiguration;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final InstallmentConfiguration getInstallmentConfiguration() {
        return this.installmentConfiguration;
    }

    @Override // ef.m
    /* JADX INFO: renamed from: h, reason: from getter */
    public String getClientKey() {
        return this.clientKey;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final i getKcpAuthVisibility() {
        return this.kcpAuthVisibility;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getShopperReference() {
        return this.shopperReference;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final o getSocialSecurityNumberVisibility() {
        return this.socialSecurityNumberVisibility;
    }

    public final List<CardBrand> u() {
        return this.supportedCardBrands;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final Boolean getIsHideCvc() {
        return this.isHideCvc;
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
        Boolean bool2 = this.isHolderNameRequired;
        if (bool2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        List<CardBrand> list = this.supportedCardBrands;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            Iterator<CardBrand> it = list.iterator();
            while (it.hasNext()) {
                parcel.writeParcelable(it.next(), flags);
            }
        }
        parcel.writeString(this.shopperReference);
        Boolean bool3 = this.isStorePaymentFieldVisible;
        if (bool3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Boolean bool4 = this.isHideCvc;
        if (bool4 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool4.booleanValue() ? 1 : 0);
        }
        Boolean bool5 = this.isHideCvcStoredCard;
        if (bool5 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool5.booleanValue() ? 1 : 0);
        }
        o oVar = this.socialSecurityNumberVisibility;
        if (oVar == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(oVar.name());
        }
        i iVar = this.kcpAuthVisibility;
        if (iVar == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(iVar.name());
        }
        InstallmentConfiguration installmentConfiguration = this.installmentConfiguration;
        if (installmentConfiguration == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            installmentConfiguration.writeToParcel(parcel, flags);
        }
        parcel.writeParcelable(this.addressConfiguration, flags);
        parcel.writeParcelable(this.genericActionConfiguration, flags);
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final Boolean getIsHideCvcStoredCard() {
        return this.isHideCvcStoredCard;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final Boolean getIsHolderNameRequired() {
        return this.isHolderNameRequired;
    }

    private e(Locale locale, Environment environment, String str, AnalyticsConfiguration analyticsConfiguration, Amount amount, Boolean bool, Boolean bool2, List<CardBrand> list, String str2, Boolean bool3, Boolean bool4, Boolean bool5, o oVar, i iVar, InstallmentConfiguration installmentConfiguration, ne.a aVar, ad.b bVar) {
        this.shopperLocale = locale;
        this.environment = environment;
        this.clientKey = str;
        this.analyticsConfiguration = analyticsConfiguration;
        this.amount = amount;
        this.isSubmitButtonVisible = bool;
        this.isHolderNameRequired = bool2;
        this.supportedCardBrands = list;
        this.shopperReference = str2;
        this.isStorePaymentFieldVisible = bool3;
        this.isHideCvc = bool4;
        this.isHideCvcStoredCard = bool5;
        this.socialSecurityNumberVisibility = oVar;
        this.kcpAuthVisibility = iVar;
        this.installmentConfiguration = installmentConfiguration;
        this.addressConfiguration = aVar;
        this.genericActionConfiguration = bVar;
    }
}
