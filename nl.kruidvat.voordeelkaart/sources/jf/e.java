package jf;

import android.app.Application;
import android.os.Build;
import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.components.core.internal.data.model.AnalyticsSetupRequest;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.OTCCPAGeolocationConstants;
import ff.f;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: DefaultAnalyticsSetupProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u0000 &2\u00020\u0001:\u0001\u001aBC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001eR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001fR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, d2 = {"Ljf/e;", "Ljf/b;", "Landroid/app/Application;", "application", "Ljava/util/Locale;", "shopperLocale", "", "isCreatedByDropIn", "Lof/d;", "analyticsLevel", "Lcom/adyen/checkout/components/core/Amount;", "amount", "Lff/f;", "source", "", "sessionId", "<init>", "(Landroid/app/Application;Ljava/util/Locale;ZLof/d;Lcom/adyen/checkout/components/core/Amount;Lff/f;Ljava/lang/String;)V", "c", "(Z)Ljava/lang/String;", "b", "(Lff/f;)Ljava/lang/String;", "analyticsParamsLevel", "d", "(Lof/d;)Ljava/lang/String;", "Lcom/adyen/checkout/components/core/internal/data/model/AnalyticsSetupRequest;", "a", "()Lcom/adyen/checkout/components/core/internal/data/model/AnalyticsSetupRequest;", "Landroid/app/Application;", "Ljava/util/Locale;", "Z", "Lof/d;", "e", "Lcom/adyen/checkout/components/core/Amount;", "f", "Lff/f;", "g", "Ljava/lang/String;", "h", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e implements jf.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Application application;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Locale shopperLocale;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final boolean isCreatedByDropIn;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final of.d analyticsLevel;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Amount amount;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final f source;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final String sessionId;

    /* JADX INFO: compiled from: DefaultAnalyticsSetupProvider.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f41982a;

        static {
            int[] iArr = new int[of.d.values().length];
            try {
                iArr[of.d.INITIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[of.d.ALL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f41982a = iArr;
        }
    }

    public e(Application application, Locale shopperLocale, boolean z11, of.d analyticsLevel, Amount amount, f source, String str) {
        s.i(application, "application");
        s.i(shopperLocale, "shopperLocale");
        s.i(analyticsLevel, "analyticsLevel");
        s.i(source, "source");
        this.application = application;
        this.shopperLocale = shopperLocale;
        this.isCreatedByDropIn = z11;
        this.analyticsLevel = analyticsLevel;
        this.amount = amount;
        this.source = source;
        this.sessionId = str;
    }

    private final String b(f source) {
        if (source instanceof f.DropIn) {
            return "dropin";
        }
        if (source instanceof f.PaymentComponent) {
            return ((f.PaymentComponent) source).getPaymentMethodType();
        }
        throw new NoWhenBranchMatchedException();
    }

    private final String c(boolean isCreatedByDropIn) {
        return isCreatedByDropIn ? "dropin" : "components";
    }

    private final String d(of.d analyticsParamsLevel) {
        int i11 = b.f41982a[analyticsParamsLevel.ordinal()];
        if (i11 == 1) {
            return "initial";
        }
        if (i11 == 2) {
            return OTCCPAGeolocationConstants.ALL;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // jf.b
    public AnalyticsSetupRequest a() {
        ff.e eVar = ff.e.f30293a;
        String strB = eVar.b();
        String strA = eVar.a();
        String languageTag = this.shopperLocale.toLanguageTag();
        String strB2 = b(this.source);
        String strC = c(this.isCreatedByDropIn);
        String strD = d(this.analyticsLevel);
        String str = Build.BRAND;
        String str2 = Build.MODEL;
        String packageName = this.application.getPackageName();
        String strValueOf = String.valueOf(Build.VERSION.SDK_INT);
        int i11 = this.application.getResources().getDisplayMetrics().widthPixels;
        return new AnalyticsSetupRequest(strB, "android", strA, languageTag, strB2, strC, strD, str, str2, packageName, strValueOf, null, Integer.valueOf(i11), this.source.a(), this.amount, this.sessionId);
    }
}
