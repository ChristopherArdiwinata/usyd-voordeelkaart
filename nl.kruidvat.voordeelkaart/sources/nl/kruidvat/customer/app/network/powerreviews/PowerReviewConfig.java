package nl.kruidvat.customer.app.network.powerreviews;

import android.content.Context;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.OTCCPAGeolocationConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import nl.kruidvat.customer.app.core.KVApp;

/* JADX INFO: renamed from: nl.kruidvat.customer.app.network.powerreviews.a, reason: from toString */
/* JADX INFO: compiled from: PowerReviewConfig.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 \u001c2\u00020\u0001:\u0002\u0017\u0013B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0017\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001b\u0010\u001a¨\u0006\u001d"}, d2 = {"Lnl/kruidvat/customer/app/network/powerreviews/a;", "", "", "merchantId", "", "apiKey", "Lnl/kruidvat/customer/app/network/powerreviews/a$b;", "locale", "pageLocale", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Lnl/kruidvat/customer/app/network/powerreviews/a$b;Lnl/kruidvat/customer/app/network/powerreviews/a$b;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Integer;", "c", "()Ljava/lang/Integer;", "b", "Ljava/lang/String;", "Lnl/kruidvat/customer/app/network/powerreviews/a$b;", "()Lnl/kruidvat/customer/app/network/powerreviews/a$b;", "d", "e", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class PowerReviewConfig {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final Integer merchantId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String apiKey;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final b locale;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final b pageLocale;

    /* JADX INFO: renamed from: nl.kruidvat.customer.app.network.powerreviews.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: PowerReviewConfig.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lnl/kruidvat/customer/app/network/powerreviews/a$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lnl/kruidvat/customer/app/network/powerreviews/a;", "a", "(Landroid/content/Context;)Lnl/kruidvat/customer/app/network/powerreviews/a;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {

        /* JADX INFO: renamed from: nl.kruidvat.customer.app.network.powerreviews.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PowerReviewConfig.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final /* synthetic */ class C0822a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f52913a;

            static {
                int[] iArr = new int[nl.kruidvat.customer.app.core.a.values().length];
                try {
                    iArr[nl.kruidvat.customer.app.core.a.NL.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[nl.kruidvat.customer.app.core.a.BE_NL.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[nl.kruidvat.customer.app.core.a.BE_FR.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f52913a = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PowerReviewConfig a(Context context) {
            Double d11;
            s.i(context, "context");
            KVApp.Companion companion = KVApp.INSTANCE;
            nl.kruidvat.customer.app.core.a aVarF = companion.get().F();
            String lang = aVarF.getSupportedEnvironment().getLang();
            String strD = companion.get().D(lang, aa0.a.PowerReviewsApiKey);
            Map map = (Map) companion.a(context, aa0.a.PowerReviewsMerchant);
            Integer numValueOf = (map == null || (d11 = (Double) map.get(lang)) == null) ? null : Integer.valueOf((int) d11.doubleValue());
            int i11 = C0822a.f52913a[aVarF.ordinal()];
            if (i11 == 1) {
                b bVar = b.NL;
                return new PowerReviewConfig(numValueOf, strD, bVar, bVar);
            }
            if (i11 == 2) {
                return new PowerReviewConfig(numValueOf, strD, b.ALL, b.BE_NL);
            }
            if (i11 == 3) {
                return new PowerReviewConfig(numValueOf, strD, b.ALL, b.BE_FR);
            }
            throw new NoWhenBranchMatchedException();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: nl.kruidvat.customer.app.network.powerreviews.a$b */
    /* JADX INFO: compiled from: PowerReviewConfig.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lnl/kruidvat/customer/app/network/powerreviews/a$b;", "", "", "code", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "ALL", "NL", "BE_FR", "BE_NL", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b {
        private static final /* synthetic */ r30.a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        private final String code;
        public static final b ALL = new b("ALL", 0, OTCCPAGeolocationConstants.ALL);
        public static final b NL = new b("NL", 1, "nl_NL");
        public static final b BE_FR = new b("BE_FR", 2, "fr_BE");
        public static final b BE_NL = new b("BE_NL", 3, "nl_BE");

        static {
            b[] bVarArrA = a();
            $VALUES = bVarArrA;
            $ENTRIES = r30.b.a(bVarArrA);
        }

        private b(String str, int i11, String str2) {
            this.code = str2;
        }

        private static final /* synthetic */ b[] a() {
            return new b[]{ALL, NL, BE_FR, BE_NL};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getCode() {
            return this.code;
        }
    }

    public PowerReviewConfig(Integer num, String str, b bVar, b bVar2) {
        this.merchantId = num;
        this.apiKey = str;
        this.locale = bVar;
        this.pageLocale = bVar2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getApiKey() {
        return this.apiKey;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final b getLocale() {
        return this.locale;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Integer getMerchantId() {
        return this.merchantId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final b getPageLocale() {
        return this.pageLocale;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PowerReviewConfig)) {
            return false;
        }
        PowerReviewConfig powerReviewConfig = (PowerReviewConfig) other;
        return s.e(this.merchantId, powerReviewConfig.merchantId) && s.e(this.apiKey, powerReviewConfig.apiKey) && this.locale == powerReviewConfig.locale && this.pageLocale == powerReviewConfig.pageLocale;
    }

    public int hashCode() {
        Integer num = this.merchantId;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.apiKey;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        b bVar = this.locale;
        int iHashCode3 = (iHashCode2 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        b bVar2 = this.pageLocale;
        return iHashCode3 + (bVar2 != null ? bVar2.hashCode() : 0);
    }

    public String toString() {
        return "PowerReviewConfig(merchantId=" + this.merchantId + ", apiKey=" + this.apiKey + ", locale=" + this.locale + ", pageLocale=" + this.pageLocale + ")";
    }
}
