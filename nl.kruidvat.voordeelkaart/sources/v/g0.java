package v;

import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.engine.GlideException;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class g0 extends com.google.android.material.bottomsheet.b implements View.OnClickListener, m.a, t.q {
    public Button A;
    public RelativeLayout B;
    public Context C;
    public RelativeLayout D;
    public OTPublishersHeadlessSDK E;
    public h2 F;
    public x0 H;
    public m.a L;
    public OTConfiguration N;
    public o.j Q;
    public TextView W1;
    public s.v X;
    public w.c X1;
    public View Y;
    public TextView Y1;
    public View Z;
    public TextView Z1;

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    public View f76717a2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f76718b;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    public View f76719b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f76720c;

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    public int f76721c2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f76722d;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public View f76723d1;

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    public boolean f76724d2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextView f76725e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f76727f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TextView f76728g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TextView f76729h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TextView f76730i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public TextView f76731j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public TextView f76732k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public RecyclerView f76733l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Button f76734m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Button f76735n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Button f76736o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public com.google.android.material.bottomsheet.a f76737p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ImageView f76738q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ImageView f76739r;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    public View f76740s1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ImageView f76741x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public View f76742x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public TextView f76743y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    public View f76744y1;
    public e.a M = new e.a();

    /* JADX INFO: renamed from: e2, reason: collision with root package name */
    public boolean f76726e2 = true;

    public class a implements ao.h<Drawable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ o.a f76745a;

        public a(g0 g0Var, o.a aVar) {
            this.f76745a = aVar;
        }

        @Override // ao.h
        public boolean a(GlideException glideException, Object obj, bo.h<Drawable> hVar, boolean z11) {
            OTLogger.a(3, "PreferenceCenter", "Logo shown for Preference Center failed for url " + this.f76745a.a());
            return false;
        }

        @Override // ao.h
        public boolean j(Drawable drawable, Object obj, bo.h<Drawable> hVar, jn.a aVar, boolean z11) {
            OTLogger.a(3, "PreferenceCenter", "Logo shown for Preference Center for url " + this.f76745a.a());
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(DialogInterface dialogInterface) {
        this.f76737p = (com.google.android.material.bottomsheet.a) dialogInterface;
        if (w.b.i(getActivity(), "OT_PConCreateDialog")) {
            this.Q.k(requireActivity(), this.f76737p);
        }
        this.f76737p.setCancelable(false);
        this.f76737p.setCanceledOnTouchOutside(false);
        this.f76737p.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: v.f0
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i11, KeyEvent keyEvent) {
                return this.f76713a.I(dialogInterface2, i11, keyEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean I(DialogInterface dialogInterface, int i11, KeyEvent keyEvent) {
        if (i11 != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        this.Q.s(new e.b(6), this.M);
        A(2, true);
        return true;
    }

    @NonNull
    public static g0 z(@NonNull String str, e.a aVar, OTConfiguration oTConfiguration) {
        g0 g0Var = new g0();
        Bundle bundle = new Bundle();
        bundle.putString(OTFragmentTags.FRAGMENT_TAG, str);
        g0Var.setArguments(bundle);
        g0Var.M = aVar;
        g0Var.N = oTConfiguration;
        return g0Var;
    }

    public void A(int i11, boolean z11) {
        dismiss();
        m.a aVar = this.L;
        if (aVar != null) {
            aVar.m(i11);
        } else if (z11) {
            C(OTConsentInteractionType.PC_CLOSE);
        }
    }

    public final void C(@NonNull String str) {
        e.b bVar = new e.b(17);
        bVar.f24615d = str;
        this.Q.s(bVar, this.M);
    }

    public final void D(o.a aVar) {
        this.f76740s1.setVisibility(aVar.f55399m);
    }

    public final void E(@NonNull o.a aVar, @NonNull Button button) {
        button.setText(aVar.a());
        button.setVisibility(aVar.f55399m);
        button.setTextColor(Color.parseColor(aVar.c()));
        if (!c.b.n(aVar.f66766a.f66789b)) {
            button.setTextSize(Float.parseFloat(aVar.f55401o));
        }
        this.Q.o(button, aVar.f66766a, this.N);
        o.j.h(this.C, button, aVar.f55402p, aVar.f66767b, aVar.f66769d);
    }

    public final void F(@NonNull o.a aVar, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull Button button) {
        imageView.setVisibility(aVar.f55399m);
        imageView.setContentDescription(aVar.a());
        textView.setVisibility(aVar.f55403q);
        imageView.getDrawable().setTint(Color.parseColor(aVar.c()));
        int i11 = 0;
        if (aVar.f55404r == 0) {
            button.setVisibility(0);
            button.setText(aVar.a());
            button.setTextColor(Color.parseColor(aVar.c()));
            if (!c.b.n(aVar.f66766a.f66789b)) {
                button.setTextSize(Float.parseFloat(aVar.f55401o));
            }
            this.Q.o(button, aVar.f66766a, this.N);
            o.j.h(this.C, button, aVar.f55402p, aVar.f66767b, aVar.f66769d);
        } else if (aVar.f55403q == 0) {
            textView.setText(aVar.a());
            textView.setTextColor(Color.parseColor(aVar.c()));
            s.v vVar = this.X;
            if (vVar == null || vVar.f66838a) {
                textView.setPaintFlags(textView.getPaintFlags() | 8);
            }
        }
        View view = this.f76742x1;
        if (aVar.f55403q == 8 && aVar.f55399m == 8 && aVar.f55404r == 8) {
            i11 = 8;
        }
        view.setVisibility(i11);
    }

    public final void G(o.a aVar, TextView textView) {
        this.Q.i(this.C, textView, aVar.a());
        textView.setVisibility(aVar.f55399m);
        textView.setTextColor(Color.parseColor(aVar.c()));
        o.j.q(textView, aVar.f55400n);
        if (!c.b.n(aVar.f55401o)) {
            textView.setTextSize(Float.parseFloat(aVar.f55401o));
        }
        this.Q.r(textView, aVar.f66766a, this.N);
    }

    public final void H(@NonNull w.c cVar, @NonNull TextView textView) {
        s.c cVar2;
        o.a aVar;
        if (textView.equals(this.f76728g)) {
            cVar.e(textView, cVar.f82099y, cVar.f82095u.f66868m.f66732e);
            textView.setText(cVar.A.f66732e);
            cVar.f(textView, cVar.A, cVar.f82084j, this.N);
            this.f76741x.setContentDescription(cVar.f82095u.G.a());
            return;
        }
        if (textView.equals(this.f76732k)) {
            cVar.e(textView, cVar.f82100z, cVar.f82095u.f66873r.f66732e);
            this.Q.i(this.C, textView, cVar.B.f66732e);
            cVar2 = cVar.B;
            aVar = cVar.f82076b;
        } else {
            if (textView.equals(this.f76729h)) {
                textView.setText(cVar.C.f66732e);
                cVar2 = cVar.C;
            } else if (textView.equals(this.f76731j)) {
                textView.setText(cVar.E.f66732e);
                cVar2 = cVar.E;
                aVar = cVar.f82084j;
            } else {
                if (!textView.equals(this.f76730i)) {
                    return;
                }
                textView.setText(cVar.D.f66732e);
                cVar2 = cVar.D;
            }
            aVar = cVar.f82098x;
        }
        cVar.f(textView, cVar2, aVar, this.N);
    }

    public final void J() {
        String str;
        o.a aVar = this.X1.f82083i;
        a aVar2 = new a(this, aVar);
        this.f76739r.setVisibility(aVar.f55399m);
        ImageView imageView = this.f76739r;
        String str2 = this.X1.f82095u.A.f66800c;
        if (str2 == null) {
            str2 = "";
        }
        imageView.setContentDescription(str2);
        if (aVar.f55399m == 0) {
            if (new i.d(this.C, "OTT_DEFAULT_USER").a().getBoolean("OTT_LOAD_OFFLINE_DATA", false)) {
                OTConfiguration oTConfiguration = this.N;
                if (oTConfiguration == null || oTConfiguration.getPcLogo() == null) {
                    return;
                } else {
                    str = "Loading offline logo for PC.";
                }
            } else {
                if (!new i.d(this.C, "OTT_DEFAULT_USER").a().getBoolean("OTT_OFFLINE_DATA_SET_FLAG", false) || new h.j().a(this.C)) {
                    com.bumptech.glide.b.v(this).s(aVar.a()).l().k(ry.c.f66444b).K0(aVar2).m0(10000).I0(this.f76739r);
                    return;
                }
                OTConfiguration oTConfiguration2 = this.N;
                if (oTConfiguration2 == null || oTConfiguration2.getPcLogo() == null) {
                    return;
                } else {
                    str = "Loading offline set logo for PC.";
                }
            }
            OTLogger.a(3, "PreferenceCenter", str);
            this.f76739r.setImageDrawable(this.N.getPcLogo());
        }
    }

    public final void K() {
        w.c cVar = this.X1;
        if (cVar.f82099y != null) {
            H(cVar, this.f76728g);
            w.c cVar2 = this.X1;
            if (cVar2.f82100z != null) {
                H(cVar2, this.f76732k);
            } else {
                this.f76732k.setVisibility(8);
            }
            H(this.X1, this.f76729h);
        } else {
            this.f76728g.setVisibility(8);
            this.f76729h.setVisibility(8);
            this.f76732k.setVisibility(8);
            this.f76741x.setVisibility(8);
            this.f76744y1.setVisibility(8);
        }
        if ("true".equals(this.X1.F)) {
            H(this.X1, this.f76731j);
            H(this.X1, this.f76730i);
        } else {
            this.f76731j.setVisibility(8);
            this.f76730i.setVisibility(8);
        }
    }

    public final void L() {
        String str = this.X1.f82094t;
        OTLogger.a(3, "OT_Automation", "setSectionDividerColor PC: " + str);
        w.b.c(this.Y, str);
        w.b.c(this.Z, str);
        w.b.c(this.f76717a2, str);
        w.b.c(this.f76719b2, str);
        w.b.c(this.f76723d1, str);
        w.b.c(this.f76740s1, str);
        w.b.c(this.f76744y1, str);
    }

    public final void M() {
        if (!this.f76724d2) {
            this.f76719b2.setVisibility(8);
        }
        if (this.Y1.getVisibility() == 8) {
            this.f76717a2.setVisibility(8);
        }
        if (!this.X1.J || !this.f76726e2) {
            this.f76719b2.setVisibility(8);
            if (!this.f76724d2) {
                this.Y1.setVisibility(8);
                this.f76717a2.setVisibility(8);
                this.f76723d1.setVisibility(8);
            }
        }
        if (this.X1.f82090p.length() > 0) {
            return;
        }
        this.Z1.setVisibility(8);
    }

    @Override // t.q
    public void a() {
        if (this.f76733l.getAdapter() != null) {
            t.k kVar = (t.k) this.f76733l.getAdapter();
            w.c cVar = kVar.f70165o;
            kVar.f70157g = cVar.f82090p;
            kVar.f70161k = cVar.f82095u;
            kVar.j();
        }
    }

    @Override // m.a
    public void m(int i11) {
        if (i11 == 1) {
            A(i11, false);
        }
        if (i11 == 3) {
            h2 h2VarA = h2.f76769o.a(OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG, this.M, this.N);
            this.F = h2VarA;
            h2VarA.x(this.E);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == ry.d.f66504h0) {
            this.E.saveConsent(OTConsentInteractionType.PC_ALLOW_ALL);
            this.Q.s(new e.b(8), this.M);
            C(OTConsentInteractionType.PC_ALLOW_ALL);
            A(1, false);
            return;
        }
        if (id2 == ry.d.f66520j0) {
            this.E.saveConsent(OTConsentInteractionType.PC_CONFIRM);
            this.Q.s(new e.b(10), this.M);
            C(OTConsentInteractionType.PC_CONFIRM);
            A(1, false);
            return;
        }
        if (id2 == ry.d.F0 || id2 == ry.d.H0 || id2 == ry.d.G0) {
            this.Q.s(new e.b(6), this.M);
            A(2, true);
            return;
        }
        if (id2 == ry.d.f66544m0) {
            this.E.saveConsent(OTConsentInteractionType.PC_REJECT_ALL);
            this.Q.s(new e.b(9), this.M);
            C(OTConsentInteractionType.PC_REJECT_ALL);
            A(1, false);
            return;
        }
        if (id2 == ry.d.I6) {
            if (this.F.isAdded() || getActivity() == null) {
                OTLogger.a(6, "PreferenceCenter", "Show Vendors: Fragment already added or getActivity() returned null");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("IS_FILTERED_VENDOR_LIST", false);
            this.F.setArguments(bundle);
            h2 h2Var = this.F;
            h2Var.f76776g = this;
            h2Var.show(requireActivity().getSupportFragmentManager(), OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
            this.Q.s(new e.b(12), this.M);
            return;
        }
        if (id2 == ry.d.U0) {
            c.b.m(this.C, this.X1.f82091q);
            return;
        }
        if (id2 == ry.d.H4) {
            Context context = this.C;
            ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("copiedText", this.f76729h.getText().toString()));
            Toast.makeText(context, "Data Copied to Clipboard", 0).show();
            return;
        }
        if (id2 == ry.d.H6) {
            if (this.H.isAdded() || getActivity() == null) {
                OTLogger.a(6, "PreferenceCenter", "renderSDKListFragment: Fragment already added or getActivity() returned null");
                return;
            }
            Bundle bundle2 = new Bundle();
            w.e eVar = new w.e();
            eVar.c(this.C, this.f76721c2, this.E);
            if (((ArrayList) eVar.a(f.x.i(eVar.f82115b))).isEmpty()) {
                this.f76726e2 = false;
            }
            bundle2.putString("OT_GROUP_ID_LIST", eVar.a(f.x.i(eVar.f82115b)).toString());
            bundle2.putString("sdkLevelOptOutShow", this.X1.G);
            o.a aVar = this.X1.f82097w;
            bundle2.putString("ALWAYS_ACTIVE_TEXT", aVar.a());
            bundle2.putString("ALWAYS_ACTIVE_TEXT_COLOR", aVar.c());
            this.H.setArguments(bundle2);
            this.H.show(requireActivity().getSupportFragmentManager(), OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.Q.k(getActivity(), this.f76737p);
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Context applicationContext;
        super.onCreate(bundle);
        setRetainInstance(true);
        if (w.b.i(getContext(), OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG) && (applicationContext = requireContext().getApplicationContext()) != null && this.E == null) {
            this.E = new OTPublishersHeadlessSDK(applicationContext);
        }
        androidx.fragment.app.u activity = getActivity();
        if (w.b.i(activity, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG)) {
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
    @NonNull
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: v.e0
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f76709a.B(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        RuntimeException runtimeException;
        i.f fVar;
        o.a aVar;
        this.C = getContext();
        h2 h2VarA = h2.f76769o.a(OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG, this.M, this.N);
        this.F = h2VarA;
        h2VarA.x(this.E);
        OTConfiguration oTConfiguration = this.N;
        kotlin.jvm.internal.s.i(OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG, "fragmentTag");
        Bundle bundleB = j7.c.b(l30.z.a(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG));
        x0 x0Var = new x0();
        x0Var.setArguments(bundleB);
        x0Var.f76968e = oTConfiguration;
        this.H = x0Var;
        kotlin.jvm.internal.s.i(this, "listener");
        x0Var.f76970g = this;
        x0 x0Var2 = this.H;
        OTPublishersHeadlessSDK otPublishersHeadlessSDK = this.E;
        x0Var2.getClass();
        kotlin.jvm.internal.s.i(otPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        x0Var2.f76967d = otPublishersHeadlessSDK;
        o.j jVar = new o.j();
        this.Q = jVar;
        View viewC = jVar.c(this.C, layoutInflater, viewGroup, ry.e.f66657c);
        RecyclerView recyclerView = (RecyclerView) viewC.findViewById(ry.d.J3);
        this.f76733l = recyclerView;
        recyclerView.setHasFixedSize(true);
        this.f76733l.setLayoutManager(new LinearLayoutManager(getActivity()));
        boolean z11 = false;
        this.f76733l.setNestedScrollingEnabled(false);
        this.B = (RelativeLayout) viewC.findViewById(ry.d.F3);
        this.D = (RelativeLayout) viewC.findViewById(ry.d.A1);
        this.f76720c = (TextView) viewC.findViewById(ry.d.f66586r2);
        this.f76722d = (TextView) viewC.findViewById(ry.d.I3);
        this.f76735n = (Button) viewC.findViewById(ry.d.f66520j0);
        this.f76718b = (TextView) viewC.findViewById(ry.d.f66562o2);
        this.f76738q = (ImageView) viewC.findViewById(ry.d.F0);
        this.f76743y = (TextView) viewC.findViewById(ry.d.H0);
        this.A = (Button) viewC.findViewById(ry.d.G0);
        this.Y1 = (TextView) viewC.findViewById(ry.d.N2);
        this.Z1 = (TextView) viewC.findViewById(ry.d.H6);
        this.f76717a2 = viewC.findViewById(ry.d.L2);
        this.f76719b2 = viewC.findViewById(ry.d.K2);
        this.f76725e = (TextView) viewC.findViewById(ry.d.I6);
        this.f76736o = (Button) viewC.findViewById(ry.d.f66544m0);
        this.f76734m = (Button) viewC.findViewById(ry.d.f66504h0);
        this.f76727f = (TextView) viewC.findViewById(ry.d.U0);
        this.f76739r = (ImageView) viewC.findViewById(ry.d.G3);
        this.f76741x = (ImageView) viewC.findViewById(ry.d.H4);
        this.Y = viewC.findViewById(ry.d.M2);
        this.f76744y1 = viewC.findViewById(ry.d.f66585r1);
        this.Z = viewC.findViewById(ry.d.F2);
        this.f76723d1 = viewC.findViewById(ry.d.I2);
        this.f76740s1 = viewC.findViewById(ry.d.J2);
        this.f76742x1 = viewC.findViewById(ry.d.H3);
        this.f76728g = (TextView) viewC.findViewById(ry.d.f66609u1);
        this.f76729h = (TextView) viewC.findViewById(ry.d.f66593s1);
        this.f76730i = (TextView) viewC.findViewById(ry.d.I4);
        this.f76731j = (TextView) viewC.findViewById(ry.d.J4);
        this.f76732k = (TextView) viewC.findViewById(ry.d.f66601t1);
        this.W1 = (TextView) viewC.findViewById(ry.d.O6);
        this.Q.m(this.D, this.C);
        this.f76734m.setOnClickListener(this);
        this.f76738q.setOnClickListener(this);
        this.f76743y.setOnClickListener(this);
        this.A.setOnClickListener(this);
        this.f76735n.setOnClickListener(this);
        this.f76736o.setOnClickListener(this);
        this.f76727f.setOnClickListener(this);
        this.f76725e.setOnClickListener(this);
        this.Z1.setOnClickListener(this);
        this.f76741x.setOnClickListener(this);
        this.X1 = new w.c();
        if (!w.b.i(this.C, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG)) {
            return viewC;
        }
        int iB = o.j.b(this.C, this.N);
        this.f76721c2 = iB;
        if (!this.X1.m(this.E, this.C, iB)) {
            dismiss();
        }
        this.X = this.X1.f82096v;
        try {
            new w.e().c(this.C, this.f76721c2, this.E);
            this.f76726e2 = !((ArrayList) r10.a(f.x.i(r10.f82115b))).isEmpty();
            Context context = this.C;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            String str = "";
            if (f.x.v(context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                try {
                    fVar = new i.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z11 = true;
                } catch (RuntimeException e11) {
                    runtimeException = e11;
                    OTLogger.a(6, "PreferenceCenter", "error while populating  PC fields" + runtimeException.getMessage());
                    return viewC;
                }
            } else {
                fVar = null;
            }
            if (z11) {
                sharedPreferences = fVar;
            }
            String string = sharedPreferences.getString("OT_TEMPLATE_TYPE", "");
            if (!c.b.n(string)) {
                str = string;
            }
            this.f76724d2 = "IAB2".equalsIgnoreCase(str);
            G(this.X1.f82075a, this.f76720c);
            ViewCompat.k0(this.f76720c, true);
            G(this.X1.f82076b, this.f76718b);
            G(this.X1.f82079e, this.f76727f);
            w.b.e(this.f76727f, this.X1.f82095u.D.a());
            TextView textView = this.f76727f;
            s.v vVar = this.X;
            if (vVar == null || vVar.f66838a) {
                textView.setPaintFlags(textView.getPaintFlags() | 8);
            }
            G(this.X1.f82080f, this.Y1);
            ViewCompat.k0(this.Y1, true);
            G(this.X1.f82081g, this.f76725e);
            G(this.X1.f82082h, this.Z1);
            String str2 = this.X1.f82093s;
            if (!c.b.n(str2)) {
                o.d.e(this.f76725e, str2);
                o.d.e(this.Z1, str2);
                o.j.p(this.f76741x, str2);
            }
            J();
            aVar = this.X1.f82084j;
            G(aVar, this.f76722d);
            ViewCompat.k0(this.f76722d, true);
            E(this.X1.f82085k, this.f76734m);
            E(this.X1.f82086l, this.f76736o);
            E(this.X1.f82087m, this.f76735n);
        } catch (RuntimeException e12) {
            e = e12;
        }
        try {
            this.f76733l.setAdapter(new t.k(this.C, this.X1, this.E, this.M, this, this.N));
            String str3 = this.X1.f82092r;
            this.B.setBackgroundColor(Color.parseColor(str3));
            this.f76733l.setBackgroundColor(Color.parseColor(str3));
            this.D.setBackgroundColor(Color.parseColor(str3));
            OTLogger.a(3, "OT_Automation", "BG color PC: " + str3);
            F(this.X1.f82088n, this.f76738q, this.f76743y, this.A);
            L();
            if (this.X1.I) {
                o.j.l(this.f76744y1, 10);
                o.j.l(this.Y, 10);
                o.j.l(this.Z, 10);
                o.j.l(this.f76723d1, 10);
            }
            D(aVar);
            K();
            this.X1.d(this.W1, this.N);
            M();
            return viewC;
        } catch (RuntimeException e13) {
            e = e13;
            runtimeException = e;
            OTLogger.a(6, "PreferenceCenter", "error while populating  PC fields" + runtimeException.getMessage());
            return viewC;
        }
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.M = null;
    }
}
