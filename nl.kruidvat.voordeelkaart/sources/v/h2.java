package v;

import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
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
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.cardview.widget.CardView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.InterfaceC1410q;
import androidx.view.ViewModelProvider;
import androidx.view.ViewModelStore;
import androidx.view.viewmodel.CreationExtras;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import n.VendorListData;
import v.j0;
import v.p2;
import v.u;
import x.d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0082\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u00132\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0003J\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u0003J\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b&\u0010%J\u0017\u0010'\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b'\u0010%J\u001f\u0010)\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u00172\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b)\u0010#J\u0017\u0010*\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b*\u0010%J\u0017\u0010+\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b+\u0010%J\u0017\u0010,\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b,\u0010%J/\u00101\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020-2\u0006\u00100\u001a\u00020-H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0006H\u0002¢\u0006\u0004\b3\u0010\u0003J'\u00107\u001a\u00020\u00062\u0006\u00105\u001a\u0002042\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u00106\u001a\u000204H\u0002¢\u0006\u0004\b7\u00108J\u001f\u0010:\u001a\u00020\u00062\u0006\u00109\u001a\u0002042\u0006\u00106\u001a\u000204H\u0002¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b<\u0010%J\u0017\u0010=\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b=\u0010%J\u000f\u0010>\u001a\u00020\u0006H\u0002¢\u0006\u0004\b>\u0010\u0003J#\u0010A\u001a\u00020\u00062\u0012\u0010@\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u0002040?H\u0002¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\bC\u0010%J\u0017\u0010E\u001a\u00020\u00172\u0006\u0010D\u001a\u00020\u001cH\u0003¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\u0006H\u0002¢\u0006\u0004\bG\u0010\u0003J\u000f\u0010H\u001a\u00020\u0006H\u0002¢\u0006\u0004\bH\u0010\u0003J\u000f\u0010I\u001a\u00020\u0006H\u0002¢\u0006\u0004\bI\u0010\u0003J\u0015\u0010L\u001a\u00020\u00062\u0006\u0010K\u001a\u00020J¢\u0006\u0004\bL\u0010MJ\u0017\u0010N\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\bN\u0010%J\u0017\u0010O\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\bO\u0010%J\u0017\u0010P\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\bP\u0010%J\u0017\u0010S\u001a\u00020\u00062\b\u0010R\u001a\u0004\u0018\u00010Q¢\u0006\u0004\bS\u0010TJ\u0015\u0010W\u001a\u00020\u00062\u0006\u0010V\u001a\u00020U¢\u0006\u0004\bW\u0010XJ\u000f\u0010Y\u001a\u00020\u0006H\u0002¢\u0006\u0004\bY\u0010\u0003R\u001b\u0010_\u001a\u00020Z8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R\u0018\u0010K\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010`R\u0016\u0010b\u001a\u00020a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010e\u001a\u00020d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010h\u001a\u00020g8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010j\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u0018\u0010m\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0018\u0010V\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010oR\u0016\u0010q\u001a\u00020p8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bq\u0010rR\u0014\u0010t\u001a\u00020s8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010uR\u0016\u0010w\u001a\u00020v8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bw\u0010xR\u0016\u0010z\u001a\u00020y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bz\u0010{R\u001d\u0010\u0081\u0001\u001a\u00020|8BX\u0082\u0084\u0002¢\u0006\r\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001¨\u0006\u0083\u0001"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/fragment/OTVendorListFragment;", "Lcom/google/android/material/bottomsheet/b;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Ll30/j0;", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onDestroyView", "", "isChecked", "allowAllOnClick", "(Z)V", "closeSearchView", "", "interactionCloseUi", "closeViews", "(I)V", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;", "vendorListData", "configureAllConsentToggleColor", "(ZLcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;)V", "configureAllowAllConsentTitle", "(Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;)V", "configureButtons", "configureFilterIcon", "isOn", "configureFilterIconColor", "configureLayouts", "configurePageHeader", "configureSearchViewColors", "Landroid/widget/Button;", "enabledButton", "disabledButtonOne", "disabledButtonTwo", "configureTabLayoutSelectedItem", "(Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;Landroid/widget/Button;Landroid/widget/Button;Landroid/widget/Button;)V", "configureTabLayoutVisibility", "", "id", "vendorMode", "handleItemToggleCheckedChange", "(Ljava/lang/String;ZLjava/lang/String;)V", "vendorId", "handleOnItemClicked", "(Ljava/lang/String;Ljava/lang/String;)V", "initAdapters", "initializeClickListeners", "initializeFragments", "", "selectedFilterMapGV", "initializePurposeListFragment", "(Ljava/util/Map;)V", "initializeSearchView", "themeMode", "initializeViewModel", "(I)Z", "onBackButtonClicked", "onFilterVendorsClicked", "onVendorsConfirmChoicesButtonClicked", "Lcom/onetrust/otpublishers/headless/Internal/Event/EventListenerSetter;", "eventListenerSetter", "setEventListener", "(Lcom/onetrust/otpublishers/headless/Internal/Event/EventListenerSetter;)V", "setGeneralVendorAdapter", "setGoogleAdapter", "setIabAdapter", "Lcom/onetrust/otpublishers/headless/UI/OTInteractionListener;", "listener", "setInteractionListener", "(Lcom/onetrust/otpublishers/headless/UI/OTInteractionListener;)V", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "otPublishersHeadlessSDK", "setOTInstance", "(Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;)V", "setSearchQuery", "Lcom/onetrust/otpublishers/headless/databinding/FragmentOtVendorsListBinding;", "binding$delegate", "Lsy/b;", "getBinding", "()Lcom/onetrust/otpublishers/headless/databinding/FragmentOtVendorsListBinding;", "binding", "Lcom/onetrust/otpublishers/headless/Internal/Event/EventListenerSetter;", "Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorGeneralAdapter;", "generalVendorAdapter", "Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorGeneralAdapter;", "Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorGoogleAdapter;", "googleVendorAdapter", "Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorGoogleAdapter;", "Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorAdapter;", "iabVendorAdapter", "Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorAdapter;", "interactionListener", "Lcom/onetrust/otpublishers/headless/UI/OTInteractionListener;", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "otConfiguration", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTPurposeListFragment;", "purposeListFragment", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTPurposeListFragment;", "Lcom/onetrust/otpublishers/headless/UI/Helper/UIUtils;", "uiUtils", "Lcom/onetrust/otpublishers/headless/UI/Helper/UIUtils;", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTVendorsDetailsFragment;", "vendorsDetailsFragment", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTVendorsDetailsFragment;", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTGeneralVendorsDetailsFragment;", "vendorsGeneralDetailsFragment", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTGeneralVendorsDetailsFragment;", "Lcom/onetrust/otpublishers/headless/UI/viewmodel/OTVendorListViewModel;", "viewModel$delegate", "Ll30/m;", "getViewModel", "()Lcom/onetrust/otpublishers/headless/UI/viewmodel/OTVendorListViewModel;", "viewModel", "Companion", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h2 extends com.google.android.material.bottomsheet.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final sy.b f76771b = f.x.k(this, b.f76784b);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l30.m f76772c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e.a f76773d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public OTConfiguration f76774e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o.j f76775f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public m.a f76776g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public OTPublishersHeadlessSDK f76777h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public j0 f76778i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p2 f76779j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public u f76780k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public t.f0 f76781l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public t.o0 f76782m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public t.m0 f76783n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ g40.l<Object>[] f76770p = {kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(h2.class, "binding", "getBinding()Lcom/onetrust/otpublishers/headless/databinding/FragmentOtVendorsListBinding;", 0))};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final a f76769o = new a();

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/fragment/OTVendorListFragment$Companion;", "", "<init>", "()V", "", "fragmentTag", "Lcom/onetrust/otpublishers/headless/Internal/Event/EventListenerSetter;", "eventListenerSetter", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "otConfiguration", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTVendorListFragment;", "newInstance", "(Ljava/lang/String;Lcom/onetrust/otpublishers/headless/Internal/Event/EventListenerSetter;Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;)Lcom/onetrust/otpublishers/headless/UI/fragment/OTVendorListFragment;", "LOG_TAG", "Ljava/lang/String;", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {
        public final h2 a(String fragmentTag, e.a aVar, OTConfiguration oTConfiguration) {
            kotlin.jvm.internal.s.i(fragmentTag, "fragmentTag");
            Bundle bundleB = j7.c.b(l30.z.a(OTFragmentTags.FRAGMENT_TAG, fragmentTag));
            h2 h2Var = new h2();
            h2Var.setArguments(bundleB);
            h2Var.f76773d = aVar;
            h2Var.f76774e = oTConfiguration;
            return h2Var;
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class b extends kotlin.jvm.internal.p implements z30.l<View, y.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f76784b = new b();

        public b() {
            super(1, y.c.class, "bind", "bind(Landroid/view/View;)Lcom/onetrust/otpublishers/headless/databinding/FragmentOtVendorsListBinding;", 0);
        }

        @Override // z30.l
        public y.c invoke(View view) {
            View viewFindViewById;
            View p02 = view;
            kotlin.jvm.internal.s.i(p02, "p0");
            int i11 = ry.d.f66570p2;
            View viewFindViewById2 = p02.findViewById(i11);
            if (viewFindViewById2 == null) {
                throw new NullPointerException("Missing required view with ID: ".concat(p02.getResources().getResourceName(i11)));
            }
            int i12 = ry.d.f66599t;
            TextView textView = (TextView) viewFindViewById2.findViewById(i12);
            if (textView != null) {
                i12 = ry.d.f66647z;
                SwitchCompat switchCompat = (SwitchCompat) viewFindViewById2.findViewById(i12);
                if (switchCompat != null) {
                    i12 = ry.d.A;
                    SwitchCompat switchCompat2 = (SwitchCompat) viewFindViewById2.findViewById(i12);
                    if (switchCompat2 != null) {
                        i12 = ry.d.B;
                        SwitchCompat switchCompat3 = (SwitchCompat) viewFindViewById2.findViewById(i12);
                        if (switchCompat3 != null) {
                            i12 = ry.d.K;
                            ImageView imageView = (ImageView) viewFindViewById2.findViewById(i12);
                            if (imageView != null) {
                                i12 = ry.d.f66576q0;
                                AppCompatButton appCompatButton = (AppCompatButton) viewFindViewById2.findViewById(i12);
                                if (appCompatButton != null) {
                                    i12 = ry.d.f66584r0;
                                    AppCompatButton appCompatButton2 = (AppCompatButton) viewFindViewById2.findViewById(i12);
                                    if (appCompatButton2 != null) {
                                        i12 = ry.d.f66592s0;
                                        AppCompatButton appCompatButton3 = (AppCompatButton) viewFindViewById2.findViewById(i12);
                                        if (appCompatButton3 != null) {
                                            i12 = ry.d.P0;
                                            TextView textView2 = (TextView) viewFindViewById2.findViewById(i12);
                                            if (textView2 != null) {
                                                i12 = ry.d.f66641y1;
                                                ImageView imageView2 = (ImageView) viewFindViewById2.findViewById(i12);
                                                if (imageView2 != null) {
                                                    i12 = ry.d.A1;
                                                    RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById2.findViewById(i12);
                                                    if (relativeLayout != null) {
                                                        i12 = ry.d.f66466c2;
                                                        TextView textView3 = (TextView) viewFindViewById2.findViewById(i12);
                                                        if (textView3 != null) {
                                                            i12 = ry.d.U3;
                                                            RecyclerView recyclerView = (RecyclerView) viewFindViewById2.findViewById(i12);
                                                            if (recyclerView != null) {
                                                                i12 = ry.d.f66580q4;
                                                                LinearLayout linearLayout = (LinearLayout) viewFindViewById2.findViewById(i12);
                                                                if (linearLayout != null) {
                                                                    i12 = ry.d.f66596s4;
                                                                    SearchView searchView = (SearchView) viewFindViewById2.findViewById(i12);
                                                                    if (searchView != null) {
                                                                        i12 = ry.d.G4;
                                                                        CardView cardView = (CardView) viewFindViewById2.findViewById(i12);
                                                                        if (cardView != null) {
                                                                            i12 = ry.d.f66582q6;
                                                                            TextView textView4 = (TextView) viewFindViewById2.findViewById(i12);
                                                                            if (textView4 != null) {
                                                                                i12 = ry.d.f66638x6;
                                                                                Button button = (Button) viewFindViewById2.findViewById(i12);
                                                                                if (button != null) {
                                                                                    RelativeLayout relativeLayout2 = (RelativeLayout) viewFindViewById2;
                                                                                    i12 = ry.d.F6;
                                                                                    View viewFindViewById3 = viewFindViewById2.findViewById(i12);
                                                                                    if (viewFindViewById3 != null && (viewFindViewById = viewFindViewById2.findViewById((i12 = ry.d.G6))) != null) {
                                                                                        return new y.c((CoordinatorLayout) p02, new y.h(relativeLayout2, textView, switchCompat, switchCompat2, switchCompat3, imageView, appCompatButton, appCompatButton2, appCompatButton3, textView2, imageView2, relativeLayout, textView3, recyclerView, linearLayout, searchView, cardView, textView4, button, relativeLayout2, viewFindViewById3, viewFindViewById));
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(viewFindViewById2.getResources().getResourceName(i12)));
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "id", "", "isChecked", "Ll30/j0;", "invoke", "(Ljava/lang/String;Z)V", "<anonymous>"}, k = 3, mv = {1, 6, 0})
    public static final class c extends kotlin.jvm.internal.u implements z30.p<String, Boolean, l30.j0> {
        public c() {
            super(2);
        }

        @Override // z30.p
        public l30.j0 invoke(String str, Boolean bool) {
            String id2 = str;
            boolean zBooleanValue = bool.booleanValue();
            kotlin.jvm.internal.s.i(id2, "id");
            h2.G(h2.this, id2, zBooleanValue, OTVendorListMode.IAB);
            return l30.j0.f45804a;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "vendorId", "Ll30/j0;", "invoke", "(Ljava/lang/String;)V", "<anonymous>"}, k = 3, mv = {1, 6, 0})
    public static final class d extends kotlin.jvm.internal.u implements z30.l<String, l30.j0> {
        public d() {
            super(1);
        }

        @Override // z30.l
        public l30.j0 invoke(String str) {
            String vendorId = str;
            kotlin.jvm.internal.s.i(vendorId, "vendorId");
            h2 h2Var = h2.this;
            a aVar = h2.f76769o;
            h2Var.y(vendorId, OTVendorListMode.IAB);
            return l30.j0.f45804a;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "id", "", "isChecked", "Ll30/j0;", "invoke", "(Ljava/lang/String;Z)V", "<anonymous>"}, k = 3, mv = {1, 6, 0})
    public static final class e extends kotlin.jvm.internal.u implements z30.p<String, Boolean, l30.j0> {
        public e() {
            super(2);
        }

        @Override // z30.p
        public l30.j0 invoke(String str, Boolean bool) {
            String id2 = str;
            boolean zBooleanValue = bool.booleanValue();
            kotlin.jvm.internal.s.i(id2, "id");
            h2.G(h2.this, id2, zBooleanValue, "google");
            return l30.j0.f45804a;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "id", "", "isChecked", "Ll30/j0;", "invoke", "(Ljava/lang/String;Z)V", "<anonymous>"}, k = 3, mv = {1, 6, 0})
    public static final class f extends kotlin.jvm.internal.u implements z30.p<String, Boolean, l30.j0> {
        public f() {
            super(2);
        }

        @Override // z30.p
        public l30.j0 invoke(String str, Boolean bool) {
            String id2 = str;
            boolean zBooleanValue = bool.booleanValue();
            kotlin.jvm.internal.s.i(id2, "id");
            h2.G(h2.this, id2, zBooleanValue, OTVendorListMode.GENERAL);
            return l30.j0.f45804a;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "vendorId", "Ll30/j0;", "invoke", "(Ljava/lang/String;)V", "<anonymous>"}, k = 3, mv = {1, 6, 0})
    public static final class g extends kotlin.jvm.internal.u implements z30.l<String, l30.j0> {
        public g() {
            super(1);
        }

        @Override // z30.l
        public l30.j0 invoke(String str) {
            String vendorId = str;
            kotlin.jvm.internal.s.i(vendorId, "vendorId");
            h2 h2Var = h2.this;
            a aVar = h2.f76769o;
            h2Var.y(vendorId, OTVendorListMode.GENERAL);
            return l30.j0.f45804a;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"com/onetrust/otpublishers/headless/UI/fragment/OTVendorListFragment$initializeSearchView$1$1", "Landroidx/appcompat/widget/SearchView$m;", "", "query", "", "onQueryTextSubmit", "(Ljava/lang/String;)Z", "newText", "onQueryTextChange", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class h implements SearchView.m {
        public h() {
        }

        @Override // androidx.appcompat.widget.SearchView.m
        public boolean onQueryTextChange(String newText) {
            kotlin.jvm.internal.s.i(newText, "newText");
            if (newText.length() == 0) {
                h2 h2Var = h2.this;
                a aVar = h2.f76769o;
                h2Var.Z().B("");
                return false;
            }
            h2 h2Var2 = h2.this;
            a aVar2 = h2.f76769o;
            h2Var2.Z().B(newText);
            return false;
        }

        @Override // androidx.appcompat.widget.SearchView.m
        public boolean onQueryTextSubmit(String query) {
            kotlin.jvm.internal.s.i(query, "query");
            h2 h2Var = h2.this;
            a aVar = h2.f76769o;
            h2Var.Z().B(query);
            return false;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
    public static final class i extends kotlin.jvm.internal.u implements z30.a<Fragment> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Fragment f76791b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Fragment fragment) {
            super(0);
            this.f76791b = fragment;
        }

        @Override // z30.a
        public Fragment invoke() {
            return this.f76791b;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/g1;", "invoke", "()Landroidx/lifecycle/g1;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
    public static final class j extends kotlin.jvm.internal.u implements z30.a<androidx.view.g1> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ z30.a f76792b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(z30.a aVar) {
            super(0);
            this.f76792b = aVar;
        }

        @Override // z30.a
        public androidx.view.g1 invoke() {
            return (androidx.view.g1) this.f76792b.invoke();
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
    public static final class k extends kotlin.jvm.internal.u implements z30.a<ViewModelStore> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ l30.m f76793b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(l30.m mVar) {
            super(0);
            this.f76793b = mVar;
        }

        @Override // z30.a
        public ViewModelStore invoke() {
            ViewModelStore viewModelStore = androidx.fragment.app.u0.c(this.f76793b).getViewModelStore();
            kotlin.jvm.internal.s.h(viewModelStore, "owner.viewModelStore");
            return viewModelStore;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
    public static final class l extends kotlin.jvm.internal.u implements z30.a<CreationExtras> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ l30.m f76794b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(z30.a aVar, l30.m mVar) {
            super(0);
            this.f76794b = mVar;
        }

        @Override // z30.a
        public CreationExtras invoke() {
            androidx.view.g1 g1VarC = androidx.fragment.app.u0.c(this.f76794b);
            InterfaceC1410q interfaceC1410q = g1VarC instanceof InterfaceC1410q ? (InterfaceC1410q) g1VarC : null;
            CreationExtras defaultViewModelCreationExtras = interfaceC1410q != null ? interfaceC1410q.getDefaultViewModelCreationExtras() : null;
            return defaultViewModelCreationExtras == null ? CreationExtras.b.f7773c : defaultViewModelCreationExtras;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class m extends kotlin.jvm.internal.u implements z30.a<ViewModelProvider.Factory> {
        public m() {
            super(0);
        }

        @Override // z30.a
        public ViewModelProvider.Factory invoke() {
            Application application = h2.this.requireActivity().getApplication();
            kotlin.jvm.internal.s.h(application, "requireActivity().application");
            return new d.a(application);
        }
    }

    public h2() {
        m mVar = new m();
        l30.m mVarA = l30.n.a(l30.q.NONE, new j(new i(this)));
        this.f76772c = androidx.fragment.app.u0.b(this, kotlin.jvm.internal.o0.c(x.d.class), new k(mVarA), new l(null, mVarA), mVar);
        this.f76775f = new o.j();
    }

    public static final void C(h2 this$0) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        this$0.Z().H();
    }

    public static final void D(final h2 this$0, DialogInterface dialogInterface) {
        s.y yVar;
        s.c cVar;
        kotlin.jvm.internal.s.i(this$0, "this$0");
        kotlin.jvm.internal.s.i(dialogInterface, "dialogInterface");
        com.google.android.material.bottomsheet.a aVar = (com.google.android.material.bottomsheet.a) dialogInterface;
        this$0.f76775f.k(this$0.requireActivity(), aVar);
        aVar.setCancelable(false);
        aVar.setCanceledOnTouchOutside(false);
        VendorListData kVarE = this$0.Z().f85076h.e();
        if (kVarE != null && (yVar = kVarE.vlPageHeaderTitle) != null && (cVar = yVar.f66882a) != null) {
            aVar.setTitle(cVar.f66732e);
        }
        aVar.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: v.y1
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i11, KeyEvent keyEvent) {
                return h2.P(this.f76984a, dialogInterface2, i11, keyEvent);
            }
        });
    }

    public static final void E(h2 this$0, View view) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        this$0.f76775f.s(new e.b(13), this$0.f76773d);
        this$0.m(3);
    }

    public static final void F(h2 this$0, Boolean it) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        SwitchCompat switchCompat = this$0.Q().f88463b.f88500c;
        kotlin.jvm.internal.s.h(it, "it");
        switchCompat.setChecked(it.booleanValue());
    }

    public static final void G(h2 h2Var, String id2, boolean z11, String mode) {
        x.d dVarZ = h2Var.Z();
        dVarZ.getClass();
        kotlin.jvm.internal.s.i(mode, "vendorMode");
        kotlin.jvm.internal.s.i(id2, "id");
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = dVarZ.f85074f;
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.updateVendorConsent(mode, id2, z11);
        }
        dVarZ.w(mode, id2, z11);
        e.b bVar = new e.b(15);
        bVar.f24613b = id2;
        bVar.f24614c = z11 ? 1 : 0;
        bVar.f24616e = mode;
        h2Var.f76775f.s(bVar, h2Var.f76773d);
        h2Var.f76775f.s(bVar, h2Var.f76773d);
        if (!z11) {
            x.d dVarZ2 = h2Var.Z();
            dVarZ2.getClass();
            kotlin.jvm.internal.s.i(mode, "mode");
            if (kotlin.jvm.internal.s.e(mode, OTVendorListMode.IAB) ? dVarZ2.F() : kotlin.jvm.internal.s.e(mode, "google") ? dVarZ2.E() : dVarZ2.C()) {
                h2Var.Q().f88463b.f88500c.setChecked(z11);
                return;
            }
            return;
        }
        x.d dVarZ3 = h2Var.Z();
        dVarZ3.getClass();
        kotlin.jvm.internal.s.i(mode, "mode");
        OTVendorUtils oTVendorUtils = dVarZ3.f85075g;
        if (oTVendorUtils != null) {
            oTVendorUtils.updateSelectAllButtonStatus(mode);
        }
    }

    public static final void H(h2 this$0, List list) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        t.f0 f0Var = this$0.f76781l;
        if (f0Var == null) {
            kotlin.jvm.internal.s.y("iabVendorAdapter");
            f0Var = null;
        }
        f0Var.E(list);
    }

    public static final void I(h2 this$0, Map selectedMap) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        kotlin.jvm.internal.s.i(selectedMap, "selectedMap");
        this$0.Z().y(selectedMap);
        this$0.X(!selectedMap.isEmpty(), (VendorListData) f.x.c(this$0.Z().f85076h));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void J(v.h2 r11, n.VendorListData r12) {
        /*
            Method dump skipped, instruction units count: 604
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v.h2.J(v.h2, n.k):void");
    }

    public static final void K(h2 this$0, VendorListData vendorListData, View view) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        kotlin.jvm.internal.s.i(vendorListData, "$vendorListData");
        this$0.k0(vendorListData);
    }

    public static final void L(h2 this$0, VendorListData vendorListData, CompoundButton compoundButton, boolean z11) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        kotlin.jvm.internal.s.i(vendorListData, "$vendorListData");
        OTLogger.a(3, "OneTrust", "onCreateViewSetOnCheckedChangeListener " + z11);
        this$0.O(z11, vendorListData);
    }

    public static final void M(h2 this$0, y.h this_with, View view) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        kotlin.jvm.internal.s.i(this_with, "$this_with");
        boolean zIsChecked = this_with.f88500c.isChecked();
        x.d dVarZ = this$0.Z();
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = dVarZ.f85074f;
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.updateAllVendorsConsentLocal((String) f.x.c(dVarZ.f85077i), zIsChecked);
        }
        dVarZ.H();
    }

    public static final void N(x.d this_with, h2 this$0, Map it) {
        kotlin.jvm.internal.s.i(this_with, "$this_with");
        kotlin.jvm.internal.s.i(this$0, "this$0");
        if (this_with.F()) {
            kotlin.jvm.internal.s.h(it, "it");
            this$0.z(it);
        }
    }

    public static final boolean P(h2 this$0, DialogInterface dialogInterface, int i11, KeyEvent event) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        kotlin.jvm.internal.s.i(event, "event");
        if (i11 != 4 || event.getAction() != 1) {
            return false;
        }
        this$0.f76775f.s(new e.b(13), this$0.f76773d);
        this$0.m(3);
        return true;
    }

    public static final void S(h2 this$0) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        this$0.Z().H();
    }

    public static final void T(h2 this$0, View view) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        x.d dVarZ = this$0.Z();
        dVarZ.getClass();
        kotlin.jvm.internal.s.i(OTConsentInteractionType.VENDOR_LIST_CONFIRM, OTVendorUtils.CONSENT_TYPE);
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = dVarZ.f85074f;
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.saveConsent(OTConsentInteractionType.VENDOR_LIST_CONFIRM);
        }
        this$0.f76775f.s(new e.b(14), this$0.f76773d);
        e.b bVar = new e.b(17);
        bVar.f24615d = OTConsentInteractionType.VENDOR_LIST_CONFIRM;
        this$0.f76775f.s(bVar, this$0.f76773d);
        this$0.m(1);
    }

    public static final void U(h2 this$0, List list) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        t.o0 o0Var = this$0.f76782m;
        if (o0Var == null) {
            kotlin.jvm.internal.s.y("googleVendorAdapter");
            o0Var = null;
        }
        o0Var.E(list);
    }

    public static final void V(h2 this$0, VendorListData vendorListData, View view) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        kotlin.jvm.internal.s.i(vendorListData, "$vendorListData");
        this$0.j0(vendorListData);
    }

    public static final void W(x.d this_with, h2 this$0, Map it) {
        kotlin.jvm.internal.s.i(this_with, "$this_with");
        kotlin.jvm.internal.s.i(this$0, "this$0");
        if (this_with.F()) {
            return;
        }
        kotlin.jvm.internal.s.h(it, "it");
        this$0.z(it);
    }

    public static final void b0(h2 this$0, View view) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        j0 j0Var = this$0.f76778i;
        j0 j0Var2 = null;
        if (j0Var == null) {
            kotlin.jvm.internal.s.y("purposeListFragment");
            j0Var = null;
        }
        if (j0Var.isAdded()) {
            return;
        }
        j0Var.f76817r = (String) f.x.c(this$0.Z().f85077i);
        j0 j0Var3 = this$0.f76778i;
        if (j0Var3 == null) {
            kotlin.jvm.internal.s.y("purposeListFragment");
        } else {
            j0Var2 = j0Var3;
        }
        j0Var2.show(this$0.getParentFragmentManager(), OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
    }

    public static final void c0(h2 this$0, List list) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        t.m0 m0Var = this$0.f76783n;
        if (m0Var == null) {
            kotlin.jvm.internal.s.y("generalVendorAdapter");
            m0Var = null;
        }
        m0Var.E(list);
    }

    public static final void d0(h2 this$0, VendorListData vendorListData, View view) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        kotlin.jvm.internal.s.i(vendorListData, "$vendorListData");
        this$0.i0(vendorListData);
    }

    public static final boolean e0(h2 this$0) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        this$0.Z().B("");
        return false;
    }

    public static final void h0(h2 this$0) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        this$0.Q().f88463b.f88508k.setQuery(this$0.Z().f85073e, true);
    }

    public final void A(VendorListData kVar) {
        SearchView searchView = Q().f88463b.f88508k;
        s.a aVar = kVar.searchBarProperty;
        String str = aVar.f66712i;
        kotlin.jvm.internal.s.h(str, "searchBarProperty.placeHolderText");
        if (str.length() > 0) {
            searchView.setQueryHint(aVar.f66712i);
        }
        String str2 = aVar.f66705b;
        if (str2 != null && str2.length() != 0) {
            ((EditText) searchView.findViewById(h0.f.D)).setTextColor(Color.parseColor(aVar.f66705b));
        }
        String str3 = aVar.f66706c;
        if (str3 != null && str3.length() != 0) {
            ((EditText) searchView.findViewById(h0.f.D)).setHintTextColor(Color.parseColor(aVar.f66706c));
        }
        String str4 = aVar.f66707d;
        if (str4 != null && str4.length() != 0) {
            ((ImageView) searchView.findViewById(h0.f.B)).setColorFilter(Color.parseColor(aVar.f66707d), PorterDuff.Mode.SRC_IN);
        }
        String str5 = aVar.f66709f;
        if (str5 != null && str5.length() != 0) {
            ((ImageView) searchView.findViewById(h0.f.f33204y)).setColorFilter(Color.parseColor(aVar.f66709f), PorterDuff.Mode.SRC_IN);
        }
        int i11 = h0.f.f33205z;
        searchView.findViewById(i11).setBackgroundResource(ry.c.f66446d);
        String str6 = aVar.f66710g;
        String str7 = aVar.f66708e;
        String str8 = aVar.f66704a;
        String str9 = aVar.f66711h;
        GradientDrawable gradientDrawable = new GradientDrawable();
        kotlin.jvm.internal.s.f(str6);
        gradientDrawable.setStroke(Integer.parseInt(str6), Color.parseColor(str7));
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.parseColor(str8));
        kotlin.jvm.internal.s.f(str9);
        gradientDrawable.setCornerRadius(Float.parseFloat(str9));
        searchView.findViewById(i11).setBackground(gradientDrawable);
    }

    public final void B(VendorListData kVar, Button button, Button button2, Button button3) {
        y.h hVar = Q().f88463b;
        String str = kVar.confirmMyChoiceProperty.f66767b;
        x.d dVarZ = Z();
        String strC = ((VendorListData) f.x.c(dVarZ.f85076h)).confirmMyChoiceProperty.c();
        boolean z11 = true;
        if (strC == null || strC.length() == 0) {
            strC = null;
        }
        if (strC == null) {
            strC = ((VendorListData) f.x.c(dVarZ.f85076h)).pcButtonTextColor;
        }
        x.d dVarZ2 = Z();
        String str2 = ((VendorListData) f.x.c(dVarZ2.f85076h)).vlTitleTextProperty.f66730c;
        if (str2 != null && str2.length() != 0) {
            z11 = false;
        }
        String str3 = z11 ? null : str2;
        if (str3 == null) {
            str3 = ((VendorListData) f.x.c(dVarZ2.f85076h)).pcTextColor;
        }
        f.x.m(button, strC);
        kotlin.jvm.internal.s.i(button, "<this>");
        if (str != null && str.length() != 0) {
            button.setBackgroundColor(Color.parseColor(str));
        }
        f.x.m(button2, str3);
        button2.setBackgroundColor(0);
        f.x.m(button3, str3);
        button3.setBackgroundColor(0);
        hVar.f88509l.setCardBackgroundColor(0);
    }

    public final void O(boolean z11, VendorListData kVar) {
        o.j jVar;
        Context contextRequireContext;
        SwitchCompat switchCompat;
        String str;
        String str2;
        y.h hVar = Q().f88463b;
        if (z11) {
            jVar = this.f76775f;
            contextRequireContext = requireContext();
            switchCompat = hVar.f88500c;
            str = kVar.toggleTrackColor;
            str2 = kVar.toggleThumbOnColor;
        } else {
            jVar = this.f76775f;
            contextRequireContext = requireContext();
            switchCompat = hVar.f88500c;
            str = kVar.toggleTrackColor;
            str2 = kVar.toggleThumbOffColor;
        }
        jVar.j(contextRequireContext, switchCompat, str, str2);
    }

    public final y.c Q() {
        return (y.c) this.f76771b.getValue(this, f76770p[0]);
    }

    public final void R(VendorListData kVar) {
        VendorListData kVar2;
        this.f76781l = new t.f0(kVar, this.f76774e, new c(), new d());
        if (Z().f85071c.s()) {
            this.f76782m = new t.o0(kVar, this.f76774e, new e());
        }
        if (Z().f85071c.f35763b.b()) {
            f.m mVarA = new f.m(requireContext()).a();
            kotlin.jvm.internal.s.h(mVarA, "generalVendorHelper.vendorLabels");
            Q().f88463b.f88502e.setText(mVarA.f26788a);
            if (!x60.r.H(Z().f85071c.q(), "IAB2", true)) {
                Z().D(OTVendorListMode.GENERAL);
            }
            kVar2 = kVar;
            this.f76783n = new t.m0(kVar2, this.f76774e, Z().f85071c.f35763b.c(), new f(), new g());
        } else {
            kVar2 = kVar;
        }
        x.d dVarZ = Z();
        if (dVarZ.C()) {
            i0(kVar2);
        } else if (dVarZ.E()) {
            j0(kVar2);
        } else {
            k0(kVar2);
        }
    }

    public final void X(boolean z11, VendorListData kVar) {
        y.h hVar = Q().f88463b;
        String str = z11 ? kVar.filterOnColor : kVar.filterOffColor;
        if (str == null) {
            return;
        }
        hVar.f88505h.getDrawable().setTint(Color.parseColor(str));
    }

    public final boolean Y(int i11) {
        final x.d dVarZ = Z();
        if (this.f76777h == null) {
            Context context = getContext();
            kotlin.jvm.internal.s.f(context);
            this.f76777h = new OTPublishersHeadlessSDK(context);
        }
        OTPublishersHeadlessSDK otPublishersHeadlessSDK = this.f76777h;
        kotlin.jvm.internal.s.f(otPublishersHeadlessSDK);
        dVarZ.getClass();
        kotlin.jvm.internal.s.i(otPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        dVarZ.f85074f = otPublishersHeadlessSDK;
        dVarZ.f85075g = otPublishersHeadlessSDK.getOtVendorUtils();
        if (!dVarZ.A(i11)) {
            return false;
        }
        dVarZ.f85079k.h(getViewLifecycleOwner(), new androidx.view.l0() { // from class: v.l1
            @Override // androidx.view.l0
            public final void a(Object obj) {
                h2.N(dVarZ, this, (Map) obj);
            }
        });
        dVarZ.f85080l.h(getViewLifecycleOwner(), new androidx.view.l0() { // from class: v.w1
            @Override // androidx.view.l0
            public final void a(Object obj) {
                h2.W(dVarZ, this, (Map) obj);
            }
        });
        dVarZ.f85076h.h(getViewLifecycleOwner(), new androidx.view.l0() { // from class: v.z1
            @Override // androidx.view.l0
            public final void a(Object obj) {
                h2.J(this.f76988a, (VendorListData) obj);
            }
        });
        dVarZ.f85081m.h(getViewLifecycleOwner(), new androidx.view.l0() { // from class: v.a2
            @Override // androidx.view.l0
            public final void a(Object obj) {
                h2.H(this.f76619a, (List) obj);
            }
        });
        dVarZ.f85082n.h(getViewLifecycleOwner(), new androidx.view.l0() { // from class: v.b2
            @Override // androidx.view.l0
            public final void a(Object obj) {
                h2.U(this.f76623a, (List) obj);
            }
        });
        dVarZ.f85083o.h(getViewLifecycleOwner(), new androidx.view.l0() { // from class: v.c2
            @Override // androidx.view.l0
            public final void a(Object obj) {
                h2.c0(this.f76656a, (List) obj);
            }
        });
        dVarZ.f85078j.h(getViewLifecycleOwner(), new androidx.view.l0() { // from class: v.d2
            @Override // androidx.view.l0
            public final void a(Object obj) {
                h2.F(this.f76707a, (Boolean) obj);
            }
        });
        return true;
    }

    public final x.d Z() {
        return (x.d) this.f76772c.getValue();
    }

    public final void a() {
        y.h hVar = Q().f88463b;
        if (x60.r.H("IAB2", Z().f85071c.q(), true)) {
            boolean zS = Z().f85071c.s();
            boolean zB = Z().f85071c.f35763b.b();
            CardView tabLayout = hVar.f88509l;
            kotlin.jvm.internal.s.h(tabLayout, "tabLayout");
            tabLayout.setVisibility((zS || zB) ? 0 : 8);
            AppCompatButton buttonGeneralVendors = hVar.f88502e;
            kotlin.jvm.internal.s.h(buttonGeneralVendors, "buttonGeneralVendors");
            buttonGeneralVendors.setVisibility(zB ? 0 : 8);
            AppCompatButton buttonGoogleVendors = hVar.f88503f;
            kotlin.jvm.internal.s.h(buttonGoogleVendors, "buttonGoogleVendors");
            buttonGoogleVendors.setVisibility(zS ? 0 : 8);
        }
    }

    public final void a0(final VendorListData kVar) {
        final y.h hVar = Q().f88463b;
        hVar.f88500c.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: v.g2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                h2.L(this.f76764a, kVar, compoundButton, z11);
            }
        });
        hVar.f88501d.setOnClickListener(new View.OnClickListener() { // from class: v.m1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h2.E(this.f76850a, view);
            }
        });
        hVar.f88511n.setOnClickListener(new View.OnClickListener() { // from class: v.n1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h2.T(this.f76855a, view);
            }
        });
        hVar.f88500c.setOnClickListener(new View.OnClickListener() { // from class: v.o1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h2.M(this.f76861a, hVar, view);
            }
        });
        hVar.f88505h.setOnClickListener(new View.OnClickListener() { // from class: v.p1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h2.b0(this.f76866a, view);
            }
        });
        hVar.f88504g.setOnClickListener(new View.OnClickListener() { // from class: v.q1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h2.K(this.f76920a, kVar, view);
            }
        });
        hVar.f88503f.setOnClickListener(new View.OnClickListener() { // from class: v.r1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h2.V(this.f76924a, kVar, view);
            }
        });
        hVar.f88502e.setOnClickListener(new View.OnClickListener() { // from class: v.s1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h2.d0(this.f76928a, kVar, view);
            }
        });
    }

    public final void f0() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: v.f2
            @Override // java.lang.Runnable
            public final void run() {
                h2.h0(this.f76715a);
            }
        });
    }

    public final void g0(VendorListData kVar) {
        SearchView searchView = Q().f88463b.f88508k;
        searchView.setIconifiedByDefault(false);
        searchView.onActionViewExpanded();
        searchView.clearFocus();
        searchView.setOnQueryTextListener(new h());
        searchView.setOnCloseListener(new SearchView.l() { // from class: v.v1
            @Override // androidx.appcompat.widget.SearchView.l
            public final boolean onClose() {
                return h2.e0(this.f76956a);
            }
        });
        A(kVar);
    }

    public final void i0(VendorListData kVar) {
        y.h hVar = Q().f88463b;
        Z().D(OTVendorListMode.GENERAL);
        Z().H();
        ImageView filterVendors = hVar.f88505h;
        kotlin.jvm.internal.s.h(filterVendors, "filterVendors");
        filterVendors.setVisibility(0);
        SearchView searchVendor = hVar.f88508k;
        kotlin.jvm.internal.s.h(searchVendor, "searchVendor");
        searchVendor.setVisibility(0);
        RecyclerView recyclerView = hVar.f88507j;
        t.m0 m0Var = this.f76783n;
        if (m0Var == null) {
            kotlin.jvm.internal.s.y("generalVendorAdapter");
            m0Var = null;
        }
        recyclerView.setAdapter(m0Var);
        boolean z11 = kVar.isGeneralVendorToggleEnabled;
        SwitchCompat allConsentToggle = hVar.f88500c;
        kotlin.jvm.internal.s.h(allConsentToggle, "allConsentToggle");
        allConsentToggle.setVisibility(z11 ? 0 : 8);
        TextView vendorAllowAllTitle = hVar.f88510m;
        kotlin.jvm.internal.s.h(vendorAllowAllTitle, "vendorAllowAllTitle");
        vendorAllowAllTitle.setVisibility(z11 ? 0 : 8);
        View view3 = hVar.f88513p;
        kotlin.jvm.internal.s.h(view3, "view3");
        view3.setVisibility(z11 ? 0 : 8);
        AppCompatButton buttonGeneralVendors = hVar.f88502e;
        kotlin.jvm.internal.s.h(buttonGeneralVendors, "buttonGeneralVendors");
        AppCompatButton buttonIabVendors = hVar.f88504g;
        kotlin.jvm.internal.s.h(buttonIabVendors, "buttonIabVendors");
        AppCompatButton buttonGoogleVendors = hVar.f88503f;
        kotlin.jvm.internal.s.h(buttonGoogleVendors, "buttonGoogleVendors");
        B(kVar, buttonGeneralVendors, buttonIabVendors, buttonGoogleVendors);
        X(!((Map) f.x.c(Z().f85080l)).isEmpty(), kVar);
    }

    public final void j0(VendorListData kVar) {
        y.h hVar = Q().f88463b;
        Z().D("google");
        Z().H();
        ImageView filterVendors = hVar.f88505h;
        kotlin.jvm.internal.s.h(filterVendors, "filterVendors");
        filterVendors.setVisibility(8);
        SearchView searchVendor = hVar.f88508k;
        kotlin.jvm.internal.s.h(searchVendor, "searchVendor");
        searchVendor.setVisibility(0);
        SwitchCompat allConsentToggle = hVar.f88500c;
        kotlin.jvm.internal.s.h(allConsentToggle, "allConsentToggle");
        allConsentToggle.setVisibility(0);
        TextView vendorAllowAllTitle = hVar.f88510m;
        kotlin.jvm.internal.s.h(vendorAllowAllTitle, "vendorAllowAllTitle");
        vendorAllowAllTitle.setVisibility(0);
        View view3 = hVar.f88513p;
        kotlin.jvm.internal.s.h(view3, "view3");
        view3.setVisibility(0);
        RecyclerView recyclerView = hVar.f88507j;
        t.o0 o0Var = this.f76782m;
        if (o0Var == null) {
            kotlin.jvm.internal.s.y("googleVendorAdapter");
            o0Var = null;
        }
        recyclerView.setAdapter(o0Var);
        AppCompatButton buttonGoogleVendors = hVar.f88503f;
        kotlin.jvm.internal.s.h(buttonGoogleVendors, "buttonGoogleVendors");
        AppCompatButton buttonIabVendors = hVar.f88504g;
        kotlin.jvm.internal.s.h(buttonIabVendors, "buttonIabVendors");
        AppCompatButton buttonGeneralVendors = hVar.f88502e;
        kotlin.jvm.internal.s.h(buttonGeneralVendors, "buttonGeneralVendors");
        B(kVar, buttonGoogleVendors, buttonIabVendors, buttonGeneralVendors);
    }

    public final void k0(VendorListData kVar) {
        y.h hVar = Q().f88463b;
        Z().D(OTVendorListMode.IAB);
        Z().H();
        ImageView filterVendors = hVar.f88505h;
        kotlin.jvm.internal.s.h(filterVendors, "filterVendors");
        filterVendors.setVisibility(0);
        SearchView searchVendor = hVar.f88508k;
        kotlin.jvm.internal.s.h(searchVendor, "searchVendor");
        searchVendor.setVisibility(0);
        SwitchCompat allConsentToggle = hVar.f88500c;
        kotlin.jvm.internal.s.h(allConsentToggle, "allConsentToggle");
        allConsentToggle.setVisibility(0);
        TextView vendorAllowAllTitle = hVar.f88510m;
        kotlin.jvm.internal.s.h(vendorAllowAllTitle, "vendorAllowAllTitle");
        vendorAllowAllTitle.setVisibility(0);
        View view3 = hVar.f88513p;
        kotlin.jvm.internal.s.h(view3, "view3");
        view3.setVisibility(0);
        RecyclerView recyclerView = hVar.f88507j;
        t.f0 f0Var = this.f76781l;
        if (f0Var == null) {
            kotlin.jvm.internal.s.y("iabVendorAdapter");
            f0Var = null;
        }
        recyclerView.setAdapter(f0Var);
        AppCompatButton buttonIabVendors = hVar.f88504g;
        kotlin.jvm.internal.s.h(buttonIabVendors, "buttonIabVendors");
        AppCompatButton buttonGeneralVendors = hVar.f88502e;
        kotlin.jvm.internal.s.h(buttonGeneralVendors, "buttonGeneralVendors");
        AppCompatButton buttonGoogleVendors = hVar.f88503f;
        kotlin.jvm.internal.s.h(buttonGoogleVendors, "buttonGoogleVendors");
        B(kVar, buttonIabVendors, buttonGeneralVendors, buttonGoogleVendors);
        X(Z().G(), kVar);
    }

    public final void m(int i11) {
        dismiss();
        m.a aVar = this.f76776g;
        if (aVar != null) {
            aVar.m(i11);
        }
        ((Map) f.x.c(Z().f85079k)).clear();
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setRetainInstance(true);
        x.d dVarZ = Z();
        Bundle arguments = getArguments();
        dVarZ.getClass();
        if (arguments != null) {
            dVarZ.D((arguments.containsKey("generalVendors") && arguments.getBoolean("generalVendors")) ? OTVendorListMode.GENERAL : OTVendorListMode.IAB);
            String string = arguments.getString("PURPOSE_MAP");
            Map<String, String> mapE = (dVarZ.F() ? dVarZ.f85079k : dVarZ.f85080l).e();
            if (mapE == null || mapE.isEmpty()) {
                Map<String, String> mapV = dVarZ.v(string);
                if (mapV == null) {
                    mapV = new LinkedHashMap<>();
                }
                dVarZ.y(mapV);
            }
        }
        androidx.fragment.app.u activity = getActivity();
        if (w.b.i(activity, OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG)) {
            SharedPreferences sharedPreferences = activity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0);
            String str = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            String string2 = sharedPreferences.getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
            if (c.b.n(string2)) {
                string2 = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            }
            if (!string2.equals(OTThemeConstants.OT_SDK_UI_THEME)) {
                String string3 = activity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
                if (!c.b.n(string3)) {
                    str = string3;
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
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: v.e2
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                h2.D(this.f76711a, dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.s.i(inflater, "inflater");
        View viewC = this.f76775f.c(requireContext(), inflater, container, ry.e.f66663i);
        kotlin.jvm.internal.s.h(viewC, "uiUtils.getOTView(requir…fragment_ot_vendors_list)");
        return viewC;
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        OTVendorUtils oTVendorUtils = Z().f85075g;
        if (oTVendorUtils != null) {
            oTVendorUtils.setSelectAllButtonListener(null);
        }
        this.f76773d = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.s.i(view, "view");
        super.onViewCreated(view, savedInstanceState);
        if (!Y(o.j.b(requireContext(), this.f76774e))) {
            dismiss();
            return;
        }
        OTConfiguration oTConfiguration = this.f76774e;
        p2 p2Var = new p2();
        Bundle bundle = new Bundle();
        bundle.putString("string", OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
        p2Var.setArguments(bundle);
        p2Var.f76876e2 = oTConfiguration;
        kotlin.jvm.internal.s.h(p2Var, "newInstance(\n           …otConfiguration\n        )");
        this.f76779j = p2Var;
        OTConfiguration oTConfiguration2 = this.f76774e;
        u uVar = new u();
        Bundle bundle2 = new Bundle();
        bundle2.putString("string", OTFragmentTags.OT_GENERAL_VENDOR_DETAILS_TAG);
        uVar.setArguments(bundle2);
        uVar.H = oTConfiguration2;
        kotlin.jvm.internal.s.h(uVar, "newInstance(\n           …otConfiguration\n        )");
        this.f76780k = uVar;
        f0();
    }

    public final void x(OTPublishersHeadlessSDK otPublishersHeadlessSDK) {
        kotlin.jvm.internal.s.i(otPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        this.f76777h = otPublishersHeadlessSDK;
    }

    public final void y(String str, String str2) {
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK;
        u uVar = null;
        if (kotlin.jvm.internal.s.e(str2, OTVendorListMode.IAB)) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = Z().f85074f;
            if ((oTPublishersHeadlessSDK2 != null ? oTPublishersHeadlessSDK2.getVendorDetails(str2, str) : null) == null && (oTPublishersHeadlessSDK = Z().f85074f) != null) {
                oTPublishersHeadlessSDK.reInitVendorArray();
            }
        }
        if (kotlin.jvm.internal.s.e(str2, OTVendorListMode.IAB)) {
            p2 p2Var = this.f76779j;
            if (p2Var == null) {
                kotlin.jvm.internal.s.y("vendorsDetailsFragment");
                p2Var = null;
            }
            if (p2Var.isAdded() || getActivity() == null) {
                return;
            }
            p2 p2Var2 = this.f76779j;
            if (p2Var2 == null) {
                kotlin.jvm.internal.s.y("vendorsDetailsFragment");
                p2Var2 = null;
            }
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK3 = Z().f85074f;
            if (oTPublishersHeadlessSDK3 != null) {
                p2Var2.C = oTPublishersHeadlessSDK3;
            }
            p2Var2.f76882h2 = this.f76773d;
            p2Var2.setArguments(j7.c.b(l30.z.a("vendorId", str)));
            p2Var2.f76899y1 = new p2.b() { // from class: v.t1
                @Override // v.p2.b
                public final void a() {
                    h2.C(this.f76932a);
                }
            };
            p2Var2.show(getParentFragmentManager(), OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
        }
        if (kotlin.jvm.internal.s.e(str2, OTVendorListMode.GENERAL)) {
            u uVar2 = this.f76780k;
            if (uVar2 == null) {
                kotlin.jvm.internal.s.y("vendorsGeneralDetailsFragment");
                uVar2 = null;
            }
            if (uVar2.isAdded() || getActivity() == null) {
                return;
            }
            u uVar3 = this.f76780k;
            if (uVar3 == null) {
                kotlin.jvm.internal.s.y("vendorsGeneralDetailsFragment");
            } else {
                uVar = uVar3;
            }
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK4 = Z().f85074f;
            if (oTPublishersHeadlessSDK4 != null) {
                uVar.f76944m = oTPublishersHeadlessSDK4;
            }
            uVar.X = this.f76773d;
            uVar.setArguments(j7.c.b(l30.z.a("vendorId", str)));
            uVar.f76951y = new u.a() { // from class: v.u1
                @Override // v.u.a
                public final void a() {
                    h2.S(this.f76953a);
                }
            };
            uVar.show(getParentFragmentManager(), OTFragmentTags.OT_GENERAL_VENDOR_DETAILS_TAG);
        }
    }

    public final void z(Map<String, String> map) {
        OTConfiguration oTConfiguration = this.f76774e;
        String str = (String) f.x.c(Z().f85077i);
        j0 j0Var = new j0();
        Bundle bundle = new Bundle();
        bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
        j0Var.setArguments(bundle);
        j0Var.f76812m = map;
        j0Var.f76811l = map;
        j0Var.f76814o = oTConfiguration;
        j0Var.f76817r = str;
        kotlin.jvm.internal.s.h(j0Var, "newInstance(\n           …ireValue(),\n            )");
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = Z().f85074f;
        if (oTPublishersHeadlessSDK != null) {
            j0Var.f76809j = oTPublishersHeadlessSDK;
        }
        j0Var.f76810k = new j0.a() { // from class: v.x1
            @Override // v.j0.a
            public final void a(Map map2) {
                h2.I(this.f76980a, map2);
            }
        };
        this.f76778i = j0Var;
    }
}
