package eg;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.components.core.paymentmethod.CardPaymentMethod;
import com.adyen.checkout.core.Environment;
import com.adyen.threeds2.R;
import df.AnalyticsConfiguration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import kg.DropInPaymentMethodInformation;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;

/* JADX INFO: compiled from: DropInConfiguration.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b%\b\u0007\u0018\u00002\u00020\u0001:\u0001'B¯\u0001\b\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\"\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\fj\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001`\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\"\u0010\u0018\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00170\fj\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0017`\r¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J \u0010%\u001a\u00020$2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b%\u0010&R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u00103\u001a\u0004\b4\u00105R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R0\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\fj\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001`\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010:R\u001a\u0010\u0010\u001a\u00020\u000f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b4\u0010;\u001a\u0004\b<\u0010=R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b1\u0010>\u001a\u0004\b?\u0010@R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b<\u0010>\u001a\u0004\bA\u0010@R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bB\u0010>\u001a\u0004\bC\u0010@R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\b6\u0010FR6\u0010\u0018\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00170\fj\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0017`\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bG\u0010:\u001a\u0004\bD\u0010H¨\u0006I"}, d2 = {"Leg/e;", "Lef/m;", "Ljava/util/Locale;", "shopperLocale", "Lcom/adyen/checkout/core/Environment;", "environment", "", "clientKey", "Ldf/g;", "analyticsConfiguration", "Lcom/adyen/checkout/components/core/Amount;", "amount", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "availablePaymentConfigs", "Lad/b;", "genericActionConfiguration", "", "showPreselectedStoredPaymentMethod", "skipListWhenSinglePaymentMethod", "isRemovingStoredPaymentMethodsEnabled", "Landroid/os/Bundle;", "additionalDataForDropInService", "Lkg/f;", "overriddenPaymentMethodInformation", "<init>", "(Ljava/util/Locale;Lcom/adyen/checkout/core/Environment;Ljava/lang/String;Ldf/g;Lcom/adyen/checkout/components/core/Amount;Ljava/util/HashMap;Lad/b;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Landroid/os/Bundle;Ljava/util/HashMap;)V", "Ldf/i;", "z", "()Ldf/i;", "", "describeContents", "()I", "Landroid/os/Parcel;", "parcel", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "a", "Ljava/util/Locale;", "s", "()Ljava/util/Locale;", "b", "Lcom/adyen/checkout/core/Environment;", "d", "()Lcom/adyen/checkout/core/Environment;", "c", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "Ldf/g;", "g", "()Ldf/g;", "e", "Lcom/adyen/checkout/components/core/Amount;", "f", "()Lcom/adyen/checkout/components/core/Amount;", "Ljava/util/HashMap;", "Lad/b;", "i", "()Lad/b;", "Ljava/lang/Boolean;", "u", "()Ljava/lang/Boolean;", "w", "j", "y", "k", "Landroid/os/Bundle;", "()Landroid/os/Bundle;", "l", "()Ljava/util/HashMap;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
@l30.e
public final class e implements ef.m {
    public static final Parcelable.Creator<e> CREATOR = new b();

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
    private final HashMap<String, ef.m> availablePaymentConfigs;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final ad.b genericActionConfiguration;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final Boolean showPreselectedStoredPaymentMethod;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final Boolean skipListWhenSinglePaymentMethod;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final Boolean isRemovingStoredPaymentMethodsEnabled;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final Bundle additionalDataForDropInService;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final HashMap<String, DropInPaymentMethodInformation> overriddenPaymentMethodInformation;

    /* JADX INFO: compiled from: DropInConfiguration.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0012\u0010\u000eJ\u0017\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0017\u0010\u0018R0\u0010\u001e\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001a0\u0019j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001a`\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR0\u0010!\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001f0\u0019j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001f`\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001dR$\u0010(\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010\u000f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010#\u001a\u0004\b)\u0010%\"\u0004\b*\u0010'R$\u0010+\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010#\u001a\u0004\b+\u0010%\"\u0004\b,\u0010'R$\u00103\u001a\u0004\u0018\u00010-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u00064"}, d2 = {"Leg/e$a;", "Lbd/b;", "Leg/e;", "Landroid/content/Context;", "context", "Lcom/adyen/checkout/core/Environment;", "environment", "", "clientKey", "<init>", "(Landroid/content/Context;Lcom/adyen/checkout/core/Environment;Ljava/lang/String;)V", "", "showStoredPaymentMethod", "m", "(Z)Leg/e$a;", "skipListWhenSinglePaymentMethod", "n", "isEnabled", "l", "Lne/e;", "cardConfiguration", "j", "(Lne/e;)Leg/e$a;", "k", "()Leg/e;", "Ljava/util/HashMap;", "Lef/m;", "Lkotlin/collections/HashMap;", "g", "Ljava/util/HashMap;", "availablePaymentConfigs", "Lkg/f;", "h", "overriddenPaymentMethodInformation", "i", "Ljava/lang/Boolean;", "getShowPreselectedStoredPaymentMethod", "()Ljava/lang/Boolean;", "setShowPreselectedStoredPaymentMethod", "(Ljava/lang/Boolean;)V", "showPreselectedStoredPaymentMethod", "getSkipListWhenSinglePaymentMethod", "setSkipListWhenSinglePaymentMethod", "isRemovingStoredPaymentMethodsEnabled", "setRemovingStoredPaymentMethodsEnabled", "Landroid/os/Bundle;", "Landroid/os/Bundle;", "getAdditionalDataForDropInService", "()Landroid/os/Bundle;", "setAdditionalDataForDropInService", "(Landroid/os/Bundle;)V", "additionalDataForDropInService", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    @l30.e
    public static final class a extends bd.b<e, a> {

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private final HashMap<String, ef.m> availablePaymentConfigs;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private final HashMap<String, DropInPaymentMethodInformation> overriddenPaymentMethodInformation;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private Boolean showPreselectedStoredPaymentMethod;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        private Boolean skipListWhenSinglePaymentMethod;

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
        private Boolean isRemovingStoredPaymentMethodsEnabled;

        /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
        private Bundle additionalDataForDropInService;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        @l30.e
        public a(Context context, Environment environment, String clientKey) {
            super(context, environment, clientKey);
            s.i(context, "context");
            s.i(environment, "environment");
            s.i(clientKey, "clientKey");
            this.availablePaymentConfigs = new HashMap<>();
            this.overriddenPaymentMethodInformation = new HashMap<>();
        }

        @l30.e
        public final a j(ne.e cardConfiguration) {
            s.i(cardConfiguration, "cardConfiguration");
            this.availablePaymentConfigs.put(CardPaymentMethod.PAYMENT_METHOD_TYPE, cardConfiguration);
            return this;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // ef.h
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public e b() {
            return new e(getShopperLocale(), getEnvironment(), getClientKey(), getAnalyticsConfiguration(), getAmount(), this.availablePaymentConfigs, getGenericActionConfigurationBuilder().a(), this.showPreselectedStoredPaymentMethod, this.skipListWhenSinglePaymentMethod, this.isRemovingStoredPaymentMethodsEnabled, this.additionalDataForDropInService, this.overriddenPaymentMethodInformation, null);
        }

        @l30.e
        public final a l(boolean isEnabled) {
            this.isRemovingStoredPaymentMethodsEnabled = Boolean.valueOf(isEnabled);
            return this;
        }

        @l30.e
        public final a m(boolean showStoredPaymentMethod) {
            this.showPreselectedStoredPaymentMethod = Boolean.valueOf(showStoredPaymentMethod);
            return this;
        }

        @l30.e
        public final a n(boolean skipListWhenSinglePaymentMethod) {
            this.skipListWhenSinglePaymentMethod = Boolean.valueOf(skipListWhenSinglePaymentMethod);
            return this;
        }
    }

    /* JADX INFO: compiled from: DropInConfiguration.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements Parcelable.Creator<e> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final e createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            Locale locale = (Locale) parcel.readSerializable();
            Environment environment = (Environment) parcel.readParcelable(e.class.getClassLoader());
            String string = parcel.readString();
            AnalyticsConfiguration analyticsConfiguration = (AnalyticsConfiguration) parcel.readParcelable(e.class.getClassLoader());
            Amount amount = (Amount) parcel.readParcelable(e.class.getClassLoader());
            int i11 = parcel.readInt();
            HashMap map = new HashMap(i11);
            int i12 = 0;
            for (int i13 = 0; i13 != i11; i13++) {
                map.put(parcel.readString(), parcel.readParcelable(e.class.getClassLoader()));
            }
            ad.b bVar = (ad.b) parcel.readParcelable(e.class.getClassLoader());
            Boolean boolValueOf = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            Boolean boolValueOf2 = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            Boolean boolValueOf3 = parcel.readInt() != 0 ? Boolean.valueOf(parcel.readInt() != 0) : null;
            Bundle bundle = parcel.readBundle(e.class.getClassLoader());
            int i14 = parcel.readInt();
            HashMap map2 = new HashMap(i14);
            while (i12 != i14) {
                map2.put(parcel.readString(), DropInPaymentMethodInformation.CREATOR.createFromParcel(parcel));
                i12++;
                bundle = bundle;
            }
            return new e(locale, environment, string, analyticsConfiguration, amount, map, bVar, boolValueOf, boolValueOf2, boolValueOf3, bundle, map2, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final e[] newArray(int i11) {
            return new e[i11];
        }
    }

    /* JADX INFO: compiled from: DropInConfiguration.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ldf/i;", "Ll30/j0;", "a", "(Ldf/i;)V"}, k = 3, mv = {1, 9, 0})
    static final class c extends u implements z30.l<df.i, j0> {
        c() {
            super(1);
        }

        public final void a(df.i $receiver) {
            s.i($receiver, "$this$$receiver");
            $receiver.e("DROP_IN_CONFIG_KEY", e.this);
            for (Map.Entry entry : e.this.availablePaymentConfigs.entrySet()) {
                $receiver.e((String) entry.getKey(), (ef.m) entry.getValue());
            }
            Iterator<T> it = e.this.getGenericActionConfiguration().a().iterator();
            while (it.hasNext()) {
                $receiver.a((ef.m) it.next());
            }
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(df.i iVar) {
            a(iVar);
            return j0.f45804a;
        }
    }

    public /* synthetic */ e(Locale locale, Environment environment, String str, AnalyticsConfiguration analyticsConfiguration, Amount amount, HashMap map, ad.b bVar, Boolean bool, Boolean bool2, Boolean bool3, Bundle bundle, HashMap map2, DefaultConstructorMarker defaultConstructorMarker) {
        this(locale, environment, str, analyticsConfiguration, amount, map, bVar, bool, bool2, bool3, bundle, map2);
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

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Bundle getAdditionalDataForDropInService() {
        return this.additionalDataForDropInService;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public Amount getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public AnalyticsConfiguration getAnalyticsConfiguration() {
        return this.analyticsConfiguration;
    }

    @Override // ef.m
    /* JADX INFO: renamed from: h, reason: from getter */
    public String getClientKey() {
        return this.clientKey;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final ad.b getGenericActionConfiguration() {
        return this.genericActionConfiguration;
    }

    public final HashMap<String, DropInPaymentMethodInformation> k() {
        return this.overriddenPaymentMethodInformation;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public Locale getShopperLocale() {
        return this.shopperLocale;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final Boolean getShowPreselectedStoredPaymentMethod() {
        return this.showPreselectedStoredPaymentMethod;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final Boolean getSkipListWhenSinglePaymentMethod() {
        return this.skipListWhenSinglePaymentMethod;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        s.i(parcel, "out");
        parcel.writeSerializable(this.shopperLocale);
        parcel.writeParcelable(this.environment, flags);
        parcel.writeString(this.clientKey);
        parcel.writeParcelable(this.analyticsConfiguration, flags);
        parcel.writeParcelable(this.amount, flags);
        HashMap<String, ef.m> map = this.availablePaymentConfigs;
        parcel.writeInt(map.size());
        for (Map.Entry<String, ef.m> entry : map.entrySet()) {
            parcel.writeString(entry.getKey());
            parcel.writeParcelable(entry.getValue(), flags);
        }
        parcel.writeParcelable(this.genericActionConfiguration, flags);
        Boolean bool = this.showPreselectedStoredPaymentMethod;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.skipListWhenSinglePaymentMethod;
        if (bool2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.isRemovingStoredPaymentMethodsEnabled;
        if (bool3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        parcel.writeBundle(this.additionalDataForDropInService);
        HashMap<String, DropInPaymentMethodInformation> map2 = this.overriddenPaymentMethodInformation;
        parcel.writeInt(map2.size());
        for (Map.Entry<String, DropInPaymentMethodInformation> entry2 : map2.entrySet()) {
            parcel.writeString(entry2.getKey());
            entry2.getValue().writeToParcel(parcel, flags);
        }
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final Boolean getIsRemovingStoredPaymentMethodsEnabled() {
        return this.isRemovingStoredPaymentMethodsEnabled;
    }

    public final df.i z() {
        return new df.i(getEnvironment(), getClientKey(), getShopperLocale(), getAmount(), getAnalyticsConfiguration(), new c());
    }

    private e(Locale locale, Environment environment, String str, AnalyticsConfiguration analyticsConfiguration, Amount amount, HashMap<String, ef.m> map, ad.b bVar, Boolean bool, Boolean bool2, Boolean bool3, Bundle bundle, HashMap<String, DropInPaymentMethodInformation> map2) {
        this.shopperLocale = locale;
        this.environment = environment;
        this.clientKey = str;
        this.analyticsConfiguration = analyticsConfiguration;
        this.amount = amount;
        this.availablePaymentConfigs = map;
        this.genericActionConfiguration = bVar;
        this.showPreselectedStoredPaymentMethod = bool;
        this.skipListWhenSinglePaymentMethod = bool2;
        this.isRemovingStoredPaymentMethodsEnabled = bool3;
        this.additionalDataForDropInService = bundle;
        this.overriddenPaymentMethodInformation = map2;
    }
}
