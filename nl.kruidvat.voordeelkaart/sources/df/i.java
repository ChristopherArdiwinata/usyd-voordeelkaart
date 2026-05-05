package df;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.core.Environment;
import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.threeds2.R;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;

/* JADX INFO: compiled from: CheckoutConfiguration.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u001b\n\u0002\u0010%\n\u0002\b\u0004\b\u0007\u0018\u0000 F2\u00020\u0001:\u00010B]\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012BS\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0013B\u0011\b\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0011\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ#\u0010 \u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u001f*\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u0004H\u0007¢\u0006\u0004\b \u0010!J)\u0010$\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u001f*\u00020\u00012\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\"H\u0007¢\u0006\u0004\b$\u0010%J\u001f\u0010)\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u00142\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020'H\u0016¢\u0006\u0004\b+\u0010,R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010-\u001a\u0004\b.\u0010/R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b.\u00108\u001a\u0004\b9\u0010:R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010;\u001a\u0004\b<\u0010=R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b$\u0010>\u001a\u0004\b?\u0010@R&\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b9\u0010A\u0012\u0004\bB\u0010\u0018R \u0010E\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010D¨\u0006G"}, d2 = {"Ldf/i;", "Lef/m;", "Lcom/adyen/checkout/core/Environment;", "environment", "", "clientKey", "Ljava/util/Locale;", "shopperLocale", "Lcom/adyen/checkout/components/core/Amount;", "amount", "Ldf/g;", "analyticsConfiguration", "", "isSubmitButtonVisible", "Lkotlin/Function1;", "Ll30/j0;", "configurationBlock", "<init>", "(Lcom/adyen/checkout/core/Environment;Ljava/lang/String;Ljava/util/Locale;Lcom/adyen/checkout/components/core/Amount;Ldf/g;Ljava/lang/Boolean;Lz30/l;)V", "(Lcom/adyen/checkout/core/Environment;Ljava/lang/String;Ljava/util/Locale;Lcom/adyen/checkout/components/core/Amount;Ldf/g;Lz30/l;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "w", "()V", "key", "configuration", "e", "(Ljava/lang/String;Lef/m;)V", "a", "(Lef/m;)V", "T", "k", "(Ljava/lang/String;)Lef/m;", "Ljava/lang/Class;", "configClass", "f", "(Ljava/lang/Class;)Lef/m;", "dest", "", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "Lcom/adyen/checkout/core/Environment;", "d", "()Lcom/adyen/checkout/core/Environment;", "b", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "c", "Ljava/util/Locale;", "s", "()Ljava/util/Locale;", "Lcom/adyen/checkout/components/core/Amount;", "g", "()Lcom/adyen/checkout/components/core/Amount;", "Ldf/g;", "i", "()Ldf/g;", "Ljava/lang/Boolean;", "u", "()Ljava/lang/Boolean;", "Lz30/l;", "getConfigurationBlock$annotations", "", "Ljava/util/Map;", "availableConfigurations", "CREATOR", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i implements ef.m {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Environment environment;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String clientKey;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Locale shopperLocale;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Amount amount;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final AnalyticsConfiguration analyticsConfiguration;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final Boolean isSubmitButtonVisible;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final z30.l<i, j0> configurationBlock;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final Map<String, ef.m> availableConfigurations;

    /* JADX INFO: compiled from: CheckoutConfiguration.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ldf/i;", "Ll30/j0;", "a", "(Ldf/i;)V"}, k = 3, mv = {1, 9, 0})
    static final class a extends u implements z30.l<i, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f24078b = new a();

        a() {
            super(1);
        }

        public final void a(i iVar) {
            s.i(iVar, "$this$null");
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(i iVar) {
            a(iVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: df.i$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CheckoutConfiguration.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Ldf/i$b;", "Landroid/os/Parcelable$Creator;", "Ldf/i;", "<init>", "()V", "Landroid/os/Parcel;", "source", "a", "(Landroid/os/Parcel;)Ldf/i;", "", "size", "", "b", "(I)[Ldf/i;", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion implements Parcelable.Creator<i> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public i createFromParcel(Parcel source) {
            s.i(source, "source");
            return new i(source, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public i[] newArray(int size) {
            return new i[size];
        }

        private Companion() {
        }
    }

    public /* synthetic */ i(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
        this(parcel);
    }

    private final void w() {
        Locale shopperLocale = getShopperLocale();
        if (shopperLocale == null || xf.d.b(shopperLocale)) {
            return;
        }
        throw new CheckoutException("Invalid shopper locale: " + getShopperLocale() + ".", null, 2, null);
    }

    public final void a(ef.m configuration) {
        s.i(configuration, "configuration");
        Map<String, ef.m> map = this.availableConfigurations;
        String name = configuration.getClass().getName();
        s.h(name, "getName(...)");
        map.put(name, configuration);
    }

    @Override // ef.m
    /* JADX INFO: renamed from: d, reason: from getter */
    public Environment getEnvironment() {
        return this.environment;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 1;
    }

    public final void e(String key, ef.m configuration) {
        s.i(key, "key");
        s.i(configuration, "configuration");
        this.availableConfigurations.put(key, configuration);
    }

    public final <T extends ef.m> T f(Class<T> configClass) {
        s.i(configClass, "configClass");
        ef.m mVar = this.availableConfigurations.get(configClass.getName());
        if (mVar instanceof ef.m) {
            return (T) mVar;
        }
        return null;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public Amount getAmount() {
        return this.amount;
    }

    @Override // ef.m
    /* JADX INFO: renamed from: h, reason: from getter */
    public String getClientKey() {
        return this.clientKey;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public AnalyticsConfiguration getAnalyticsConfiguration() {
        return this.analyticsConfiguration;
    }

    public final <T extends ef.m> T k(String key) {
        s.i(key, "key");
        ef.m mVar = this.availableConfigurations.get(key);
        if (mVar instanceof ef.m) {
            return (T) mVar;
        }
        return null;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public Locale getShopperLocale() {
        return this.shopperLocale;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final Boolean getIsSubmitButtonVisible() {
        return this.isSubmitButtonVisible;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeSerializable(getShopperLocale());
        dest.writeParcelable(getEnvironment(), flags);
        dest.writeString(getClientKey());
        dest.writeParcelable(getAmount(), flags);
        dest.writeParcelable(getAnalyticsConfiguration(), flags);
        dest.writeValue(this.isSubmitButtonVisible);
        dest.writeInt(this.availableConfigurations.size());
        for (Map.Entry<String, ef.m> entry : this.availableConfigurations.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeSerializable(entry.getValue().getClass());
            dest.writeParcelable(entry.getValue(), flags);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public i(Environment environment, String clientKey, Locale locale, Amount amount, AnalyticsConfiguration analyticsConfiguration, Boolean bool, z30.l<? super i, j0> configurationBlock) {
        s.i(environment, "environment");
        s.i(clientKey, "clientKey");
        s.i(configurationBlock, "configurationBlock");
        this.environment = environment;
        this.clientKey = clientKey;
        this.shopperLocale = locale;
        this.amount = amount;
        this.analyticsConfiguration = analyticsConfiguration;
        this.isSubmitButtonVisible = bool;
        this.configurationBlock = configurationBlock;
        this.availableConfigurations = new LinkedHashMap();
        configurationBlock.invoke(this);
        w();
    }

    public /* synthetic */ i(Environment environment, String str, Locale locale, Amount amount, AnalyticsConfiguration analyticsConfiguration, Boolean bool, z30.l lVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(environment, str, (i11 & 4) != 0 ? null : locale, (i11 & 8) != 0 ? null : amount, (i11 & 16) != 0 ? null : analyticsConfiguration, (i11 & 32) != 0 ? null : bool, (i11 & 64) != 0 ? a.f24078b : lVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public i(Environment environment, String clientKey, Locale locale, Amount amount, AnalyticsConfiguration analyticsConfiguration, z30.l<? super i, j0> configurationBlock) {
        this(environment, clientKey, locale, amount, analyticsConfiguration, null, configurationBlock);
        s.i(environment, "environment");
        s.i(clientKey, "clientKey");
        s.i(configurationBlock, "configurationBlock");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private i(Parcel parcel) {
        Serializable serializable = parcel.readSerializable();
        Locale locale = serializable instanceof Locale ? (Locale) serializable : null;
        Parcelable parcelable = parcel.readParcelable(Environment.class.getClassLoader());
        if (parcelable != null) {
            Environment environment = (Environment) parcelable;
            String string = parcel.readString();
            if (string != null) {
                Amount amount = (Amount) parcel.readParcelable(Amount.class.getClassLoader());
                AnalyticsConfiguration analyticsConfiguration = (AnalyticsConfiguration) parcel.readParcelable(AnalyticsConfiguration.class.getClassLoader());
                Object value = parcel.readValue(null);
                Boolean bool = value instanceof Boolean ? (Boolean) value : null;
                s.f(string);
                this(environment, string, locale, amount, analyticsConfiguration, bool, null, 64, null);
                int i11 = parcel.readInt();
                for (int i12 = 0; i12 < i11; i12++) {
                    String string2 = parcel.readString();
                    if (string2 != null) {
                        s.h(string2, "requireNotNull(...)");
                        Serializable serializable2 = parcel.readSerializable();
                        s.g(serializable2, "null cannot be cast to non-null type java.lang.Class<com.adyen.checkout.components.core.internal.Configuration>");
                        Parcelable parcelable2 = parcel.readParcelable(((Class) serializable2).getClassLoader());
                        if (parcelable2 != null) {
                            s.h(parcelable2, "requireNotNull(...)");
                            this.availableConfigurations.put(string2, (ef.m) parcelable2);
                        } else {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                    } else {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                }
                return;
            }
            throw new IllegalArgumentException("Required value was null.");
        }
        throw new IllegalArgumentException("Required value was null.");
    }
}
