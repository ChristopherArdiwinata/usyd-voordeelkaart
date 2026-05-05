package v;

import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.InterfaceC1410q;
import androidx.view.ViewModelProvider;
import androidx.view.ViewModelStore;
import androidx.view.viewmodel.CreationExtras;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import n.SDKItem;
import n.SDKListData;
import org.json.JSONArray;
import v.c1;
import x.b;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001hB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u00132\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u0003J\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001c\u0010\bJ\u0017\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\u0003J\u000f\u0010\"\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010\u0003J\u0017\u0010%\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010'\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010\u0003J\u0017\u0010)\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u001dH\u0002¢\u0006\u0004\b)\u0010 J\u001b\u0010,\u001a\u00020\u00062\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u001dH\u0002¢\u0006\u0004\b/\u0010 J\u0017\u00100\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b0\u0010&J\u000f\u00101\u001a\u00020\u0006H\u0002¢\u0006\u0004\b1\u0010\u0003J\u0017\u00102\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b2\u0010&J\u0017\u00103\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b3\u0010&J\u0017\u00104\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b4\u0010&J\u000f\u00105\u001a\u00020\u0006H\u0002¢\u0006\u0004\b5\u0010\u0003J\u001d\u00109\u001a\u00020\u00062\f\u00108\u001a\b\u0012\u0004\u0012\u00020706H\u0002¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0006H\u0002¢\u0006\u0004\b;\u0010\u0003J\u0017\u0010>\u001a\u00020\u001d2\u0006\u0010=\u001a\u00020<H\u0003¢\u0006\u0004\b>\u0010?J\u0015\u0010B\u001a\u00020\u00062\u0006\u0010A\u001a\u00020@¢\u0006\u0004\bB\u0010CJ\u0015\u0010F\u001a\u00020\u00062\u0006\u0010E\u001a\u00020D¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\u0006H\u0002¢\u0006\u0004\bH\u0010\u0003J\u000f\u0010I\u001a\u00020\u0006H\u0002¢\u0006\u0004\bI\u0010\u0003R\u0018\u0010K\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010O\u001a\u00020J8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bM\u0010NR\u0018\u0010Q\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010T\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010A\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010VR\u0016\u0010X\u001a\u00020W8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bX\u0010YR\u0018\u0010[\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010]\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010`\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u001b\u0010g\u001a\u00020b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010f¨\u0006i"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/fragment/OTSDKListFragment;", "Lcom/google/android/material/bottomsheet/b;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Ll30/j0;", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onDestroyView", "outState", "onSaveInstanceState", "", "isChecked", "allowAllOnClick", "(Z)V", "closeSearchView", "closeViews", "Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKListData;", "sdkListData", "configureAllowAllToggle", "(Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKListData;)V", "configureAllowAllToggleColor", "(ZLcom/onetrust/otpublishers/headless/UI/DataModels/SDKListData;)V", "configureAllowAllVisibility", "isVisible", "isEmptySelected", "configureFilterButton", "(Ljava/lang/Boolean;)V", "isOn", "configureFilterButtonColor", "configureHeaderElements", "configureSearchBar", "configureSearchbarColors", "configureUIElements", "initializeAdapter", "initializeClickListeners", "", "", "currentSelectedCategories", "initializeOtSdkListFilterFragment", "(Ljava/util/List;)V", "initializeRecyclerview", "", "themeMode", "initializeViewModel", "(I)Z", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "otPublishersHeadlessSDK", "setOTInstance", "(Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;)V", "Lcom/onetrust/otpublishers/headless/UI/adapter/OTSDKListItemAdapter$OTSdkListener;", "listener", "setSdkClickListener", "(Lcom/onetrust/otpublishers/headless/UI/adapter/OTSDKListItemAdapter$OTSdkListener;)V", "setSearchQuery", "showOTSdkListFilterFragment", "Lcom/onetrust/otpublishers/headless/databinding/FragmentOtSdkListBinding;", "_binding", "Lcom/onetrust/otpublishers/headless/databinding/FragmentOtSdkListBinding;", "getBinding", "()Lcom/onetrust/otpublishers/headless/databinding/FragmentOtSdkListBinding;", "binding", "Lcom/google/android/material/bottomsheet/a;", "bottomSheetDialog", "Lcom/google/android/material/bottomsheet/a;", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "otConfiguration", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTSdkListFilterFragment;", "otSdkListFilterFragment", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTSdkListFilterFragment;", "Lcom/onetrust/otpublishers/headless/UI/adapter/OTSDKAdapter;", "sdkAdapter", "Lcom/onetrust/otpublishers/headless/UI/adapter/OTSDKAdapter;", "sdkListener", "Lcom/onetrust/otpublishers/headless/UI/adapter/OTSDKListItemAdapter$OTSdkListener;", "Lcom/onetrust/otpublishers/headless/UI/Helper/UIUtils;", "uiUtils", "Lcom/onetrust/otpublishers/headless/UI/Helper/UIUtils;", "Lcom/onetrust/otpublishers/headless/UI/viewmodel/OTSDKListViewModel;", "viewModel$delegate", "Ll30/m;", "getViewModel", "()Lcom/onetrust/otpublishers/headless/UI/viewmodel/OTSDKListViewModel;", "viewModel", "Companion", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class x0 extends com.google.android.material.bottomsheet.b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f76964k = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public y.b f76965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l30.m f76966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public OTPublishersHeadlessSDK f76967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public OTConfiguration f76968e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o.j f76969f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public t.q f76970g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public t.o f76971h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.google.android.material.bottomsheet.a f76972i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public c1 f76973j;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/fragment/OTSDKListFragment$Companion;", "", "<init>", "()V", "", "fragmentTag", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "otConfiguration", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTSDKListFragment;", "newInstance", "(Ljava/lang/String;Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;)Lcom/onetrust/otpublishers/headless/UI/fragment/OTSDKListFragment;", "LOG_TAG", "Ljava/lang/String;", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"com/onetrust/otpublishers/headless/UI/fragment/OTSDKListFragment$configureSearchBar$1$1", "Landroidx/appcompat/widget/SearchView$m;", "", "query", "", "onQueryTextSubmit", "(Ljava/lang/String;)Z", "newText", "onQueryTextChange", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements SearchView.m {
        public b() {
        }

        @Override // androidx.appcompat.widget.SearchView.m
        public boolean onQueryTextChange(String newText) {
            kotlin.jvm.internal.s.i(newText, "newText");
            if (newText.length() == 0) {
                x0.this.T().v("");
                return false;
            }
            x0.this.T().v(newText);
            return false;
        }

        @Override // androidx.appcompat.widget.SearchView.m
        public boolean onQueryTextSubmit(String query) {
            kotlin.jvm.internal.s.i(query, "query");
            x0.this.T().v(query);
            return false;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
    public static final class c extends kotlin.jvm.internal.u implements z30.a<Fragment> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Fragment f76975b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Fragment fragment) {
            super(0);
            this.f76975b = fragment;
        }

        @Override // z30.a
        public Fragment invoke() {
            return this.f76975b;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/g1;", "invoke", "()Landroidx/lifecycle/g1;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
    public static final class d extends kotlin.jvm.internal.u implements z30.a<androidx.view.g1> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ z30.a f76976b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(z30.a aVar) {
            super(0);
            this.f76976b = aVar;
        }

        @Override // z30.a
        public androidx.view.g1 invoke() {
            return (androidx.view.g1) this.f76976b.invoke();
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
    public static final class e extends kotlin.jvm.internal.u implements z30.a<ViewModelStore> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ l30.m f76977b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(l30.m mVar) {
            super(0);
            this.f76977b = mVar;
        }

        @Override // z30.a
        public ViewModelStore invoke() {
            ViewModelStore viewModelStore = androidx.fragment.app.u0.c(this.f76977b).getViewModelStore();
            kotlin.jvm.internal.s.h(viewModelStore, "owner.viewModelStore");
            return viewModelStore;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
    public static final class f extends kotlin.jvm.internal.u implements z30.a<CreationExtras> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ l30.m f76978b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(z30.a aVar, l30.m mVar) {
            super(0);
            this.f76978b = mVar;
        }

        @Override // z30.a
        public CreationExtras invoke() {
            androidx.view.g1 g1VarC = androidx.fragment.app.u0.c(this.f76978b);
            InterfaceC1410q interfaceC1410q = g1VarC instanceof InterfaceC1410q ? (InterfaceC1410q) g1VarC : null;
            CreationExtras defaultViewModelCreationExtras = interfaceC1410q != null ? interfaceC1410q.getDefaultViewModelCreationExtras() : null;
            return defaultViewModelCreationExtras == null ? CreationExtras.b.f7773c : defaultViewModelCreationExtras;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class g extends kotlin.jvm.internal.u implements z30.a<ViewModelProvider.Factory> {
        public g() {
            super(0);
        }

        @Override // z30.a
        public ViewModelProvider.Factory invoke() {
            Application application = x0.this.requireActivity().getApplication();
            kotlin.jvm.internal.s.h(application, "requireActivity().application");
            return new b.a(application);
        }
    }

    public x0() {
        g gVar = new g();
        l30.m mVarA = l30.n.a(l30.q.NONE, new d(new c(this)));
        this.f76966c = androidx.fragment.app.u0.b(this, kotlin.jvm.internal.o0.c(x.b.class), new e(mVarA), new f(null, mVarA), gVar);
        this.f76969f = new o.j();
    }

    public static final void A(final x0 this$0, DialogInterface dialogInterface) {
        com.google.android.material.bottomsheet.a aVar;
        kotlin.jvm.internal.s.i(this$0, "this$0");
        kotlin.jvm.internal.s.i(dialogInterface, "dialogInterface");
        this$0.f76972i = (com.google.android.material.bottomsheet.a) dialogInterface;
        this$0.f76969f.k(this$0.getActivity(), this$0.f76972i);
        com.google.android.material.bottomsheet.a aVar2 = this$0.f76972i;
        if (aVar2 != null) {
            aVar2.setCancelable(false);
        }
        com.google.android.material.bottomsheet.a aVar3 = this$0.f76972i;
        if (aVar3 != null) {
            aVar3.setCanceledOnTouchOutside(false);
        }
        if (this$0.requireArguments().containsKey("SDK_LIST_VIEW_TITLE") && (aVar = this$0.f76972i) != null) {
            aVar.setTitle(this$0.requireArguments().getString("SDK_LIST_VIEW_TITLE"));
        }
        com.google.android.material.bottomsheet.a aVar4 = this$0.f76972i;
        if (aVar4 != null) {
            aVar4.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: v.w0
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface2, int i11, KeyEvent keyEvent) {
                    return x0.M(this.f76959a, dialogInterface2, i11, keyEvent);
                }
            });
        }
    }

    public static final void B(x0 this$0, View view) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        this$0.a();
    }

    public static final void C(x0 this$0, Boolean it) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        y.b bVar = this$0.f76965b;
        kotlin.jvm.internal.s.f(bVar);
        SwitchCompat switchCompat = bVar.f88460b.f88485f;
        kotlin.jvm.internal.s.h(it, "it");
        switchCompat.setChecked(it.booleanValue());
    }

    public static final void D(x0 this$0, List it) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        kotlin.jvm.internal.s.h(it, "it");
        this$0.y(it);
    }

    public static final void E(x0 this$0, List selectedList, boolean z11) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        kotlin.jvm.internal.s.i(selectedList, "selectedCategories");
        x.b bVarT = this$0.T();
        bVarT.getClass();
        kotlin.jvm.internal.s.i(selectedList, "selectedList");
        bVarT.f85065q.n(selectedList);
        this$0.T().f85057i = z11;
        this$0.T().y();
        this$0.x(Boolean.valueOf(z11));
        boolean zA = this$0.T().A();
        if (Boolean.parseBoolean(this$0.T().f85054f)) {
            this$0.I(zA);
        } else {
            this$0.I(false);
        }
    }

    public static final void F(x0 this$0, SDKListData it) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        kotlin.jvm.internal.s.h(it, "it");
        this$0.f76971h = new t.o(it, this$0.f76968e, this$0.T().f85054f, this$0.T().f85055g, this$0.T().f85056h, new y0(this$0), new z0(this$0));
        y.b bVar = this$0.f76965b;
        kotlin.jvm.internal.s.f(bVar);
        bVar.f88460b.f88483d.setAdapter(this$0.f76971h);
        y.b bVar2 = this$0.f76965b;
        kotlin.jvm.internal.s.f(bVar2);
        bVar2.f88460b.f88483d.setItemAnimator(null);
        this$0.z(it);
        y.b bVar3 = this$0.f76965b;
        kotlin.jvm.internal.s.f(bVar3);
        CoordinatorLayout parentSdkList = bVar3.f88461c;
        kotlin.jvm.internal.s.h(parentSdkList, "parentSdkList");
        f.x.l(parentSdkList, it.backgroundColor);
        RelativeLayout relativeLayout = bVar3.f88460b.f88487h;
        kotlin.jvm.internal.s.h(relativeLayout, "mainLayout.sdkParentLayout");
        f.x.l(relativeLayout, it.backgroundColor);
        bVar3.f88460b.f88484e.setText(it.allowAllToggleTextProperty.f66732e);
        if (!c.b.n(it.allowAllToggleTextProperty.f66730c)) {
            bVar3.f88460b.f88484e.setTextColor(Color.parseColor(it.allowAllToggleTextProperty.f66730c));
        }
        this$0.J(bVar3.f88460b.f88485f.isChecked(), it);
        x.b bVarT = this$0.T();
        boolean z11 = false;
        if (Boolean.parseBoolean(bVarT.f85054f) && (!x.b.w(bVarT, null, 1) || bVarT.A())) {
            z11 = true;
        }
        this$0.I(z11);
        y.b bVar4 = this$0.f76965b;
        kotlin.jvm.internal.s.f(bVar4);
        y.f fVar = bVar4.f88460b;
        fVar.f88488i.setBackgroundColor(Color.parseColor(it.backgroundColor));
        fVar.f88486g.setTextColor(Color.parseColor(it.summaryTitle.f66730c));
        TextView sdkListPageTitle = fVar.f88486g;
        kotlin.jvm.internal.s.h(sdkListPageTitle, "sdkListPageTitle");
        f.x.l(sdkListPageTitle, it.backgroundColor);
        fVar.f88481b.setContentDescription(it.otSdkListUIProperty.f66896n.a());
        ImageView backFromSdklist = fVar.f88481b;
        kotlin.jvm.internal.s.h(backFromSdklist, "backFromSdklist");
        f.x.p(backFromSdklist, it.backButtonColor);
        this$0.x(null);
        this$0.N();
        this$0.O(it);
    }

    public static final void G(x0 this$0, SDKListData sdkListData, CompoundButton compoundButton, boolean z11) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        kotlin.jvm.internal.s.i(sdkListData, "$sdkListData");
        this$0.J(z11, sdkListData);
    }

    public static final void H(x0 this$0, y.f this_with, View view) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        kotlin.jvm.internal.s.i(this_with, "$this_with");
        boolean zIsChecked = this_with.f88485f.isChecked();
        x.b bVarT = this$0.T();
        bVarT.f85062n.clear();
        bVarT.f85063o.clear();
        Object objC = f.x.c(bVarT.f85066r);
        kotlin.jvm.internal.s.h(objC, "_sdkItems.requireValue()");
        for (SDKItem sDKItem : (Iterable) objC) {
            bVarT.f85062n.add(sDKItem.id);
            String groupId = bVarT.f85060l.c(sDKItem.id);
            if (groupId != null) {
                Map<String, List<String>> map = bVarT.f85063o;
                kotlin.jvm.internal.s.h(groupId, "groupId");
                map.put(groupId, bVarT.f85062n);
            }
        }
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = bVarT.f85052d;
        if (oTPublishersHeadlessSDK != null) {
            List<String> list = bVarT.f85062n;
            kotlin.jvm.internal.s.i(list, "<this>");
            JSONArray jSONArray = new JSONArray();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put((String) it.next());
            }
            oTPublishersHeadlessSDK.updateAllSDKConsentStatus(jSONArray, zIsChecked);
        }
        bVarT.y();
    }

    public static final boolean L(x0 this$0) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        this$0.T().v("");
        return false;
    }

    public static final boolean M(x0 this$0, DialogInterface dialogInterface, int i11, KeyEvent event) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        kotlin.jvm.internal.s.i(event, "event");
        if (i11 != 4 || event.getAction() != 1) {
            return false;
        }
        this$0.a();
        return true;
    }

    public static final void P(x0 this$0) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        y.b bVar = this$0.f76965b;
        kotlin.jvm.internal.s.f(bVar);
        bVar.f88460b.f88489j.setQuery(this$0.T().f85059k, true);
    }

    public static final void Q(x0 this$0, View view) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        c1 c1Var = this$0.f76973j;
        c1 c1Var2 = null;
        if (c1Var == null) {
            kotlin.jvm.internal.s.y("otSdkListFilterFragment");
            c1Var = null;
        }
        if (c1Var.isAdded()) {
            return;
        }
        c1 c1Var3 = this$0.f76973j;
        if (c1Var3 == null) {
            kotlin.jvm.internal.s.y("otSdkListFilterFragment");
        } else {
            c1Var2 = c1Var3;
        }
        c1Var2.show(this$0.requireActivity().getSupportFragmentManager(), OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG);
    }

    public static final void R(x0 this$0, List list) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        t.o oVar = this$0.f76971h;
        if (oVar != null) {
            oVar.E(list);
        }
    }

    public final void I(boolean z11) {
        y.b bVar = this.f76965b;
        kotlin.jvm.internal.s.f(bVar);
        y.f fVar = bVar.f88460b;
        SwitchCompat sdkAllowAllToggle = fVar.f88485f;
        kotlin.jvm.internal.s.h(sdkAllowAllToggle, "sdkAllowAllToggle");
        sdkAllowAllToggle.setVisibility(z11 ? 0 : 8);
        TextView sdkAllowAllTitle = fVar.f88484e;
        kotlin.jvm.internal.s.h(sdkAllowAllTitle, "sdkAllowAllTitle");
        sdkAllowAllTitle.setVisibility(z11 ? 0 : 8);
    }

    public final void J(boolean z11, SDKListData sDKListData) {
        o.j jVar;
        Context contextRequireContext;
        SwitchCompat switchCompat;
        String str;
        String str2;
        y.b bVar = this.f76965b;
        kotlin.jvm.internal.s.f(bVar);
        y.f fVar = bVar.f88460b;
        if (z11) {
            jVar = this.f76969f;
            contextRequireContext = requireContext();
            switchCompat = fVar.f88485f;
            str = sDKListData.toggleTrackColor;
            str2 = sDKListData.toggleThumbColorOn;
        } else {
            jVar = this.f76969f;
            contextRequireContext = requireContext();
            switchCompat = fVar.f88485f;
            str = sDKListData.toggleTrackColor;
            str2 = sDKListData.toggleThumbColorOff;
        }
        jVar.j(contextRequireContext, switchCompat, str, str2);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r12v0 n.h, still in use, count: 2, list:
          (r12v0 n.h) from 0x00f2: MOVE (r26v1 n.h) = (r12v0 n.h) (LINE:243)
          (r12v0 n.h) from 0x00fc: MOVE (r26v3 n.h) = (r12v0 n.h) (LINE:253)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:57)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:463)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:97)
        */
    public final boolean K(int r26) {
        /*
            Method dump skipped, instruction units count: 564
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v.x0.K(int):boolean");
    }

    public final void N() {
        y.b bVar = this.f76965b;
        kotlin.jvm.internal.s.f(bVar);
        SearchView searchView = bVar.f88460b.f88489j;
        searchView.setIconifiedByDefault(false);
        searchView.onActionViewExpanded();
        searchView.clearFocus();
        searchView.setOnQueryTextListener(new b());
        searchView.setOnCloseListener(new SearchView.l() { // from class: v.l0
            @Override // androidx.appcompat.widget.SearchView.l
            public final boolean onClose() {
                return x0.L(this.f76843a);
            }
        });
    }

    public final void O(SDKListData sDKListData) {
        y.b bVar = this.f76965b;
        kotlin.jvm.internal.s.f(bVar);
        SearchView searchView = bVar.f88460b.f88489j;
        String str = sDKListData.searchBarProperty.f66712i;
        kotlin.jvm.internal.s.h(str, "sdkListData.searchBarProperty.placeHolderText");
        if (str.length() > 0) {
            searchView.setQueryHint(sDKListData.searchBarProperty.f66712i);
        }
        EditText editText = (EditText) searchView.findViewById(h0.f.D);
        String str2 = sDKListData.searchBarProperty.f66705b;
        if (str2 != null && str2.length() != 0) {
            editText.setTextColor(Color.parseColor(sDKListData.searchBarProperty.f66705b));
        }
        String str3 = sDKListData.searchBarProperty.f66706c;
        if (str3 != null && str3.length() != 0) {
            editText.setHintTextColor(Color.parseColor(sDKListData.searchBarProperty.f66706c));
        }
        String str4 = sDKListData.searchBarProperty.f66707d;
        if (str4 != null && str4.length() != 0) {
            ((ImageView) searchView.findViewById(h0.f.B)).setColorFilter(Color.parseColor(sDKListData.searchBarProperty.f66707d), PorterDuff.Mode.SRC_IN);
        }
        String str5 = sDKListData.searchBarProperty.f66709f;
        if (str5 != null && str5.length() != 0) {
            ((ImageView) searchView.findViewById(h0.f.f33204y)).setColorFilter(Color.parseColor(sDKListData.searchBarProperty.f66709f), PorterDuff.Mode.SRC_IN);
        }
        View viewFindViewById = searchView.findViewById(h0.f.f33205z);
        viewFindViewById.setBackgroundResource(ry.c.f66446d);
        s.a aVar = sDKListData.searchBarProperty;
        String str6 = aVar.f66710g;
        boolean z11 = true;
        if (str6 == null || str6.length() == 0) {
            str6 = null;
        }
        if (str6 == null) {
            str6 = com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2;
        }
        kotlin.jvm.internal.s.h(str6, "searchBarProperty.border….isNullOrEmpty() } ?: \"0\"");
        String str7 = aVar.f66708e;
        if (str7 == null || str7.length() == 0) {
            str7 = null;
        }
        if (str7 == null) {
            str7 = sDKListData.backgroundColor;
        }
        String str8 = aVar.f66704a;
        if (str8 == null || str8.length() == 0) {
            str8 = null;
        }
        if (str8 == null) {
            str8 = "#2D6B6767";
        }
        kotlin.jvm.internal.s.h(str8, "searchBarProperty.backGr…nstants.TRANSPARENT_COLOR");
        String str9 = aVar.f66711h;
        if (str9 != null && str9.length() != 0) {
            z11 = false;
        }
        String str10 = z11 ? null : str9;
        if (str10 == null) {
            str10 = "20";
        }
        kotlin.jvm.internal.s.h(str10, "searchBarProperty.border…isNullOrEmpty() } ?: \"20\"");
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setStroke(Integer.parseInt(str6), Color.parseColor(str7));
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.parseColor(str8));
        gradientDrawable.setCornerRadius(Float.parseFloat(str10));
        viewFindViewById.setBackground(gradientDrawable);
    }

    public final void S(boolean z11) {
        y.b bVar = this.f76965b;
        kotlin.jvm.internal.s.f(bVar);
        ImageView imageView = bVar.f88460b.f88482c;
        if (T().f85067x.e() == null) {
            return;
        }
        String str = z11 ? ((SDKListData) f.x.c(T().f85067x)).filterOnColor : ((SDKListData) f.x.c(T().f85067x)).filterOffColor;
        kotlin.jvm.internal.s.h(imageView, "");
        f.x.p(imageView, str);
    }

    public final x.b T() {
        return (x.b) this.f76966c.getValue();
    }

    public final void U() {
        y.b bVar = this.f76965b;
        kotlin.jvm.internal.s.f(bVar);
        final y.f fVar = bVar.f88460b;
        fVar.f88481b.setOnClickListener(new View.OnClickListener() { // from class: v.o0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                x0.B(this.f76860a, view);
            }
        });
        fVar.f88482c.setOnClickListener(new View.OnClickListener() { // from class: v.p0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                x0.Q(this.f76865a, view);
            }
        });
        fVar.f88485f.setOnClickListener(new View.OnClickListener() { // from class: v.q0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                x0.H(this.f76918a, fVar, view);
            }
        });
    }

    public final void V() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: v.k0
            @Override // java.lang.Runnable
            public final void run() {
                x0.P(this.f76821a);
            }
        });
    }

    public final void a() {
        dismiss();
        T().u();
        x.b bVarT = T();
        for (String str : bVarT.f85063o.keySet()) {
            JSONArray it = bVarT.f85060l.e(str);
            kotlin.jvm.internal.s.h(it, "it");
            int length = it.length();
            int i11 = 0;
            int i12 = 0;
            for (int i13 = 0; i13 < length; i13++) {
                String string = it.get(i13).toString();
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK = bVarT.f85052d;
                if (oTPublishersHeadlessSDK == null || oTPublishersHeadlessSDK.getConsentStatusForSDKId(string) != 0) {
                    OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = bVarT.f85052d;
                    if (oTPublishersHeadlessSDK2 != null && 1 == oTPublishersHeadlessSDK2.getConsentStatusForSDKId(string) && (i12 = i12 + 1) == it.length()) {
                        OTPublishersHeadlessSDK oTPublishersHeadlessSDK3 = bVarT.f85052d;
                        if (oTPublishersHeadlessSDK3 != null) {
                            oTPublishersHeadlessSDK3.updatePurposeConsent(str, true, true);
                        }
                        i12 = 0;
                    }
                } else {
                    i11++;
                    if (i11 == it.length()) {
                        OTPublishersHeadlessSDK oTPublishersHeadlessSDK4 = bVarT.f85052d;
                        if (oTPublishersHeadlessSDK4 != null) {
                            oTPublishersHeadlessSDK4.updatePurposeConsent(str, false, true);
                        }
                        i11 = 0;
                    }
                }
            }
        }
        t.q qVar = this.f76970g;
        if (qVar != null) {
            qVar.a();
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.s.i(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        this.f76969f.k(requireActivity(), this.f76972i);
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setRetainInstance(true);
        x.b bVarT = T();
        Bundle arguments = getArguments();
        bVarT.getClass();
        if (arguments != null) {
            bVarT.f85055g = arguments.getString("ALWAYS_ACTIVE_TEXT", "Always Active");
            bVarT.f85056h = arguments.getString("ALWAYS_ACTIVE_TEXT_COLOR");
            bVarT.f85054f = arguments.getString("sdkLevelOptOutShow");
            bVarT.z(arguments.getString("OT_GROUP_ID_LIST"));
        }
        androidx.fragment.app.u activity = getActivity();
        if (w.b.i(activity, OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG)) {
            SharedPreferences sharedPreferences = activity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0);
            String str = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            String string = sharedPreferences.getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
            if (c.b.n(string)) {
                string = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            }
            if (!string.equals(OTThemeConstants.OT_SDK_UI_THEME)) {
                String string2 = activity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
                if (!c.b.n(string2)) {
                    str = string2;
                }
                if (!str.equals(OTThemeConstants.OT_THEME_APP_COMPACT_LIGHT_NO_ACTION_BAR_LANDSCAPE_FULL_SCREEN)) {
                    return;
                }
            }
            OTLogger.a(3, "OneTrust", "set theme to OT defined theme ");
            setStyle(0, ry.g.f66701a);
        }
    }

    @Override // com.google.android.material.bottomsheet.b, androidx.appcompat.app.o, androidx.fragment.app.o
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        kotlin.jvm.internal.s.h(dialogOnCreateDialog, "super.onCreateDialog(savedInstanceState)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: v.v0
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                x0.A(this.f76955a, dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View viewFindViewById;
        View viewFindViewById2;
        kotlin.jvm.internal.s.i(inflater, "inflater");
        View viewC = this.f76969f.c(requireContext(), inflater, container, ry.e.f66659e);
        int i11 = ry.d.f66570p2;
        View viewFindViewById3 = viewC.findViewById(i11);
        if (viewFindViewById3 == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(viewC.getResources().getResourceName(i11)));
        }
        int i12 = ry.d.J;
        ImageView imageView = (ImageView) viewFindViewById3.findViewById(i12);
        if (imageView != null) {
            i12 = ry.d.f66633x1;
            ImageView imageView2 = (ImageView) viewFindViewById3.findViewById(i12);
            if (imageView2 != null) {
                i12 = ry.d.T3;
                RecyclerView recyclerView = (RecyclerView) viewFindViewById3.findViewById(i12);
                if (recyclerView != null) {
                    i12 = ry.d.W3;
                    TextView textView = (TextView) viewFindViewById3.findViewById(i12);
                    if (textView != null) {
                        i12 = ry.d.X3;
                        SwitchCompat switchCompat = (SwitchCompat) viewFindViewById3.findViewById(i12);
                        if (switchCompat != null) {
                            i12 = ry.d.f66508h4;
                            TextView textView2 = (TextView) viewFindViewById3.findViewById(i12);
                            if (textView2 != null) {
                                RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById3;
                                i12 = ry.d.f66572p4;
                                TextView textView3 = (TextView) viewFindViewById3.findViewById(i12);
                                if (textView3 != null) {
                                    i12 = ry.d.f66588r4;
                                    SearchView searchView = (SearchView) viewFindViewById3.findViewById(i12);
                                    if (searchView != null && (viewFindViewById = viewFindViewById3.findViewById((i12 = ry.d.F6))) != null && (viewFindViewById2 = viewFindViewById3.findViewById((i12 = ry.d.G6))) != null) {
                                        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) viewC;
                                        y.b bVar = new y.b(coordinatorLayout, new y.f(relativeLayout, imageView, imageView2, recyclerView, textView, switchCompat, textView2, relativeLayout, textView3, searchView, viewFindViewById, viewFindViewById2), coordinatorLayout);
                                        this.f76965b = bVar;
                                        kotlin.jvm.internal.s.f(bVar);
                                        CoordinatorLayout coordinatorLayout2 = bVar.f88459a;
                                        kotlin.jvm.internal.s.h(coordinatorLayout2, "binding.root");
                                        return coordinatorLayout2;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewFindViewById3.getResources().getResourceName(i12)));
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f76965b = null;
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        kotlin.jvm.internal.s.i(outState, "outState");
        outState.putInt("NAV_FROM_PCDETAILS", !T().f85057i ? 1 : 0);
        super.onSaveInstanceState(outState);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.s.i(view, "view");
        super.onViewCreated(view, savedInstanceState);
        if (savedInstanceState != null && savedInstanceState.containsKey("NAV_FROM_PCDETAILS")) {
            int i11 = savedInstanceState.getInt("NAV_FROM_PCDETAILS");
            T().f85053e = i11 == 1;
            savedInstanceState.remove("NAV_FROM_PCDETAILS");
        }
        if (!K(o.j.b(requireContext(), this.f76968e))) {
            dismiss();
            return;
        }
        U();
        y.b bVar = this.f76965b;
        kotlin.jvm.internal.s.f(bVar);
        bVar.f88460b.f88483d.setLayoutManager(new LinearLayoutManager(requireContext()));
        V();
    }

    public final void x(Boolean bool) {
        y.b bVar = this.f76965b;
        kotlin.jvm.internal.s.f(bVar);
        y.f fVar = bVar.f88460b;
        s.l lVar = ((SDKListData) f.x.c(T().f85067x)).otSdkListUIProperty.f66897o;
        kotlin.jvm.internal.s.h(lVar, "viewModel.sdkListData.re…operty.filterIconProperty");
        if (bool != null) {
            S(bool.booleanValue());
            String strC = bool.booleanValue() ? lVar.c() : lVar.b();
            kotlin.jvm.internal.s.h(strC, "if (isEmptySelected) {\n …LabelStatus\n            }");
            fVar.f88482c.setContentDescription(strC + lVar.a());
            return;
        }
        S(T().f85053e);
        String strB = T().f85053e ? lVar.b() : lVar.c();
        kotlin.jvm.internal.s.h(strB, "if (viewModel.isFiltered…ARIALabelStatus\n        }");
        fVar.f88482c.setContentDescription(strB + lVar.a());
    }

    public final void y(List<String> list) {
        OTConfiguration oTConfiguration = this.f76968e;
        c1 c1Var = new c1();
        Bundle bundle = new Bundle();
        bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG);
        c1Var.setArguments(bundle);
        c1Var.f76650l = Collections.unmodifiableList(list);
        c1Var.f76651m = Collections.unmodifiableList(list);
        c1Var.f76654p = oTConfiguration;
        kotlin.jvm.internal.s.h(c1Var, "newInstance(\n           …figuration,\n            )");
        this.f76973j = c1Var;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = T().f85052d;
        c1 c1Var2 = null;
        if (oTPublishersHeadlessSDK != null) {
            c1 c1Var3 = this.f76973j;
            if (c1Var3 == null) {
                kotlin.jvm.internal.s.y("otSdkListFilterFragment");
                c1Var3 = null;
            }
            c1Var3.f76648j = oTPublishersHeadlessSDK;
        }
        c1 c1Var4 = this.f76973j;
        if (c1Var4 == null) {
            kotlin.jvm.internal.s.y("otSdkListFilterFragment");
        } else {
            c1Var2 = c1Var4;
        }
        c1Var2.f76649k = new c1.a() { // from class: v.n0
            @Override // v.c1.a
            public final void a(List list2, boolean z11) {
                x0.E(this.f76854a, list2, z11);
            }
        };
    }

    public final void z(final SDKListData sDKListData) {
        y.b bVar = this.f76965b;
        kotlin.jvm.internal.s.f(bVar);
        SwitchCompat switchCompat = bVar.f88460b.f88485f;
        switchCompat.setContentDescription(sDKListData.consentLabel);
        switchCompat.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: v.m0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                x0.G(this.f76848a, sDKListData, compoundButton, z11);
            }
        });
    }
}
