package x;

import android.app.Application;
import androidx.view.C1387b;
import androidx.view.ViewModelProvider;
import androidx.view.d1;
import androidx.view.k0;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import f.l;
import f.x;
import f.z;
import i.e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.n;
import kotlin.collections.u;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.s;
import n.SDKItem;
import n.SDKListData;
import n.g;
import org.json.JSONArray;
import org.json.JSONObject;
import x60.r;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002}~B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000e\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\b¢\u0006\u0004\b\u001d\u0010\nJ/\u0010$\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\"2\u0006\u0010&\u001a\u00020\u0018H\u0007¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\"¢\u0006\u0004\b)\u0010*J\u0019\u0010+\u001a\u00020\"2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\b2\b\b\u0002\u0010-\u001a\u00020\u0016¢\u0006\u0004\b.\u0010/J\u001b\u00102\u001a\u00020\b2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u001600¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\bH\u0002¢\u0006\u0004\b4\u0010\nJ\u001f\u00105\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b5\u00106J\u0015\u00109\u001a\u00020\b2\u0006\u00108\u001a\u000207¢\u0006\u0004\b9\u0010:J\u0019\u0010<\u001a\u00020\b2\b\u0010;\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b<\u0010/J\u0015\u0010>\u001a\u00020\b2\u0006\u0010=\u001a\u00020\"¢\u0006\u0004\b>\u0010?J\r\u0010@\u001a\u00020\b¢\u0006\u0004\b@\u0010\nJ\u001d\u0010B\u001a\u00020\b2\u0006\u0010A\u001a\u00020\u00162\u0006\u0010=\u001a\u00020\"¢\u0006\u0004\bB\u0010CR\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020\"0D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010G\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR \u0010J\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020I000D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010FR\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020K0D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010FR\u0016\u0010M\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR \u0010O\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u0016000D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010FR\u001c\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00160P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR$\u0010S\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010N\u001a\u0004\bT\u0010\u001c\"\u0004\bU\u0010/R$\u0010V\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010N\u001a\u0004\bW\u0010\u001c\"\u0004\bX\u0010/R\u0018\u0010Y\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010NR\u0014\u0010[\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0017\u0010^\u001a\b\u0012\u0004\u0012\u00020\"0]8F¢\u0006\u0006\u001a\u0004\b^\u0010_R\"\u0010`\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\b`\u0010*\"\u0004\bb\u0010?R\"\u0010c\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010a\u001a\u0004\bc\u0010*\"\u0004\bd\u0010?R\u0013\u00108\u001a\u0004\u0018\u0001078F¢\u0006\u0006\u001a\u0004\be\u0010fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010g\u001a\u0004\bh\u0010iR\u001d\u0010j\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020I000]8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010_R$\u0010k\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bk\u0010N\u001a\u0004\bl\u0010\u001c\"\u0004\bm\u0010/R\u0017\u0010o\u001a\b\u0012\u0004\u0012\u00020K0]8F¢\u0006\u0006\u001a\u0004\bn\u0010_R\u0014\u0010q\u001a\u00020p8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010rR\u0011\u0010t\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\bs\u0010\u001cR\u001d\u0010v\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u0016000]8F¢\u0006\u0006\u001a\u0004\bu\u0010_R&\u0010x\u001a\u0014\u0012\u0004\u0012\u00020\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u0016000w8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\u001a\u0010{\u001a\b\u0012\u0004\u0012\u00020\u00160z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010|¨\u0006\u007f"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/viewmodel/OTSDKListViewModel;", "Landroidx/lifecycle/b;", "Landroid/app/Application;", "application", "Lcom/onetrust/otpublishers/headless/Internal/Preferences/OTSharedPreferenceUtils;", "otSharedPreferenceUtils", "<init>", "(Landroid/app/Application;Lcom/onetrust/otpublishers/headless/Internal/Preferences/OTSharedPreferenceUtils;)V", "Ll30/j0;", "clearSelectedCategories", "()V", "determineGroupsToBeUpdated", "Landroid/os/Bundle;", "arguments", "extractArgumentsData", "(Landroid/os/Bundle;)V", "Lorg/json/JSONObject;", "pcData", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTSDKListUIProperty;", "otSdkListUIProperty", "extractingPCData", "(Lorg/json/JSONObject;Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTSDKListUIProperty;)V", "", "sdkId", "", "getConsentStatus", "(Ljava/lang/String;)I", "getParentId", "()Ljava/lang/String;", "getSdkItems", "groupId", "Lorg/json/JSONArray;", "sdkIds", "statusCount", "", "status", "getStatusCount", "(Ljava/lang/String;Lorg/json/JSONArray;IZ)I", "themeMode", "initializeData", "(I)Z", "isAllowAllVisible", "()Z", "isAlwaysActiveGroup", "(Ljava/lang/String;)Z", "query", "onSearchQueryChanged", "(Ljava/lang/String;)V", "", "selectedList", "onSelectedCategoriesChanged", "(Ljava/util/List;)V", "refreshGrantAll", "sdkGroupLengthCheck", "(Ljava/lang/String;Lorg/json/JSONArray;)V", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "otPublishersHeadlessSDK", "setOTInstance", "(Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;)V", "selectedCategoriesText", "setSelectedCategories", "isChecked", "updateAllSdkConsents", "(Z)V", "updateCategoryConsentBasedOnSDK", "id", "updateSDKConsentStatus", "(Ljava/lang/String;Z)V", "Landroidx/lifecycle/k0;", "_isAllSdksGranted", "Landroidx/lifecycle/k0;", "_otPublishersHeadlessSDK", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKItem;", "_sdkItems", "Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKListData;", "_sdkListData", "_searchQuery", "Ljava/lang/String;", "_selectedCategories", "", "allCategories", "[Ljava/lang/String;", "alwaysActiveText", "getAlwaysActiveText", "setAlwaysActiveText", "alwaysActiveTextColor", "getAlwaysActiveTextColor", "setAlwaysActiveTextColor", OTUXParamsKeys.OT_UX_CHILD_GROUP, "Lcom/onetrust/otpublishers/headless/Internal/Helper/CustomGroupDetails;", "customGroupDetails", "Lcom/onetrust/otpublishers/headless/Internal/Helper/CustomGroupDetails;", "Landroidx/lifecycle/f0;", "isAllSdksGranted", "()Landroidx/lifecycle/f0;", "isEmptySelectionOnFilter", "Z", "setEmptySelectionOnFilter", "isFilteredSDKList", "setFilteredSDKList", "getOtPublishersHeadlessSDK", "()Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "Lcom/onetrust/otpublishers/headless/Internal/Preferences/OTSharedPreferenceUtils;", "getOtSharedPreferenceUtils", "()Lcom/onetrust/otpublishers/headless/Internal/Preferences/OTSharedPreferenceUtils;", "sdkItems", "sdkLevelOptOut", "getSdkLevelOptOut", "setSdkLevelOptOut", "getSdkListData", "sdkListData", "Lcom/onetrust/otpublishers/headless/Internal/Helper/SdkListHelper;", "sdkListHelper", "Lcom/onetrust/otpublishers/headless/Internal/Helper/SdkListHelper;", "getSearchQuery", "searchQuery", "getSelectedCategories", "selectedCategories", "", "selectedGroups", "Ljava/util/Map;", "", "selectedSdkItems", "Ljava/util/List;", "Companion", "Factory", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b extends C1387b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f85051c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public OTPublishersHeadlessSDK f85052d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f85053e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f85054f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f85055g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f85056h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f85057i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f85058j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f85059k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final z f85060l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final l f85061m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final List<String> f85062n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Map<String, List<String>> f85063o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String[] f85064p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final k0<List<String>> f85065q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final k0<List<SDKItem>> f85066r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final k0<SDKListData> f85067x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final k0<Boolean> f85068y;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\n\u001a\u00028\u0000\"\b\b\u0000\u0010\u0007*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\f¨\u0006\r"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/viewmodel/OTSDKListViewModel$Factory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Landroidx/lifecycle/d1;", "T", "Ljava/lang/Class;", "modelClass", "c", "(Ljava/lang/Class;)Landroidx/lifecycle/d1;", "Landroid/app/Application;", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements ViewModelProvider.Factory {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Application f85069b;

        public a(Application application) {
            s.i(application, "application");
            this.f85069b = application;
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public <T extends d1> T c(Class<T> modelClass) {
            s.i(modelClass, "modelClass");
            return new b(this.f85069b, new e(this.f85069b));
        }
    }

    /* JADX INFO: renamed from: x.b$b, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {1, 6, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class C1262b extends p implements z30.l<String, Integer> {
        public C1262b(Object obj) {
            super(1, obj, b.class, "getConsentStatus", "getConsentStatus(Ljava/lang/String;)I", 0);
        }

        @Override // z30.l
        public Integer invoke(String str) {
            String sdkId = str;
            s.i(sdkId, "p0");
            b bVar = (b) this.receiver;
            bVar.getClass();
            s.i(sdkId, "sdkId");
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = bVar.f85052d;
            s.f(oTPublishersHeadlessSDK);
            return Integer.valueOf(oTPublishersHeadlessSDK.getConsentStatusForSDKId(sdkId));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Application application, e otSharedPreferenceUtils) {
        super(application);
        s.i(application, "application");
        s.i(otSharedPreferenceUtils, "otSharedPreferenceUtils");
        this.f85051c = otSharedPreferenceUtils;
        this.f85053e = true;
        this.f85059k = "";
        this.f85060l = new z(t());
        this.f85061m = new l(t());
        this.f85062n = new ArrayList();
        this.f85063o = new LinkedHashMap();
        this.f85064p = new String[0];
        this.f85065q = new k0<>(u.n());
        this.f85066r = new k0<>(u.n());
        this.f85067x = new k0<>();
        this.f85068y = new k0<>();
    }

    public static boolean w(b bVar, String str, int i11) {
        boolean z11 = true;
        if ((i11 & 1) != 0) {
            String str2 = bVar.f85058j;
            if (str2 == null) {
                str = str2;
            } else {
                try {
                    l lVar = bVar.f85061m;
                    s.f(str2);
                    String strB = lVar.b(str2);
                    if (strB != null && strB.length() != 0) {
                        z11 = false;
                    }
                    str = z11 ? null : strB;
                    if (str == null) {
                        str = bVar.f85058j;
                    }
                } catch (Exception e11) {
                    OTLogger.a(6, "OTSDKListFragment", "Error on getting parent child JSON. Error message = " + e11.getMessage());
                    str = "";
                }
            }
        }
        if (str == null) {
            return false;
        }
        return bVar.f85051c.f(str);
    }

    public final boolean A() {
        List<String> listI1;
        List<String> listE = this.f85065q.e();
        if (listE == null || listE.isEmpty()) {
            listI1 = n.i1(this.f85064p);
        } else {
            List<String> listE2 = this.f85065q.e();
            s.f(listE2);
            s.h(listE2, "{\n            _selectedC…egories.value!!\n        }");
            listI1 = listE2;
        }
        int size = listI1.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (!this.f85051c.f(listI1.get(i11))) {
                return true;
            }
        }
        return false;
    }

    public final void B() {
        boolean z11;
        k0<Boolean> k0Var = this.f85068y;
        Object objC = x.c(this.f85066r);
        s.h(objC, "_sdkItems.requireValue()");
        Iterable iterable = (Iterable) objC;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            z11 = false;
        } else {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (((SDKItem) it.next()).consentState == g.Deny) {
                    z11 = true;
                    break;
                }
            }
            z11 = false;
        }
        k0Var.n(Boolean.valueOf(!z11));
    }

    public final void u() {
        this.f85065q.n(u.n());
    }

    public final void v(String query) {
        s.i(query, "query");
        this.f85059k = query;
        y();
    }

    public final void y() {
        JSONObject preferenceCenterData;
        f.d dVar = new f.d(t());
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f85052d;
        if (oTPublishersHeadlessSDK == null || (preferenceCenterData = oTPublishersHeadlessSDK.getPreferenceCenterData()) == null) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        s.i(preferenceCenterData, "<this>");
        s.i("Groups", "key");
        s.i(jSONArray, "default");
        try {
            JSONArray jSONArray2 = preferenceCenterData.getJSONArray("Groups");
            s.h(jSONArray2, "{\n        getJSONArray(key)\n    }");
            jSONArray = jSONArray2;
        } catch (Exception unused) {
        }
        if (jSONArray == null) {
            return;
        }
        JSONArray jSONArrayB = dVar.b((List) x.c(this.f85065q), jSONArray);
        C1262b getSdkConsentStatus = new C1262b(this);
        s.i(getSdkConsentStatus, "getSdkConsentStatus");
        ArrayList arrayList = new ArrayList();
        int length = jSONArrayB.length();
        for (int i11 = 0; i11 < length; i11++) {
            JSONObject jSONObject = jSONArrayB.getJSONObject(i11);
            s.h(jSONObject, "getJSONObject(i)");
            String strF = x.f(jSONObject, "SdkId", "-1");
            int iIntValue = getSdkConsentStatus.invoke(strF).intValue();
            arrayList.add(new SDKItem(strF, x.g(jSONObject, "Name", null, 2), x.B(jSONObject, "Description"), iIntValue != 0 ? iIntValue != 1 ? g.NoToggle : g.Grant : g.Deny));
        }
        k0<List<SDKItem>> k0Var = this.f85066r;
        if (this.f85059k.length() > 0) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (r.Z(((SDKItem) obj).name, this.f85059k, true)) {
                    arrayList2.add(obj);
                }
            }
            arrayList = arrayList2;
        }
        k0Var.n(arrayList);
        B();
    }

    public final void z(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        String strP = r.P(r.P(str, "[", "", false, 4, null), "]", "", false, 4, null);
        int length = strP.length() - 1;
        int i11 = 0;
        boolean z11 = false;
        while (i11 <= length) {
            boolean z12 = s.k(strP.charAt(!z11 ? i11 : length), 32) <= 0;
            if (z11) {
                if (!z12) {
                    break;
                } else {
                    length--;
                }
            } else if (z12) {
                i11++;
            } else {
                z11 = true;
            }
        }
        this.f85064p = (String[]) r.P0(strP.subSequence(i11, length + 1).toString(), new String[]{","}, false, 0, 6, null).toArray(new String[0]);
        ArrayList arrayList = new ArrayList();
        for (String str2 : this.f85064p) {
            int length2 = str2.length() - 1;
            int i12 = 0;
            boolean z13 = false;
            while (i12 <= length2) {
                boolean z14 = s.k(str2.charAt(!z13 ? i12 : length2), 32) <= 0;
                if (z13) {
                    if (!z14) {
                        break;
                    } else {
                        length2--;
                    }
                } else if (z14) {
                    i12++;
                } else {
                    z13 = true;
                }
            }
            arrayList.add(str2.subSequence(i12, length2 + 1).toString());
            int length3 = str2.length() - 1;
            int i13 = 0;
            boolean z15 = false;
            while (i13 <= length3) {
                boolean z16 = s.k(str2.charAt(!z15 ? i13 : length3), 32) <= 0;
                if (z15) {
                    if (!z16) {
                        break;
                    } else {
                        length3--;
                    }
                } else if (z16) {
                    i13++;
                } else {
                    z15 = true;
                }
            }
            this.f85058j = str2.subSequence(i13, length3 + 1).toString();
        }
        this.f85065q.n(arrayList);
    }
}
