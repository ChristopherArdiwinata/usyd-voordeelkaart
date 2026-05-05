package r;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import java.util.Map;
import r.a;
import r.c0;
import r.n;
import r.r;

/* JADX INFO: loaded from: classes.dex */
public class i extends com.google.android.material.bottomsheet.b implements n.a, a.InterfaceC0995a, c0.a, r.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BottomSheetBehavior<View> f64109b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public FrameLayout f64110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.material.bottomsheet.a f64111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Context f64112e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public OTPublishersHeadlessSDK f64113f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public e.a f64114g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f64115h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public o.j f64116i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f64117j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Fragment f64118k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public OTConfiguration f64119l;

    @NonNull
    public static i B(@NonNull String str, @NonNull e.a aVar, int i11, OTConfiguration oTConfiguration) {
        i iVar = new i();
        Bundle bundle = new Bundle();
        bundle.putString(OTFragmentTags.FRAGMENT_TAG, str);
        iVar.setArguments(bundle);
        iVar.f64114g = aVar;
        iVar.f64115h = i11;
        iVar.f64119l = oTConfiguration;
        return iVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C(DialogInterface dialogInterface) {
        com.google.android.material.bottomsheet.a aVar = (com.google.android.material.bottomsheet.a) dialogInterface;
        this.f64111d = aVar;
        D(aVar);
        FrameLayout frameLayout = (FrameLayout) this.f64111d.findViewById(xr.g.f87944f);
        this.f64110c = frameLayout;
        if (frameLayout != null) {
            this.f64109b = BottomSheetBehavior.q0(frameLayout);
        }
        this.f64111d.setCancelable(false);
        this.f64111d.setCanceledOnTouchOutside(false);
        this.f64109b.Y0(true);
        this.f64109b.R0(false);
        this.f64109b.U0(A());
        this.f64111d.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: r.h
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i11, KeyEvent keyEvent) {
                return this.f64108a.G(dialogInterface2, i11, keyEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E(String str, int i11) {
        OTLogger.a(4, "OneTrust", "Saving Consent on BG thread");
        this.f64113f.saveConsent(str);
        this.f64116i.s(new e.b(i11), this.f64114g);
        e.b bVar = new e.b(17);
        bVar.f24615d = str;
        this.f64116i.s(bVar, this.f64114g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean G(DialogInterface dialogInterface, int i11, KeyEvent keyEvent) {
        if (i11 != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        H();
        return false;
    }

    public final int A() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (getActivity() != null) {
            getActivity().getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        } else {
            OTLogger.a(6, "OneTrust", "TV: getActivity() returned null");
        }
        return displayMetrics.heightPixels;
    }

    public final void D(com.google.android.material.bottomsheet.a aVar) {
        if (getActivity() != null && aVar == null) {
            OTLogger.a(3, "OTTV", "setupFullHeight: null instance found, recreating bottomSheetDialog");
            aVar = new com.google.android.material.bottomsheet.a(getActivity());
        }
        FrameLayout frameLayout = (FrameLayout) aVar.findViewById(ry.d.Y0);
        this.f64110c = frameLayout;
        if (frameLayout != null) {
            this.f64109b = BottomSheetBehavior.q0(frameLayout);
            ViewGroup.LayoutParams layoutParams = this.f64110c.getLayoutParams();
            int iA = A();
            if (layoutParams != null) {
                layoutParams.height = iA;
            }
            this.f64110c.setLayoutParams(layoutParams);
            this.f64109b.Z0(3);
        }
    }

    public final void F(Map<String, String> map, boolean z11, boolean z12) {
        this.f64116i.s(new e.b(12), this.f64114g);
        e.a aVar = this.f64114g;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f64113f;
        OTConfiguration oTConfiguration = this.f64119l;
        c0 c0Var = new c0();
        Bundle bundle = new Bundle();
        bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
        c0Var.setArguments(bundle);
        c0Var.f64051d = aVar;
        c0Var.f64050c = this;
        c0Var.f64049b = oTPublishersHeadlessSDK;
        c0Var.f64063o = oTPublishersHeadlessSDK.getOtVendorUtils();
        c0Var.f64062n = z11;
        c0Var.f64061m = map;
        c0Var.Z = OTVendorListMode.IAB;
        c0Var.f64067s1 = oTConfiguration;
        if (z12) {
            c0Var.Z = "google";
        }
        getChildFragmentManager().q().o(ry.d.f66629w5, c0Var).g(OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG).h();
    }

    public final void H() {
        String str;
        int i11 = this.f64117j;
        String str2 = OTConsentInteractionType.PC_CLOSE;
        if (i11 == 0) {
            this.f64116i.s(new e.b(2), this.f64114g);
            str = OTConsentInteractionType.BANNER_CLOSE;
        } else {
            str = OTConsentInteractionType.PC_CLOSE;
        }
        if (this.f64117j == 1) {
            this.f64116i.s(new e.b(6), this.f64114g);
            this.f64117j = 0;
        } else {
            str2 = str;
        }
        if (this.f64117j == 3) {
            this.f64116i.s(new e.b(13), this.f64114g);
            this.f64117j = 0;
        }
        int i12 = this.f64117j;
        if (i12 == 4 || 5 == i12) {
            this.f64116i.s(new e.b(13), this.f64114g);
            this.f64117j = 1;
        }
        if (this.f64117j == 6) {
            this.f64116i.s(new e.b(26), this.f64114g);
            this.f64117j = 1;
        }
        if (!str2.equals(OTConsentInteractionType.BANNER_CLOSE)) {
            getChildFragmentManager().b1();
        }
        if (getChildFragmentManager().s0() > 1 || str2.equals(OTConsentInteractionType.BANNER_CLOSE)) {
            return;
        }
        e.b bVar = new e.b(17);
        bVar.f24615d = str2;
        this.f64116i.s(bVar, this.f64114g);
        dismiss();
    }

    public final void I(int i11) {
        Fragment fragment = this.f64118k;
        if (fragment == null || fragment.getArguments() == null) {
            return;
        }
        this.f64118k.getArguments().putInt("OT_TV_FOCUSED_BTN", i11);
    }

    public final void J(@NonNull final String str, final int i11) {
        new Thread(new Runnable() { // from class: r.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f64104a.E(str, i11);
            }
        }).start();
        dismiss();
    }

    public final void K() {
        this.f64117j = 1;
        e.a aVar = this.f64114g;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f64113f;
        OTConfiguration oTConfiguration = this.f64119l;
        n nVar = new n();
        Bundle bundle = new Bundle();
        bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
        nVar.setArguments(bundle);
        nVar.f64147d = aVar;
        nVar.f64146c = this;
        nVar.f64145b = oTPublishersHeadlessSDK;
        nVar.f64161r = oTConfiguration;
        getChildFragmentManager().q().o(ry.d.f66629w5, nVar).g(OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG).h();
    }

    public void m(int i11) {
        if (i11 == 14) {
            J(OTConsentInteractionType.PC_CONFIRM, 10);
        }
        if (i11 == 11) {
            J(OTConsentInteractionType.BANNER_ALLOW_ALL, 3);
        }
        if (i11 == 12) {
            J(OTConsentInteractionType.BANNER_REJECT_ALL, 4);
        }
        if (i11 == 21) {
            J(OTConsentInteractionType.PC_ALLOW_ALL, 8);
        }
        if (i11 == 22) {
            J(OTConsentInteractionType.PC_REJECT_ALL, 9);
        }
        if (i11 == 13) {
            J(OTConsentInteractionType.BANNER_CLOSE, 2);
        }
        if (i11 == 16) {
            J(OTConsentInteractionType.BANNER_CONTINUE_WITHOUT_ACCEPTING, 2);
        }
        if (i11 == 15) {
            this.f64117j = 3;
            I(2);
            F(null, false, false);
        }
        if (i11 == 17) {
            this.f64117j = 5;
            F(null, false, false);
        }
        if (i11 == 18) {
            this.f64117j = 4;
            F(null, false, true);
        }
        if (i11 == 32) {
            J(OTConsentInteractionType.VENDOR_LIST_REJECT_ALL, 20);
        }
        if (i11 == 31) {
            J(OTConsentInteractionType.VENDOR_LIST_ALLOW_ALL, 19);
        }
        if (i11 == 33) {
            J(OTConsentInteractionType.VENDOR_LIST_CONFIRM, 14);
        }
        if (i11 == 23) {
            H();
        }
        if (i11 == 42) {
            J(OTConsentInteractionType.SDK_LIST_REJECT_ALL, 22);
        }
        if (i11 == 41) {
            J(OTConsentInteractionType.SDK_LIST_ALLOW_ALL, 21);
        }
        if (i11 == 43) {
            J(OTConsentInteractionType.SDK_LIST_CONFIRM, 23);
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        D(this.f64111d);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00dc  */
    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate(android.os.Bundle r9) {
        /*
            Method dump skipped, instruction units count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r.i.onCreate(android.os.Bundle):void");
    }

    @Override // com.google.android.material.bottomsheet.b, androidx.appcompat.app.o, androidx.fragment.app.o
    @NonNull
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: r.g
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f64107a.C(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = this.f64112e;
        int i11 = ry.e.f66670p;
        return new c.b().w(context) ? layoutInflater.cloneInContext(new androidx.appcompat.view.c(context, ry.g.f66702b)).inflate(i11, viewGroup, false) : layoutInflater.inflate(i11, viewGroup, false);
    }
}
