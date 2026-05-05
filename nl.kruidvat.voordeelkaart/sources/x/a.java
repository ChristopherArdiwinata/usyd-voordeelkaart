package x;

import android.app.Application;
import android.content.SharedPreferences;
import androidx.view.AbstractC1396f0;
import androidx.view.C1387b;
import androidx.view.ViewModelProvider;
import androidx.view.d1;
import androidx.view.k0;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import f.x;
import i.f;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import n.BannerData;
import s.u;
import x60.r;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001=B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000f\u0010\fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0013\u0010\fJ\u000f\u0010\u0014\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0014\u0010\fJ\u000f\u0010\u0015\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0015\u0010\fJ\u000f\u0010\u0016\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0016\u0010\fJ\u000f\u0010\u0017\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0017\u0010\fJ\u000f\u0010\u0018\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0018\u0010\fJ\u000f\u0010\u0019\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0019\u0010\fJ\u000f\u0010\u001a\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u001a\u0010\fJ\u000f\u0010\u001b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u001b\u0010\fJ\u000f\u0010\u001c\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u001c\u0010\fJ\u000f\u0010\u001d\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u001d\u0010\fJ\u000f\u0010\u001e\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u001e\u0010\fJ\u000f\u0010\u001f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u001f\u0010\fJ\u000f\u0010 \u001a\u0004\u0018\u00010\n¢\u0006\u0004\b \u0010\fJ\u000f\u0010!\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b!\u0010\fJ\u000f\u0010\"\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\"\u0010\fJ\u0015\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020%¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020%¢\u0006\u0004\b*\u0010)J\r\u0010+\u001a\u00020%¢\u0006\u0004\b+\u0010)J\u0015\u0010.\u001a\u00020-2\u0006\u0010,\u001a\u00020\n¢\u0006\u0004\b.\u0010/R\u001a\u00102\u001a\b\u0012\u0004\u0012\u000201008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001d\u00105\u001a\b\u0012\u0004\u0012\u000201048\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00109\u001a\u0004\b:\u0010;R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010<¨\u0006>"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/viewmodel/OTBannerViewModel;", "Landroidx/lifecycle/b;", "Landroid/app/Application;", "application", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "otPublishersHeadlessSDK", "Landroid/content/SharedPreferences;", "otSharedPreference", "<init>", "(Landroid/app/Application;Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;Landroid/content/SharedPreferences;)V", "", "getAcceptButtonBackgroundColor", "()Ljava/lang/String;", "getAcceptButtonTextColor", "getAdditionalDescriptionTextColor", "getAlertNoticeTextColor", "", "getBannerHeightRatio", "()D", "getBannerIABDescriptionText", "getBannerIABDescriptionTextColor", "getBannerIABTitleTextColor", "getBannerLayoutBackgroundColor", "getBannerTitleColor", "getCloseBannerButtonBackgroundColor", "getCloseBannerButtonTextColor", "getCloseBannerColor", "getCloseBannerTextColor", "getPreferenceCenterButtonBackgroundColor", "getPreferenceCenterButtonBorderColor", "getPreferenceCenterButtonTextColor", "getRejectButtonBackgroundColor", "getRejectButtonTextColor", "getSmallBannerTitleColor", "getSmallCloseButtonColor", "", "themeMode", "", "initializeData", "(I)Z", "isBannerLogoVisible", "()Z", "isBannerTopLayoutVisible", "isSmallBannerTopLayoutVisible", "type", "Ll30/j0;", "onSaveConsent", "(Ljava/lang/String;)V", "Landroidx/lifecycle/k0;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/BannerData;", "_bannerData", "Landroidx/lifecycle/k0;", "Landroidx/lifecycle/f0;", "bannerData", "Landroidx/lifecycle/f0;", "getBannerData", "()Landroidx/lifecycle/f0;", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "getOtPublishersHeadlessSDK", "()Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "Landroid/content/SharedPreferences;", "Factory", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a extends C1387b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final OTPublishersHeadlessSDK f85046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SharedPreferences f85047d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k0<BannerData> f85048e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AbstractC1396f0<BannerData> f85049f;

    /* JADX INFO: renamed from: x.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\n\u001a\u00028\u0000\"\b\b\u0000\u0010\u0007*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\f¨\u0006\r"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/viewmodel/OTBannerViewModel$Factory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Landroidx/lifecycle/d1;", "T", "Ljava/lang/Class;", "modelClass", "c", "(Ljava/lang/Class;)Landroidx/lifecycle/d1;", "Landroid/app/Application;", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class C1261a implements ViewModelProvider.Factory {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Application f85050b;

        public C1261a(Application application) {
            s.i(application, "application");
            this.f85050b = application;
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public <T extends d1> T c(Class<T> modelClass) {
            f fVar;
            s.i(modelClass, "modelClass");
            Application application = this.f85050b;
            boolean z11 = false;
            SharedPreferences sharedPreferences = application.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (x.v(new i.d(application, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                z11 = true;
                fVar = new f(application, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            } else {
                fVar = null;
            }
            if (z11) {
                sharedPreferences = fVar;
            }
            s.h(sharedPreferences, "OTSharedPreference(\n    …      ).sharedPreferences");
            return new a(this.f85050b, new OTPublishersHeadlessSDK(this.f85050b), sharedPreferences);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Application application, OTPublishersHeadlessSDK otPublishersHeadlessSDK, SharedPreferences otSharedPreference) {
        super(application);
        s.i(application, "application");
        s.i(otPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        s.i(otSharedPreference, "otSharedPreference");
        this.f85046c = otPublishersHeadlessSDK;
        this.f85047d = otSharedPreference;
        k0<BannerData> k0Var = new k0<>();
        this.f85048e = k0Var;
        this.f85049f = k0Var;
    }

    public final String u() {
        u uVar;
        s.c cVar;
        BannerData bannerDataE = this.f85048e.e();
        String str = (bannerDataE == null || (uVar = bannerDataE.otBannerUIProperty) == null || (cVar = uVar.f66829g) == null) ? null : cVar.f66730c;
        if (str == null || str.length() == 0) {
            str = null;
        }
        if (str != null) {
            return str;
        }
        BannerData bannerDataE2 = this.f85048e.e();
        if (bannerDataE2 != null) {
            return bannerDataE2.textColor;
        }
        return null;
    }

    public final void v(String type) {
        s.i(type, "type");
        this.f85046c.saveConsent(type);
    }

    public final String w() {
        String str;
        BannerData bannerDataE = this.f85048e.e();
        if (bannerDataE == null || (str = bannerDataE.bannerDPDDescription) == null) {
            return "";
        }
        BannerData bannerDataE2 = this.f85048e.e();
        String str2 = bannerDataE2 != null ? bannerDataE2.bannerDPDDescription : null;
        if (!Pattern.compile(".*\\<[^>]+>.*", 32).matcher(str2 != null ? str2 : "").matches()) {
            BannerData bannerDataE3 = this.f85048e.e();
            if (bannerDataE3 != null) {
                return bannerDataE3.a(str);
            }
            return null;
        }
        BannerData bannerDataE4 = this.f85048e.e();
        String str3 = bannerDataE4 != null ? bannerDataE4.bannerDPDDescription : null;
        s.f(str3);
        String strP = r.P(str3, "\\/", "/", false, 4, null);
        if (!r.V(strP, "[", false, 2, null) && !r.G(strP, "]", false, 2, null)) {
            return strP;
        }
        BannerData bannerDataE5 = this.f85048e.e();
        if (bannerDataE5 != null) {
            return bannerDataE5.a(strP);
        }
        return null;
    }

    public final String y() {
        u uVar;
        s.f fVar;
        BannerData bannerDataE = this.f85048e.e();
        String strC = (bannerDataE == null || (uVar = bannerDataE.otBannerUIProperty) == null || (fVar = uVar.f66833k) == null) ? null : fVar.c();
        if (strC == null || strC.length() == 0) {
            strC = null;
        }
        if (strC != null) {
            return strC;
        }
        BannerData bannerDataE2 = this.f85048e.e();
        if (bannerDataE2 != null) {
            return bannerDataE2.bannerMPButtonTextColor;
        }
        return null;
    }
}
