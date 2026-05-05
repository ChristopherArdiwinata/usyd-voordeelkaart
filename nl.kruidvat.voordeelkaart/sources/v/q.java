package v;

import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.Size;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowMetrics;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.view.InterfaceC1410q;
import androidx.view.ViewModelProvider;
import androidx.view.ViewModelStore;
import androidx.view.viewmodel.CreationExtras;
import com.adyen.threeds2.R;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTBannerHeightRatio;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import java.util.Objects;
import kotlin.Metadata;
import n.BannerData;
import x.a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001xB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\u00142\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u0004J\u0017\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010$\u001a\u00020\u00072\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J)\u0010(\u001a\u00020\u00072\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\b\u0010'\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\u00072\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-J!\u0010.\u001a\u00020\u00072\u0006\u0010+\u001a\u00020*2\b\u0010'\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b.\u0010/J\u001f\u00100\u001a\u00020\u00072\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b0\u0010%J)\u00101\u001a\u00020\u00072\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\b\u0010'\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b1\u0010)J\u0017\u00102\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b2\u00103J\u001f\u00104\u001a\u00020\u00072\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b4\u0010%J)\u00105\u001a\u00020\u00072\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\b\u0010'\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b5\u0010)J)\u00106\u001a\u00020\u00072\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\b\u0010'\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b6\u0010)J\u0017\u00107\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b7\u00103J\u0017\u00108\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b8\u00103J\u0017\u00109\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b9\u00103J\u0017\u0010:\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b:\u00103J\u000f\u0010;\u001a\u00020\u0007H\u0002¢\u0006\u0004\b;\u0010\u0004J\u0017\u0010<\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b<\u00103J\u000f\u0010=\u001a\u00020\u0007H\u0002¢\u0006\u0004\b=\u0010\u0004J\u000f\u0010>\u001a\u00020\u0007H\u0002¢\u0006\u0004\b>\u0010\u0004J\u001f\u0010A\u001a\u00020\u00072\u0006\u0010@\u001a\u00020?2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\bC\u0010\u001fJ\u000f\u0010D\u001a\u00020\u0007H\u0002¢\u0006\u0004\bD\u0010\u0004J\u0017\u0010F\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020EH\u0016¢\u0006\u0004\bF\u0010GJ\u0017\u0010H\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\bH\u00103J\u000f\u0010I\u001a\u00020\u0007H\u0002¢\u0006\u0004\bI\u0010\u0004J\u000f\u0010J\u001a\u00020\u0007H\u0002¢\u0006\u0004\bJ\u0010\u0004J\u0015\u0010M\u001a\u00020\u00072\u0006\u0010L\u001a\u00020K¢\u0006\u0004\bM\u0010NJ\u0017\u0010P\u001a\u00020\u00072\u0006\u0010O\u001a\u00020EH\u0002¢\u0006\u0004\bP\u0010GJ\u001b\u0010T\u001a\u00020\u0007*\u00020Q2\u0006\u0010S\u001a\u00020RH\u0002¢\u0006\u0004\bT\u0010UR\u001e\u0010W\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u001b\u0010^\u001a\u00020Y8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]R\u0018\u0010`\u001a\u0004\u0018\u00010_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010c\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010eR\u0018\u0010g\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0016\u0010j\u001a\u00020i8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bj\u0010kR\u0014\u0010m\u001a\u00020l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010p\u001a\u00020o8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bp\u0010qR\u001b\u0010w\u001a\u00020r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bs\u0010t\u001a\u0004\bu\u0010v¨\u0006y"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/fragment/OTBannerFragment;", "Lcom/google/android/material/bottomsheet/b;", "Lcom/onetrust/otpublishers/headless/UI/OTInteractionListener;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Ll30/j0;", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onDestroyView", "", "interactionType", "allSDKViewDismissed", "(Ljava/lang/String;)V", "Lcom/onetrust/otpublishers/headless/UI/DataModels/BannerData;", "bannerData", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTBannerUIProperty;", "otBannerUIProperty", "configureBannerAdditionalDescription", "(Lcom/onetrust/otpublishers/headless/UI/DataModels/BannerData;Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTBannerUIProperty;)V", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTGlobalUIProperty;", "otGlobalUIProperty", "configureBannerButtons", "(Lcom/onetrust/otpublishers/headless/UI/DataModels/BannerData;Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTBannerUIProperty;Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTGlobalUIProperty;)V", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/CloseButtonProperty;", "closeButtonProperty", "configureBannerCloseButton", "(Lcom/onetrust/otpublishers/headless/UI/UIProperty/CloseButtonProperty;)V", "configureBannerCloseButtonText", "(Lcom/onetrust/otpublishers/headless/UI/UIProperty/CloseButtonProperty;Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTGlobalUIProperty;)V", "configureBannerDescriptions", "configureBannerElements", "configureBannerLogo", "(Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTBannerUIProperty;)V", "configureBannerTitles", "configureButtons", "configureCookiesButtons", "configureLayouts", "configureSmallBannerCloseButton", "configureSmallBannerElements", "configureSmallBannerTitle", "initializeFragments", "initializeOnClicks", "initializeViewModel", "onAcceptCookiesClicked", "", "saveDefaultState", "onCloseBannerClicked", "(ZLjava/lang/String;)V", "onCloseButtonClicked", "onCookiesSettingClicked", "", "onInteraction", "(I)V", "onPrivacyClicked", "onRejectClicked", "onShowVendorsClicked", "Lcom/onetrust/otpublishers/headless/Internal/Event/EventListenerSetter;", "eventListenerSetter", "setEventListener", "(Lcom/onetrust/otpublishers/headless/Internal/Event/EventListenerSetter;)V", "orientation", "setupFullHeight", "Landroid/widget/ImageView;", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/LogoProperty;", "logoProperty", "showLogo", "(Landroid/widget/ImageView;Lcom/onetrust/otpublishers/headless/UI/UIProperty/LogoProperty;)V", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "behaviour", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "Lcom/onetrust/otpublishers/headless/databinding/FragmentOtBannerBinding;", "binding$delegate", "Lsy/b;", "getBinding", "()Lcom/onetrust/otpublishers/headless/databinding/FragmentOtBannerBinding;", "binding", "Landroid/widget/FrameLayout;", "bottomSheet", "Landroid/widget/FrameLayout;", "Lcom/google/android/material/bottomsheet/a;", "bottomSheetDialog", "Lcom/google/android/material/bottomsheet/a;", "Lcom/onetrust/otpublishers/headless/Internal/Event/EventListenerSetter;", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "otConfiguration", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTPCFragment;", "preferenceCenterFragment", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTPCFragment;", "Lcom/onetrust/otpublishers/headless/UI/Helper/UIUtils;", "uiUtils", "Lcom/onetrust/otpublishers/headless/UI/Helper/UIUtils;", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTVendorListFragment;", "vendorsListFragment", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTVendorListFragment;", "Lcom/onetrust/otpublishers/headless/UI/viewmodel/OTBannerViewModel;", "viewModel$delegate", "Ll30/m;", "getViewModel", "()Lcom/onetrust/otpublishers/headless/UI/viewmodel/OTBannerViewModel;", "viewModel", "Companion", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q extends com.google.android.material.bottomsheet.b implements m.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final sy.b f76902b = f.x.k(this, b.f76912b);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l30.m f76903c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e.a f76904d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public OTConfiguration f76905e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public h2 f76906f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public g0 f76907g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o.j f76908h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public BottomSheetBehavior<View> f76909i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public FrameLayout f76910j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.google.android.material.bottomsheet.a f76911k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ g40.l<Object>[] f76901m = {kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(q.class, "binding", "getBinding()Lcom/onetrust/otpublishers/headless/databinding/FragmentOtBannerBinding;", 0))};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f76900l = new a();

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/fragment/OTBannerFragment$Companion;", "", "<init>", "()V", "", "fragmentTag", "Lcom/onetrust/otpublishers/headless/Internal/Event/EventListenerSetter;", "eventListenerSetter", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "otConfiguration", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTBannerFragment;", "newInstance", "(Ljava/lang/String;Lcom/onetrust/otpublishers/headless/Internal/Event/EventListenerSetter;Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;)Lcom/onetrust/otpublishers/headless/UI/fragment/OTBannerFragment;", "", "INTERACTION_CLOSE_PC", "I", "INTERACTION_CLOSE_UCP_OPTIONS", "INTERACTION_CLOSE_UI", "INTERACTION_CLOSE_VL", "INTERACTION_REFRESH_PC", "TAG", "Ljava/lang/String;", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class b extends kotlin.jvm.internal.p implements z30.l<View, y.a> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f76912b = new b();

        public b() {
            super(1, y.a.class, "bind", "bind(Landroid/view/View;)Lcom/onetrust/otpublishers/headless/databinding/FragmentOtBannerBinding;", 0);
        }

        @Override // z30.l
        public y.a invoke(View view) {
            View p02 = view;
            kotlin.jvm.internal.s.i(p02, "p0");
            int i11 = ry.d.f66639y;
            TextView textView = (TextView) p02.findViewById(i11);
            if (textView != null) {
                i11 = ry.d.R;
                TextView textView2 = (TextView) p02.findViewById(i11);
                if (textView2 != null) {
                    i11 = ry.d.S;
                    TextView textView3 = (TextView) p02.findViewById(i11);
                    if (textView3 != null) {
                        i11 = ry.d.T;
                        TextView textView4 = (TextView) p02.findViewById(i11);
                        if (textView4 != null) {
                            i11 = ry.d.M;
                            TextView textView5 = (TextView) p02.findViewById(i11);
                            if (textView5 != null) {
                                i11 = ry.d.N;
                                TextView textView6 = (TextView) p02.findViewById(i11);
                                if (textView6 != null) {
                                    RelativeLayout relativeLayout = (RelativeLayout) p02;
                                    i11 = ry.d.X;
                                    ImageView imageView = (ImageView) p02.findViewById(i11);
                                    if (imageView != null) {
                                        i11 = ry.d.Y;
                                        TextView textView7 = (TextView) p02.findViewById(i11);
                                        if (textView7 != null) {
                                            i11 = ry.d.f66448a0;
                                            LinearLayout linearLayout = (LinearLayout) p02.findViewById(i11);
                                            if (linearLayout != null) {
                                                i11 = ry.d.f66496g0;
                                                Button button = (Button) p02.findViewById(i11);
                                                if (button != null) {
                                                    i11 = ry.d.f66560o0;
                                                    Button button2 = (Button) p02.findViewById(i11);
                                                    if (button2 != null) {
                                                        i11 = ry.d.f66600t0;
                                                        LinearLayout linearLayout2 = (LinearLayout) p02.findViewById(i11);
                                                        if (linearLayout2 != null) {
                                                            i11 = ry.d.B0;
                                                            ImageView imageView2 = (ImageView) p02.findViewById(i11);
                                                            if (imageView2 != null) {
                                                                i11 = ry.d.C0;
                                                                Button button3 = (Button) p02.findViewById(i11);
                                                                if (button3 != null) {
                                                                    i11 = ry.d.D0;
                                                                    TextView textView8 = (TextView) p02.findViewById(i11);
                                                                    if (textView8 != null) {
                                                                        i11 = ry.d.T0;
                                                                        TextView textView9 = (TextView) p02.findViewById(i11);
                                                                        if (textView9 != null) {
                                                                            i11 = ry.d.V0;
                                                                            TextView textView10 = (TextView) p02.findViewById(i11);
                                                                            if (textView10 != null) {
                                                                                i11 = ry.d.W0;
                                                                                Button button4 = (Button) p02.findViewById(i11);
                                                                                if (button4 != null) {
                                                                                    i11 = ry.d.X0;
                                                                                    ScrollView scrollView = (ScrollView) p02.findViewById(i11);
                                                                                    if (scrollView != null) {
                                                                                        i11 = ry.d.f66649z1;
                                                                                        LinearLayout linearLayout3 = (LinearLayout) p02.findViewById(i11);
                                                                                        if (linearLayout3 != null) {
                                                                                            i11 = ry.d.f66628w4;
                                                                                            TextView textView11 = (TextView) p02.findViewById(i11);
                                                                                            if (textView11 != null) {
                                                                                                i11 = ry.d.f66644y4;
                                                                                                ImageView imageView3 = (ImageView) p02.findViewById(i11);
                                                                                                if (imageView3 != null) {
                                                                                                    i11 = ry.d.f66652z4;
                                                                                                    TextView textView12 = (TextView) p02.findViewById(i11);
                                                                                                    if (textView12 != null) {
                                                                                                        i11 = ry.d.A4;
                                                                                                        RelativeLayout relativeLayout2 = (RelativeLayout) p02.findViewById(i11);
                                                                                                        if (relativeLayout2 != null) {
                                                                                                            return new y.a(relativeLayout, textView, textView2, textView3, textView4, textView5, textView6, relativeLayout, imageView, textView7, linearLayout, button, button2, linearLayout2, imageView2, button3, textView8, textView9, textView10, button4, scrollView, linearLayout3, textView11, imageView3, textView12, relativeLayout2);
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
                            }
                        }
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(p02.getResources().getResourceName(i11)));
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
    public static final class c extends kotlin.jvm.internal.u implements z30.a<Fragment> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Fragment f76913b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Fragment fragment) {
            super(0);
            this.f76913b = fragment;
        }

        @Override // z30.a
        public Fragment invoke() {
            return this.f76913b;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/g1;", "invoke", "()Landroidx/lifecycle/g1;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
    public static final class d extends kotlin.jvm.internal.u implements z30.a<androidx.view.g1> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ z30.a f76914b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(z30.a aVar) {
            super(0);
            this.f76914b = aVar;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final androidx.view.g1 invoke() {
            return (androidx.view.g1) this.f76914b.invoke();
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
    public static final class e extends kotlin.jvm.internal.u implements z30.a<ViewModelStore> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ l30.m f76915b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(l30.m mVar) {
            super(0);
            this.f76915b = mVar;
        }

        @Override // z30.a
        public ViewModelStore invoke() {
            ViewModelStore viewModelStore = androidx.fragment.app.u0.c(this.f76915b).getViewModelStore();
            kotlin.jvm.internal.s.h(viewModelStore, "owner.viewModelStore");
            return viewModelStore;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
    public static final class f extends kotlin.jvm.internal.u implements z30.a<CreationExtras> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ l30.m f76916b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(z30.a aVar, l30.m mVar) {
            super(0);
            this.f76916b = mVar;
        }

        @Override // z30.a
        public CreationExtras invoke() {
            androidx.view.g1 g1VarC = androidx.fragment.app.u0.c(this.f76916b);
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
            Application application = q.this.requireActivity().getApplication();
            kotlin.jvm.internal.s.h(application, "requireActivity().application");
            return new a.C1261a(application);
        }
    }

    public q() {
        g gVar = new g();
        l30.m mVarA = l30.n.a(l30.q.NONE, new d(new c(this)));
        this.f76903c = androidx.fragment.app.u0.b(this, kotlin.jvm.internal.o0.c(x.a.class), new e(mVarA), new f(null, mVarA), gVar);
        this.f76908h = new o.j();
    }

    public static final void B(final q this$0, DialogInterface dialogInterface) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        kotlin.jvm.internal.s.i(dialogInterface, "dialogInterface");
        this$0.f76911k = (com.google.android.material.bottomsheet.a) dialogInterface;
        if (w.b.i(this$0.getContext(), "OT_BANNERonCreateDialog")) {
            this$0.I(this$0.getResources().getConfiguration().orientation);
        }
        com.google.android.material.bottomsheet.a aVar = this$0.f76911k;
        this$0.f76910j = aVar != null ? (FrameLayout) aVar.findViewById(xr.g.f87944f) : null;
        com.google.android.material.bottomsheet.a aVar2 = this$0.f76911k;
        if (aVar2 != null) {
            aVar2.setCancelable(false);
        }
        com.google.android.material.bottomsheet.a aVar3 = this$0.f76911k;
        if (aVar3 != null) {
            aVar3.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: v.g
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface2, int i11, KeyEvent keyEvent) {
                    return q.G(this.f76716a, dialogInterface2, i11, keyEvent);
                }
            });
        }
    }

    public static final void C(q this$0, View view) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        this$0.F(true, OTConsentInteractionType.BANNER_CLOSE);
    }

    /* JADX WARN: Removed duplicated region for block: B:284:0x04f2  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0503  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x050f  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x054a A[PHI: r11
      0x054a: PHI (r11v33 java.lang.String) = (r11v32 java.lang.String), (r11v40 java.lang.String), (r11v41 java.lang.String) binds: [B:301:0x0514, B:319:0x053c, B:322:0x0548] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:393:0x0691  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x0694  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void D(v.q r23, n.BannerData r24) {
        /*
            Method dump skipped, instruction units count: 2076
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v.q.D(v.q, n.a):void");
    }

    public static final void E(q this$0, s.u otBannerUIProperty, View view) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        kotlin.jvm.internal.s.i(otBannerUIProperty, "$otBannerUIProperty");
        c.b.m(this$0.requireContext(), otBannerUIProperty.f66834l.f66794b);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean G(v.q r1, android.content.DialogInterface r2, int r3, android.view.KeyEvent r4) {
        /*
            java.lang.String r2 = "this$0"
            kotlin.jvm.internal.s.i(r1, r2)
            java.lang.String r2 = "event"
            kotlin.jvm.internal.s.i(r4, r2)
            r2 = 4
            r0 = 0
            if (r3 != r2) goto L55
            int r2 = r4.getAction()
            r3 = 1
            if (r2 != r3) goto L55
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r2 = r1.f76905e
            java.lang.String r4 = "Banner - Back"
            if (r2 == 0) goto L45
            kotlin.jvm.internal.s.f(r2)
            boolean r2 = r2.isBannerBackButtonDisabled()
            if (r2 == 0) goto L25
            goto L45
        L25:
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r2 = r1.f76905e
            kotlin.jvm.internal.s.f(r2)
            boolean r2 = r2.isBannerBackButtonDisMissUI()
            if (r2 == 0) goto L34
            r1.F(r0, r4)
            return r3
        L34:
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r2 = r1.f76905e
            kotlin.jvm.internal.s.f(r2)
            boolean r2 = r2.isBannerBackButtonCloseBanner()
            if (r2 == 0) goto L55
            java.lang.String r2 = "Banner - Close"
            r1.F(r3, r2)
            return r3
        L45:
            e.b r2 = new e.b
            r3 = 18
            r2.<init>(r3)
            r2.f24615d = r4
            o.j r3 = r1.f76908h
            e.a r1 = r1.f76904d
            r3.s(r2, r1)
        L55:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: v.q.G(v.q, android.content.DialogInterface, int, android.view.KeyEvent):boolean");
    }

    public static final void J(q this$0, View view) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        this$0.F(true, OTConsentInteractionType.BANNER_CLOSE);
    }

    public static final void L(q this$0, View view) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        this$0.F(true, OTConsentInteractionType.BANNER_CONTINUE_WITHOUT_ACCEPTING);
    }

    public static final void N(q this$0, View view) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        this$0.F(true, OTConsentInteractionType.BANNER_CONTINUE_WITHOUT_ACCEPTING);
    }

    public static final void O(q this$0, View view) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        this$0.H().v(OTConsentInteractionType.BANNER_ALLOW_ALL);
        this$0.f76908h.s(new e.b(3), this$0.f76904d);
        this$0.y(OTConsentInteractionType.BANNER_ALLOW_ALL);
    }

    public static final void P(q this$0, View view) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        this$0.M();
    }

    public static final void Q(q this$0, View view) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        this$0.M();
    }

    public static final void R(q this$0, View view) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        h2 h2Var = this$0.f76906f;
        h2 h2Var2 = null;
        if (h2Var == null) {
            kotlin.jvm.internal.s.y("vendorsListFragment");
            h2Var = null;
        }
        if (h2Var.isAdded() || this$0.getActivity() == null) {
            return;
        }
        h2 h2Var3 = this$0.f76906f;
        if (h2Var3 == null) {
            kotlin.jvm.internal.s.y("vendorsListFragment");
            h2Var3 = null;
        }
        h2Var3.setArguments(j7.c.b(l30.z.a("IS_FILTERED_VENDOR_LIST", Boolean.FALSE)));
        h2 h2Var4 = this$0.f76906f;
        if (h2Var4 == null) {
            kotlin.jvm.internal.s.y("vendorsListFragment");
        } else {
            h2Var2 = h2Var4;
        }
        h2Var2.show(this$0.requireActivity().getSupportFragmentManager(), OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
        this$0.f76908h.s(new e.b(12), this$0.f76904d);
    }

    public static final void S(q this$0, View view) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        this$0.H().v(OTConsentInteractionType.BANNER_REJECT_ALL);
        this$0.f76908h.s(new e.b(4), this$0.f76904d);
        this$0.y(OTConsentInteractionType.BANNER_REJECT_ALL);
    }

    public final void A(final s.u uVar) {
        y.a aVarX = x();
        aVarX.f88445l.setOnClickListener(new View.OnClickListener() { // from class: v.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                q.O(this.f76796a, view);
            }
        });
        aVarX.f88453t.setOnClickListener(new View.OnClickListener() { // from class: v.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                q.P(this.f76800a, view);
            }
        });
        aVarX.f88452s.setOnClickListener(new View.OnClickListener() { // from class: v.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                q.Q(this.f76820a, view);
            }
        });
        aVarX.f88455v.setOnClickListener(new View.OnClickListener() { // from class: v.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                q.R(this.f76842a, view);
            }
        });
        aVarX.f88446m.setOnClickListener(new View.OnClickListener() { // from class: v.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                q.S(this.f76847a, view);
            }
        });
        aVarX.f88451r.setOnClickListener(new View.OnClickListener() { // from class: v.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                q.E(this.f76852a, uVar, view);
            }
        });
        aVarX.f88456w.setOnClickListener(new View.OnClickListener() { // from class: v.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                q.C(this.f76859a, view);
            }
        });
        aVarX.f88448o.setOnClickListener(new View.OnClickListener() { // from class: v.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                q.J(this.f76864a, view);
            }
        });
        aVarX.f88450q.setOnClickListener(new View.OnClickListener() { // from class: v.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                q.L(this.f76708a, view);
            }
        });
        aVarX.f88449p.setOnClickListener(new View.OnClickListener() { // from class: v.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                q.N(this.f76712a, view);
            }
        });
    }

    public final void F(boolean z11, String str) {
        if (z11) {
            H().v(str);
        }
        this.f76908h.s(new e.b(2), this.f76904d);
        y(str);
    }

    public final x.a H() {
        return (x.a) this.f76903c.getValue();
    }

    public final void I(int i11) {
        int height;
        s.u uVar;
        com.google.android.material.bottomsheet.a aVar = this.f76911k;
        String str = null;
        FrameLayout frameLayout = aVar != null ? (FrameLayout) aVar.findViewById(ry.d.Y0) : null;
        this.f76910j = frameLayout;
        if (frameLayout != null) {
            this.f76909i = BottomSheetBehavior.q0(frameLayout);
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            kotlin.jvm.internal.s.h(layoutParams, "it.layoutParams");
            Context context = getContext();
            if (Build.VERSION.SDK_INT >= 30) {
                Objects.requireNonNull(context);
                WindowMetrics currentWindowMetrics = ((Activity) context).getWindowManager().getCurrentWindowMetrics();
                Insets insetsIgnoringVisibility = currentWindowMetrics.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.navigationBars() | WindowInsets.Type.displayCutout());
                int i12 = insetsIgnoringVisibility.right + insetsIgnoringVisibility.left;
                int i13 = insetsIgnoringVisibility.top + insetsIgnoringVisibility.bottom;
                Rect bounds = currentWindowMetrics.getBounds();
                height = new Size(bounds.width() - i12, bounds.height() - i13).getHeight();
            } else {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                Objects.requireNonNull(context);
                ((Activity) context).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
                height = displayMetrics.heightPixels;
            }
            layoutParams.height = height;
            BannerData bannerDataE = H().f85048e.e();
            if (bannerDataE != null && (uVar = bannerDataE.otBannerUIProperty) != null) {
                str = uVar.f66824b;
            }
            double d11 = 1.0d;
            if (str != null && str.length() != 0) {
                int iHashCode = str.hashCode();
                if (iHashCode != 288473524) {
                    if (iHashCode != 1945285198) {
                        if (iHashCode == 2002049644 && str.equals(OTBannerHeightRatio.ONE_HALF)) {
                            d11 = 0.5d;
                        }
                    } else if (str.equals(OTBannerHeightRatio.ONE_THIRD)) {
                        d11 = 0.33d;
                    }
                } else if (str.equals(OTBannerHeightRatio.TWO_THIRD)) {
                    d11 = 0.66d;
                }
            }
            if (2 != i11) {
                layoutParams.height = (int) (((double) height) * d11);
            }
            frameLayout.setLayoutParams(layoutParams);
            BottomSheetBehavior<View> bottomSheetBehavior = this.f76909i;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.U0(height);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x038b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void K() {
        /*
            Method dump skipped, instruction units count: 1145
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v.q.K():void");
    }

    public final void M() {
        g0 g0Var = this.f76907g;
        g0 g0Var2 = null;
        if (g0Var == null) {
            kotlin.jvm.internal.s.y("preferenceCenterFragment");
            g0Var = null;
        }
        if (g0Var.isAdded() || getActivity() == null) {
            return;
        }
        g0 g0Var3 = this.f76907g;
        if (g0Var3 == null) {
            kotlin.jvm.internal.s.y("preferenceCenterFragment");
        } else {
            g0Var2 = g0Var3;
        }
        g0Var2.show(requireActivity().getSupportFragmentManager(), OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
        OTUIDisplayReason oTUIDisplayReason = new OTUIDisplayReason(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED, OTUIDisplayReason.getResponseMessage(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED));
        e.b bVar = new e.b(5);
        bVar.f24617f = oTUIDisplayReason;
        this.f76908h.s(bVar, this.f76904d);
    }

    @Override // m.a
    public void m(int i11) {
        if (i11 == 1) {
            dismiss();
            return;
        }
        if (i11 == 2) {
            g0 g0VarZ = g0.z(OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG, this.f76904d, this.f76905e);
            kotlin.jvm.internal.s.h(g0VarZ, "newInstance(\n           …nfiguration\n            )");
            g0VarZ.L = this;
            g0VarZ.E = H().f85046c;
            this.f76907g = g0VarZ;
            return;
        }
        if (i11 != 3) {
            return;
        }
        h2 h2VarA = h2.f76769o.a(OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG, this.f76904d, this.f76905e);
        h2VarA.x(H().f85046c);
        h2VarA.f76776g = this;
        this.f76906f = h2VarA;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.s.i(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        OTLogger.a(3, "OTSDKBanner", "onConfigurationChanged:");
        if (this.f76911k == null && getActivity() != null) {
            OTLogger.a(3, "OTSDKBanner", "onConfigurationChanged: null instance found, recreating bottomSheetDialog");
            androidx.fragment.app.u activity = getActivity();
            kotlin.jvm.internal.s.f(activity);
            SharedPreferences sharedPreferences = activity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0);
            String str = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            String string = sharedPreferences.getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
            if (!c.b.n(string)) {
                str = string;
            }
            this.f76911k = str.equals(OTThemeConstants.OT_SDK_UI_THEME) ? new com.google.android.material.bottomsheet.a(requireActivity(), ry.g.f66701a) : new com.google.android.material.bottomsheet.a(requireActivity());
        }
        I(newConfig.orientation);
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setRetainInstance(true);
        Context context = getContext();
        if (w.b.i(context, OTFragmentTags.OT_BANNER_FRAGMENT_TAG)) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0);
            String str = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            String string = sharedPreferences.getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
            if (c.b.n(string)) {
                string = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            }
            if (!string.equals(OTThemeConstants.OT_SDK_UI_THEME)) {
                String string2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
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
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: v.h
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                q.B(this.f76766a, dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.s.i(inflater, "inflater");
        View viewC = this.f76908h.c(requireContext(), inflater, container, ry.e.f66656b);
        kotlin.jvm.internal.s.h(viewC, "uiUtils.getOTView(requir…ayout.fragment_ot_banner)");
        return viewC;
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f76904d = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.s.i(view, "view");
        super.onViewCreated(view, savedInstanceState);
        K();
        g0 g0VarZ = g0.z(OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG, this.f76904d, this.f76905e);
        kotlin.jvm.internal.s.h(g0VarZ, "newInstance(\n           …otConfiguration\n        )");
        g0VarZ.L = this;
        g0VarZ.E = H().f85046c;
        this.f76907g = g0VarZ;
        h2 h2VarA = h2.f76769o.a(OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG, this.f76904d, this.f76905e);
        h2VarA.f76776g = this;
        h2VarA.x(H().f85046c);
        this.f76906f = h2VarA;
    }

    public final y.a x() {
        return (y.a) this.f76902b.getValue(this, f76901m[0]);
    }

    public final void y(String str) {
        e.b bVar = new e.b(17);
        bVar.f24615d = str;
        this.f76908h.s(bVar, this.f76904d);
        dismiss();
    }

    public final void z(BannerData bannerData, s.u uVar, s.v vVar) {
        String str;
        String str2;
        String str3;
        String str4;
        s.u uVar2;
        s.f fVar;
        s.u uVar3;
        s.f fVar2;
        s.u uVar4;
        s.f fVar3;
        s.u uVar5;
        s.f fVar4;
        s.u uVar6;
        s.f fVar5;
        s.u uVar7;
        s.f fVar6;
        String str5;
        y.a aVarX = x();
        Button button = aVarX.f88445l;
        s.f fVar7 = uVar.f66831i;
        kotlin.jvm.internal.s.h(fVar7, "otBannerUIProperty.acceptAllButtonProperty");
        button.setText(bannerData.alertAllowCookiesText);
        kotlin.jvm.internal.s.h(button, "");
        button.setVisibility((!bannerData.showBannerAcceptButton || (str5 = bannerData.alertAllowCookiesText) == null || str5.length() == 0) ? 8 : 0);
        x.a aVarH = H();
        BannerData bannerDataE = aVarH.f85048e.e();
        String str6 = (bannerDataE == null || (uVar7 = bannerDataE.otBannerUIProperty) == null || (fVar6 = uVar7.f66831i) == null) ? null : fVar6.f66767b;
        boolean z11 = true;
        if (str6 == null || str6.length() == 0) {
            str6 = null;
        }
        if (str6 != null) {
            str = str6;
        } else {
            BannerData bannerDataE2 = aVarH.f85048e.e();
            if (bannerDataE2 != null) {
                str6 = bannerDataE2.buttonColor;
                str = str6;
            } else {
                str = null;
            }
        }
        x.a aVarH2 = H();
        BannerData bannerDataE3 = aVarH2.f85048e.e();
        String strC = (bannerDataE3 == null || (uVar6 = bannerDataE3.otBannerUIProperty) == null || (fVar5 = uVar6.f66831i) == null) ? null : fVar5.c();
        if (strC == null || strC.length() == 0) {
            strC = null;
        }
        if (strC != null) {
            str2 = strC;
        } else {
            BannerData bannerDataE4 = aVarH2.f85048e.e();
            if (bannerDataE4 != null) {
                strC = bannerDataE4.buttonTextColor;
                str2 = strC;
            } else {
                str2 = null;
            }
        }
        f.x.n(button, fVar7, str, str2, fVar7.f66769d, this.f76905e);
        Button button2 = aVarX.f88446m;
        s.f fVar8 = uVar.f66832j;
        kotlin.jvm.internal.s.h(fVar8, "otBannerUIProperty.rejectAllButtonProperty");
        kotlin.jvm.internal.s.h(button2, "");
        button2.setVisibility(bannerData.bannerShowRejectAllButton ? 0 : 8);
        button2.setText(bannerData.bannerRejectAllButtonText);
        x.a aVarH3 = H();
        BannerData bannerDataE5 = aVarH3.f85048e.e();
        String str7 = (bannerDataE5 == null || (uVar5 = bannerDataE5.otBannerUIProperty) == null || (fVar4 = uVar5.f66832j) == null) ? null : fVar4.f66767b;
        if (str7 == null || str7.length() == 0) {
            str7 = null;
        }
        if (str7 != null) {
            str3 = str7;
        } else {
            BannerData bannerDataE6 = aVarH3.f85048e.e();
            if (bannerDataE6 != null) {
                str7 = bannerDataE6.buttonColor;
                str3 = str7;
            } else {
                str3 = null;
            }
        }
        x.a aVarH4 = H();
        BannerData bannerDataE7 = aVarH4.f85048e.e();
        String strC2 = (bannerDataE7 == null || (uVar4 = bannerDataE7.otBannerUIProperty) == null || (fVar3 = uVar4.f66832j) == null) ? null : fVar3.c();
        if (strC2 == null || strC2.length() == 0) {
            strC2 = null;
        }
        if (strC2 != null) {
            str4 = strC2;
        } else {
            BannerData bannerDataE8 = aVarH4.f85048e.e();
            if (bannerDataE8 != null) {
                strC2 = bannerDataE8.buttonTextColor;
                str4 = strC2;
            } else {
                str4 = null;
            }
        }
        f.x.n(button2, fVar8, str3, str4, fVar8.f66769d, this.f76905e);
        y.a aVarX2 = x();
        s.f buttonProperty = uVar.f66833k;
        kotlin.jvm.internal.s.h(buttonProperty, "otBannerUIProperty.showPreferencesButtonProperty");
        Button button3 = aVarX2.f88453t;
        button3.setText(bannerData.alertMoreInfoText);
        kotlin.jvm.internal.s.h(button3, "");
        button3.setVisibility(bannerData.c(1) ? 0 : 8);
        x.a aVarH5 = H();
        BannerData bannerDataE9 = aVarH5.f85048e.e();
        String str8 = (bannerDataE9 == null || (uVar3 = bannerDataE9.otBannerUIProperty) == null || (fVar2 = uVar3.f66833k) == null) ? null : fVar2.f66767b;
        if (str8 == null || str8.length() == 0) {
            str8 = null;
        }
        if (str8 == null) {
            BannerData bannerDataE10 = aVarH5.f85048e.e();
            str8 = bannerDataE10 != null ? bannerDataE10.bannerMPButtonColor : null;
        }
        String strY = H().y();
        x.a aVarH6 = H();
        BannerData bannerDataE11 = aVarH6.f85048e.e();
        String str9 = (bannerDataE11 == null || (uVar2 = bannerDataE11.otBannerUIProperty) == null || (fVar = uVar2.f66833k) == null) ? null : fVar.f66769d;
        if (str9 != null && str9.length() != 0) {
            z11 = false;
        }
        if (z11) {
            str9 = null;
        }
        if (str9 == null) {
            BannerData bannerDataE12 = aVarH6.f85048e.e();
            str9 = bannerDataE12 != null ? bannerDataE12.bannerMPButtonTextColor : null;
        }
        f.x.n(button3, buttonProperty, str8, strY, str9, this.f76905e);
        TextView textView = aVarX2.f88452s;
        textView.setText(bannerData.alertMoreInfoText);
        kotlin.jvm.internal.s.h(textView, "");
        textView.setVisibility(bannerData.c(0) ? 0 : 8);
        String strY2 = H().y();
        OTConfiguration oTConfiguration = this.f76905e;
        kotlin.jvm.internal.s.i(textView, "<this>");
        kotlin.jvm.internal.s.i(buttonProperty, "buttonProperty");
        s.m mVar = buttonProperty.f66766a;
        kotlin.jvm.internal.s.h(mVar, "buttonProperty.fontProperty");
        u.d.d(textView, mVar, oTConfiguration);
        String str10 = mVar.f66789b;
        if (str10 != null && str10.length() != 0) {
            String str11 = mVar.f66789b;
            kotlin.jvm.internal.s.f(str11);
            textView.setTextSize(Float.parseFloat(str11));
        }
        if (strY2 != null && strY2.length() != 0) {
            textView.setTextColor(Color.parseColor(strY2));
        }
        u.d.f(textView, vVar);
    }
}
