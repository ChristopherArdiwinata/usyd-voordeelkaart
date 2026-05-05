package x;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.view.C1387b;
import androidx.view.ViewModelProvider;
import androidx.view.d1;
import androidx.view.k0;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import f.x;
import i.e;
import i.f;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import n.VendorItem;
import n.VendorListData;
import org.json.JSONException;
import org.json.JSONObject;
import s.b0;
import s.d0;
import s.y;
import x60.r;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010%\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001:\u0001vB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0013J\u000f\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u001a\u0010\u0018J\u000f\u0010\u001b\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u001b\u0010\u0018J\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u001e¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u001e¢\u0006\u0004\b#\u0010\"J\r\u0010$\u001a\u00020\u001e¢\u0006\u0004\b$\u0010\"J\r\u0010%\u001a\u00020\u001e¢\u0006\u0004\b%\u0010\"J\r\u0010&\u001a\u00020\u001e¢\u0006\u0004\b&\u0010\"J\u0015\u0010'\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\b2\b\b\u0002\u0010)\u001a\u00020\u0016¢\u0006\u0004\b*\u0010+J!\u0010.\u001a\u00020\b2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160,¢\u0006\u0004\b.\u0010/J\u0015\u00101\u001a\u00020\b2\u0006\u00100\u001a\u00020\u0016¢\u0006\u0004\b1\u0010+J\u0017\u00103\u001a\u00020\b2\b\u00102\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b3\u0010+J\u0017\u00104\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u0016H\u0002¢\u0006\u0004\b4\u0010+J\r\u00105\u001a\u00020\b¢\u0006\u0004\b5\u0010\fJ\u0015\u00107\u001a\u00020\b2\u0006\u00106\u001a\u00020\u0016¢\u0006\u0004\b7\u0010+J\u0015\u0010:\u001a\u00020\b2\u0006\u00109\u001a\u000208¢\u0006\u0004\b:\u0010;J\u0015\u0010=\u001a\u00020\b2\u0006\u0010<\u001a\u00020\u001e¢\u0006\u0004\b=\u0010>J\u0017\u0010?\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001d\u001a\u00020\u0016¢\u0006\u0004\b?\u0010@J%\u0010D\u001a\u00020\b2\u0006\u0010A\u001a\u00020\u00162\u0006\u0010B\u001a\u00020\u00162\u0006\u0010C\u001a\u00020\u001e¢\u0006\u0004\bD\u0010EJ%\u0010F\u001a\u00020\b2\u0006\u0010A\u001a\u00020\u00162\u0006\u0010B\u001a\u00020\u00162\u0006\u0010C\u001a\u00020\u001e¢\u0006\u0004\bF\u0010EJ#\u0010G\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016\u0018\u00010,*\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\bG\u0010HR\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020\u001e0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR \u0010N\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020M0L0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010KR \u0010O\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020M0L0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010KR \u0010P\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020M0L0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010KR\u0018\u0010Q\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010S\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR&\u0010U\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160,0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010KR&\u0010V\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160,0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010KR\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020W0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010KR\"\u0010Z\u001a\u0010\u0012\f\u0012\n Y*\u0004\u0018\u00010\u00160\u00160I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010KR\u0017\u0010^\u001a\b\u0012\u0004\u0012\u00020\u001e0[8F¢\u0006\u0006\u001a\u0004\b\\\u0010]R\u001d\u0010_\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020M0L0[8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010]R\u001d\u0010`\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020M0L0[8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010]R\u001d\u0010b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020M0L0[8F¢\u0006\u0006\u001a\u0004\ba\u0010]R\u0013\u00109\u001a\u0004\u0018\u0001088F¢\u0006\u0006\u001a\u0004\bc\u0010dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010e\u001a\u0004\bf\u0010gR\u0018\u0010i\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0011\u0010l\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\bk\u0010\u0018R#\u0010n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160,0[8F¢\u0006\u0006\u001a\u0004\bm\u0010]R#\u0010p\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160,0[8F¢\u0006\u0006\u001a\u0004\bo\u0010]R\u0016\u0010q\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0017\u0010t\u001a\b\u0012\u0004\u0012\u00020W0[8F¢\u0006\u0006\u001a\u0004\bs\u0010]R\u0017\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00160[8F¢\u0006\u0006\u001a\u0004\bu\u0010]¨\u0006w"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/viewmodel/OTVendorListViewModel;", "Landroidx/lifecycle/b;", "Landroid/app/Application;", "application", "Lcom/onetrust/otpublishers/headless/Internal/Preferences/OTSharedPreferenceUtils;", "otSharedPreferenceUtils", "<init>", "(Landroid/app/Application;Lcom/onetrust/otpublishers/headless/Internal/Preferences/OTSharedPreferenceUtils;)V", "Ll30/j0;", "clearSelectAllButtonListener", "()Ll30/j0;", "clearSelectedMapFilter", "()V", "Landroid/os/Bundle;", "arguments", "extractArgumentsData", "(Landroid/os/Bundle;)V", "Lorg/json/JSONObject;", "getGeneralVendors", "()Lorg/json/JSONObject;", "getGoogleVendors", "getIABVendors", "", "getNotSelectedButtonTextColor", "()Ljava/lang/String;", "getPCBackgroundColor", "getSelectedButtonTextColor", "getVendorsConfirmButtonBackgroundColor", "", "mode", "", "initializeData", "(I)Z", "isGeneralVendorModeEnabled", "()Z", "isGoogleVendorModeEnabled", "isIABVendorModeEnabled", "isSelectedFilterMapGVNotEmpty", "isSelectedFilterMapNotEmpty", "isVendorModeEnabled", "(Ljava/lang/String;)Z", "newSearchQuery", "onSearchQueryChanged", "(Ljava/lang/String;)V", "", "selectedMap", "onSelectedMapChanged", "(Ljava/util/Map;)V", "newMode", "onVendorModeChanged", "purposeMapString", "populateSelectedMap", "refreshGrantAll", "refreshVendors", OTVendorUtils.CONSENT_TYPE, "saveConsent", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "otPublishersHeadlessSDK", "setOTInstance", "(Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;)V", "isSelected", "updateAllVendorsConsentLocal", "(Z)V", "updateSelectAllButtonStatus", "(Ljava/lang/String;)Ll30/j0;", "vendorMode", "id", "isChecked", "updateVendorConsent", "(Ljava/lang/String;Ljava/lang/String;Z)V", "updateVendorDataForAdapter", "convertStringToMap", "(Ljava/lang/String;)Ljava/util/Map;", "Landroidx/lifecycle/k0;", "_allConsentGranted", "Landroidx/lifecycle/k0;", "", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorItem;", "_generalVendors", "_googleVendors", "_iabVendors", "_otPublishersHeadlessSDK", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "_searchQuery", "Ljava/lang/String;", "_selectedFilterMap", "_selectedFilterMapGV", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;", "_vendorListData", "kotlin.jvm.PlatformType", "_vendorMode", "Landroidx/lifecycle/f0;", "getAllConsentGranted", "()Landroidx/lifecycle/f0;", "allConsentGranted", "generalVendors", "googleVendors", "getIabVendors", "iabVendors", "getOtPublishersHeadlessSDK", "()Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "Lcom/onetrust/otpublishers/headless/Internal/Preferences/OTSharedPreferenceUtils;", "getOtSharedPreferenceUtils", "()Lcom/onetrust/otpublishers/headless/Internal/Preferences/OTSharedPreferenceUtils;", "Lcom/onetrust/otpublishers/headless/Public/uiutils/OTVendorUtils;", "otVendorUtils", "Lcom/onetrust/otpublishers/headless/Public/uiutils/OTVendorUtils;", "getSearchQuery", "searchQuery", "getSelectedFilterMap", "selectedFilterMap", "getSelectedFilterMapGV", "selectedFilterMapGV", "themeMode", "I", "getVendorListData", "vendorListData", "getVendorMode", "Factory", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d extends C1387b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f85071c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f85072d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f85073e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public OTPublishersHeadlessSDK f85074f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public OTVendorUtils f85075g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final k0<VendorListData> f85076h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final k0<String> f85077i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final k0<Boolean> f85078j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final k0<Map<String, String>> f85079k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final k0<Map<String, String>> f85080l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final k0<List<VendorItem>> f85081m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final k0<List<VendorItem>> f85082n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final k0<List<VendorItem>> f85083o;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\n\u001a\u00028\u0000\"\b\b\u0000\u0010\u0007*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\f¨\u0006\r"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/viewmodel/OTVendorListViewModel$Factory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Landroidx/lifecycle/d1;", "T", "Ljava/lang/Class;", "modelClass", "c", "(Ljava/lang/Class;)Landroidx/lifecycle/d1;", "Landroid/app/Application;", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements ViewModelProvider.Factory {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Application f85084b;

        public a(Application application) {
            s.i(application, "application");
            this.f85084b = application;
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public <T extends d1> T c(Class<T> modelClass) {
            s.i(modelClass, "modelClass");
            return new d(this.f85084b, new e(this.f85084b));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Application application, e otSharedPreferenceUtils) {
        super(application);
        s.i(application, "application");
        s.i(otSharedPreferenceUtils, "otSharedPreferenceUtils");
        this.f85071c = otSharedPreferenceUtils;
        this.f85073e = "";
        this.f85076h = new k0<>();
        this.f85077i = new k0<>(OTVendorListMode.IAB);
        this.f85078j = new k0<>();
        this.f85079k = new k0<>(new LinkedHashMap());
        this.f85080l = new k0<>(new LinkedHashMap());
        this.f85081m = new k0<>();
        this.f85082n = new k0<>();
        this.f85083o = new k0<>();
    }

    public static final void z(d this$0, String vendorMode, boolean z11) {
        s.i(this$0, "this$0");
        s.i(vendorMode, "vendorMode");
        if (s.e(x.c(this$0.f85077i), vendorMode)) {
            this$0.f85078j.n(Boolean.valueOf(z11));
        }
    }

    public final boolean A(int i11) {
        String str;
        f fVar;
        String string;
        String string2;
        this.f85072d = i11;
        w.f vlDataConfig = new w.f();
        w.c pcDataConfig = new w.c();
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f85074f;
        if (oTPublishersHeadlessSDK != null) {
            Application applicationT = t();
            int i12 = this.f85072d;
            try {
                vlDataConfig.f82132q = applicationT;
                JSONObject preferenceCenterData = oTPublishersHeadlessSDK.getPreferenceCenterData();
                vlDataConfig.f82116a = preferenceCenterData;
                if (preferenceCenterData != null) {
                    d0 d0VarG = new b0(vlDataConfig.f82132q).g(i12);
                    vlDataConfig.f82117b = d0VarG;
                    if (d0VarG != null) {
                        vlDataConfig.f82118c = d0VarG.f66763r;
                    }
                    vlDataConfig.f();
                    s.c cVar = vlDataConfig.f82118c.f66882a;
                    cVar.f66730c = w.f.b(vlDataConfig.f82116a, cVar.f66730c, "PcTextColor");
                    cVar.f66732e = w.f.a("PCenterVendorsListText", cVar.f66732e, vlDataConfig.f82116a);
                    vlDataConfig.f82118c.f66882a = cVar;
                    vlDataConfig.f82119d = vlDataConfig.d(vlDataConfig.f82116a, vlDataConfig.f82117b.f66756k, "PCenterVendorsListText", false);
                    vlDataConfig.f82120e = vlDataConfig.d(vlDataConfig.f82116a, vlDataConfig.f82117b.f66757l, "PCenterAllowAllConsentText", false);
                    d0 d0Var = vlDataConfig.f82117b;
                    vlDataConfig.f82121f = vlDataConfig.c(d0Var.f66759n, d0Var.f66746a);
                    vlDataConfig.f82122g = vlDataConfig.e(vlDataConfig.f82117b.f66760o, "PreferenceCenterConfirmText");
                    if (!c.b.n(vlDataConfig.f82117b.f66746a)) {
                        String str2 = vlDataConfig.f82117b.f66746a;
                        String strOptString = vlDataConfig.f82116a.optString("PcBackgroundColor");
                        if (c.b.n(str2)) {
                            str2 = !c.b.n(strOptString) ? strOptString : i12 == 11 ? "#2F2F2F" : "#FFFFFF";
                        }
                        vlDataConfig.f82123h = str2;
                    }
                    vlDataConfig.f82129n = !c.b.n(vlDataConfig.f82117b.f66754i) ? vlDataConfig.f82117b.f66754i : vlDataConfig.f82116a.optString("PcTextColor");
                    String str3 = vlDataConfig.f82117b.f66747b;
                    if (str3 == null || c.b.n(str3)) {
                        str3 = "#E8E8E8";
                    }
                    vlDataConfig.f82130o = str3;
                    vlDataConfig.f82131p = !c.b.n(vlDataConfig.f82117b.f66762q) ? vlDataConfig.f82117b.f66762q : vlDataConfig.f82116a.optString("PcTextColor");
                    if (vlDataConfig.f82116a.has("PCenterBackText")) {
                        vlDataConfig.f82117b.f66764s.f66792a = vlDataConfig.f82116a.optString("PCenterBackText");
                    }
                    d0 d0Var2 = vlDataConfig.f82117b;
                    vlDataConfig.f82126k = d0Var2.f66750e;
                    vlDataConfig.f82124i = d0Var2.f66748c;
                    vlDataConfig.f82125j = d0Var2.f66749d;
                    vlDataConfig.f82127l = !c.b.n(d0Var2.f66751f) ? vlDataConfig.f82117b.f66751f : vlDataConfig.f82116a.getString("PcButtonColor");
                    vlDataConfig.f82128m = vlDataConfig.f82117b.f66752g;
                    vlDataConfig.f82133r = vlDataConfig.f82116a.optString("BConsentText");
                }
            } catch (JSONException e11) {
                OTLogger.a(6, "VLDataConfig", "Error in ui property object, error message = " + e11.getMessage());
            }
            if (!pcDataConfig.m(oTPublishersHeadlessSDK, t(), this.f85072d)) {
                return false;
            }
        }
        OTLogger.a(3, "VendorsList", "themeMode = " + this.f85072d);
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.f85074f;
        JSONObject preferenceCenterData2 = oTPublishersHeadlessSDK2 != null ? oTPublishersHeadlessSDK2.getPreferenceCenterData() : null;
        e otSharedPreferenceUtils = this.f85071c;
        s.i(vlDataConfig, "vlDataConfig");
        s.i(otSharedPreferenceUtils, "otSharedPreferenceUtils");
        s.i(pcDataConfig, "pcDataConfig");
        k0<VendorListData> k0Var = this.f85076h;
        String str4 = vlDataConfig.f82123h;
        d0 d0Var3 = vlDataConfig.f82117b;
        s.h(d0Var3, "vlDataConfig.vendorListUIProperty");
        String str5 = vlDataConfig.f82127l;
        String str6 = vlDataConfig.f82128m;
        String str7 = vlDataConfig.f82130o;
        String str8 = vlDataConfig.f82126k;
        String str9 = vlDataConfig.f82124i;
        String str10 = vlDataConfig.f82125j;
        s.f fVar2 = vlDataConfig.f82122g;
        s.h(fVar2, "vlDataConfig.confirmMyChoiceProperty");
        String strB = preferenceCenterData2 != null ? x.B(preferenceCenterData2, "PcButtonTextColor") : null;
        s.c cVar2 = vlDataConfig.f82119d;
        s.h(cVar2, "vlDataConfig.vlTitleTextProperty");
        String strB2 = preferenceCenterData2 != null ? x.B(preferenceCenterData2, "PcTextColor") : null;
        boolean zC = otSharedPreferenceUtils.f35763b.c();
        s.a aVar = vlDataConfig.f82121f;
        s.h(aVar, "vlDataConfig.searchBarProperty");
        String string3 = "";
        if (preferenceCenterData2 != null) {
            if (preferenceCenterData2.has("PCIABVendorsText")) {
                string2 = preferenceCenterData2.getString("PCIABVendorsText");
            } else if (preferenceCenterData2.has("PCenterVendorsListText")) {
                string2 = preferenceCenterData2.getString("PCenterVendorsListText");
            } else {
                str = "";
            }
            str = string2;
        } else {
            str = null;
        }
        Context context = vlDataConfig.f82132q;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z11 = false;
        if (x.v(context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z11 = true;
        } else {
            fVar = null;
        }
        if (z11) {
            sharedPreferences = fVar;
        }
        try {
            string = sharedPreferences.getString("OT_MOBILE_DATA", "");
        } catch (JSONException e12) {
            OTLogger.a(6, "OneTrust", "error while getting mobile data json, err: " + e12.getMessage());
        }
        JSONObject jSONObject = !c.b.n(string) ? new JSONObject(string) : new JSONObject();
        if (jSONObject.has("preferenceCenterData")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("preferenceCenterData");
            if (jSONObject2.has("googleVendors")) {
                JSONObject jSONObject3 = jSONObject2.getJSONObject("googleVendors");
                if (jSONObject3.has(OTVendorListMode.GENERAL)) {
                    string3 = jSONObject3.getJSONObject(OTVendorListMode.GENERAL).getString("text");
                }
            }
        }
        String str11 = vlDataConfig.f82133r;
        String str12 = vlDataConfig.f82131p;
        String strB3 = preferenceCenterData2 != null ? x.B(preferenceCenterData2, "PcButtonColor") : null;
        y yVar = vlDataConfig.f82118c;
        s.h(yVar, "vlDataConfig.vlPageHeaderTitle");
        s.c cVar3 = vlDataConfig.f82120e;
        s.h(cVar3, "vlDataConfig.allowAllToggleTextProperty");
        k0Var.n(new VendorListData(str4, d0Var3, str5, str6, str7, str8, str9, str10, fVar2, strB, cVar2, strB2, zC, aVar, str, string3, str11, str12, strB3, yVar, cVar3, pcDataConfig.f82095u, vlDataConfig.f82129n));
        OTVendorUtils oTVendorUtils = this.f85075g;
        if (oTVendorUtils != null) {
            oTVendorUtils.setSelectAllButtonListener(new OTVendorUtils.ItemListener() { // from class: x.c
                @Override // com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils.ItemListener
                public final void onItemClick(String str13, boolean z12) {
                    d.z(this.f85070a, str13, z12);
                }
            });
        }
        H();
        return true;
    }

    public final void B(String newSearchQuery) {
        s.i(newSearchQuery, "newSearchQuery");
        this.f85073e = newSearchQuery;
        H();
    }

    public final boolean C() {
        return r.H(OTVendorListMode.GENERAL, (String) x.c(this.f85077i), true);
    }

    public final void D(String newMode) {
        s.i(newMode, "newMode");
        this.f85077i.n(newMode);
    }

    public final boolean E() {
        return r.H("google", (String) x.c(this.f85077i), true);
    }

    public final boolean F() {
        return r.H(OTVendorListMode.IAB, (String) x.c(this.f85077i), true);
    }

    public final boolean G() {
        s.h(x.c(this.f85079k), "_selectedFilterMap.requireValue()");
        return !((Map) r0).isEmpty();
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void H() {
        /*
            Method dump skipped, instruction units count: 596
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x.d.H():void");
    }

    public final String u() {
        String str = ((VendorListData) x.c(this.f85076h)).pcBackgroundColor;
        if (str == null || str.length() == 0) {
            str = null;
        }
        return str == null ? this.f85072d == 11 ? "#2F2F2F" : "#FFFFFF" : str;
    }

    public final Map<String, String> v(String str) {
        if (str == null || str.length() == 0 || s.e(str, "{}")) {
            return null;
        }
        String strSubstring = str.substring(1, str.length() - 1);
        s.h(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        String[] strArr = (String[]) r.P0(strSubstring, new String[]{","}, false, 0, 6, null).toArray(new String[0]);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str2 : strArr) {
            String[] strArr2 = (String[]) r.P0(str2, new String[]{"="}, false, 0, 6, null).toArray(new String[0]);
            String str3 = strArr2[0];
            int length = str3.length() - 1;
            int i11 = 0;
            boolean z11 = false;
            while (i11 <= length) {
                boolean z12 = s.k(str3.charAt(!z11 ? i11 : length), 32) <= 0;
                if (z11) {
                    if (!z12) {
                        break;
                    }
                    length--;
                } else if (z12) {
                    i11++;
                } else {
                    z11 = true;
                }
            }
            String string = str3.subSequence(i11, length + 1).toString();
            String str4 = strArr2[1];
            int length2 = str4.length() - 1;
            int i12 = 0;
            boolean z13 = false;
            while (i12 <= length2) {
                boolean z14 = s.k(str4.charAt(!z13 ? i12 : length2), 32) <= 0;
                if (z13) {
                    if (!z14) {
                        break;
                    }
                    length2--;
                } else if (z14) {
                    i12++;
                } else {
                    z13 = true;
                }
            }
            linkedHashMap.put(string, str4.subSequence(i12, length2 + 1).toString());
        }
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void w(java.lang.String r6, java.lang.String r7, boolean r8) {
        /*
            r5 = this;
            java.lang.String r0 = "vendorMode"
            kotlin.jvm.internal.s.i(r6, r0)
            java.lang.String r0 = "id"
            kotlin.jvm.internal.s.i(r7, r0)
            int r0 = r6.hashCode()
            r1 = -1240244679(0xffffffffb6135e39, float:-2.1959552E-6)
            r2 = 0
            if (r0 == r1) goto L37
            r1 = -80148248(0xfffffffffb3908e8, float:-9.6075556E35)
            if (r0 == r1) goto L2b
            r1 = 104010(0x1964a, float:1.45749E-40)
            if (r0 == r1) goto L1f
            goto L3f
        L1f:
            java.lang.String r0 = "iab"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L28
            goto L3f
        L28:
            androidx.lifecycle.k0<java.util.List<n.i>> r6 = r5.f85081m
            goto L43
        L2b:
            java.lang.String r0 = "general"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L34
            goto L3f
        L34:
            androidx.lifecycle.k0<java.util.List<n.i>> r6 = r5.f85083o
            goto L43
        L37:
            java.lang.String r0 = "google"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L41
        L3f:
            r6 = r2
            goto L43
        L41:
            androidx.lifecycle.k0<java.util.List<n.i>> r6 = r5.f85082n
        L43:
            if (r6 == 0) goto L94
            java.lang.Object r0 = r6.e()
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L57
            java.lang.String r1 = "value"
            kotlin.jvm.internal.s.h(r0, r1)
            java.util.List r0 = kotlin.collections.u.n1(r0)
            goto L58
        L57:
            r0 = r2
        L58:
            if (r0 == 0) goto L76
            java.util.Iterator r1 = r0.iterator()
        L5e:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L74
            java.lang.Object r3 = r1.next()
            r4 = r3
            n.i r4 = (n.VendorItem) r4
            java.lang.String r4 = r4.id
            boolean r4 = kotlin.jvm.internal.s.e(r4, r7)
            if (r4 == 0) goto L5e
            r2 = r3
        L74:
            n.i r2 = (n.VendorItem) r2
        L76:
            if (r2 != 0) goto L79
            goto L8a
        L79:
            r7 = 1
            if (r8 != r7) goto L7f
            n.j r7 = n.j.Grant
            goto L83
        L7f:
            if (r8 != 0) goto L8e
            n.j r7 = n.j.Deny
        L83:
            java.lang.String r8 = "<set-?>"
            kotlin.jvm.internal.s.i(r7, r8)
            r2.consentState = r7
        L8a:
            r6.n(r0)
            return
        L8e:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        L94:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: x.d.w(java.lang.String, java.lang.String, boolean):void");
    }

    public final void y(Map<String, String> selectedMap) {
        s.i(selectedMap, "selectedMap");
        (F() ? this.f85079k : this.f85080l).n(selectedMap);
        H();
    }
}
