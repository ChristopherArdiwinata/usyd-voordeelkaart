package v;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class g1 extends com.google.android.material.bottomsheet.b implements View.OnClickListener, m.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RelativeLayout f76746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f76747c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f76748d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextView f76749e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f76750f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View f76751g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Button f76752h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public RecyclerView f76753i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.google.android.material.bottomsheet.a f76754j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ImageView f76755k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public TextView f76756l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Context f76757m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public OTPublishersHeadlessSDK f76758n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public JSONObject f76759o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public s.a0 f76760p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public s.x f76761q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public o.j f76762r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public f.c0 f76763x;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(DialogInterface dialogInterface) {
        this.f76754j = (com.google.android.material.bottomsheet.a) dialogInterface;
        this.f76762r.k(getActivity(), this.f76754j);
        this.f76754j.setCancelable(false);
        this.f76754j.setCanceledOnTouchOutside(false);
        this.f76754j.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: v.f1
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i11, KeyEvent keyEvent) {
                return this.f76714a.E(dialogInterface2, i11, keyEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean E(DialogInterface dialogInterface, int i11, KeyEvent keyEvent) {
        if (i11 == 4 && keyEvent.getAction() == 1) {
            dismiss();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F(View view) {
        dismiss();
    }

    @NonNull
    public final String A(String str, String str2) {
        return (str == null || c.b.n(str)) ? this.f76759o.optString(str2) : str;
    }

    public final void C(@NonNull View view) {
        RecyclerView recyclerView = (RecyclerView) view.findViewById(ry.d.J0);
        this.f76753i = recyclerView;
        recyclerView.setHasFixedSize(true);
        this.f76753i.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f76749e = (TextView) view.findViewById(ry.d.K4);
        this.f76752h = (Button) view.findViewById(ry.d.f66568p0);
        this.f76748d = (TextView) view.findViewById(ry.d.N0);
        this.f76747c = (TextView) view.findViewById(ry.d.I0);
        this.f76755k = (ImageView) view.findViewById(ry.d.E0);
        this.f76750f = view.findViewById(ry.d.X1);
        this.f76751g = view.findViewById(ry.d.H3);
        this.f76755k.setOnClickListener(new View.OnClickListener() { // from class: v.d1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f76706a.F(view2);
            }
        });
        this.f76756l = (TextView) view.findViewById(ry.d.O6);
        this.f76746b = (RelativeLayout) view.findViewById(ry.d.f66462b6);
    }

    public final void D(@NonNull s.c cVar, @NonNull TextView textView) {
        textView.setTextColor(Color.parseColor(A(cVar.f66730c, "PcTextColor")));
        if (c.b.n(cVar.f66728a.f66789b)) {
            return;
        }
        textView.setTextSize(Float.parseFloat(cVar.f66728a.f66789b));
    }

    @Override // m.a
    public void m(int i11) {
        if (i11 == 1) {
            dismiss();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == ry.d.f66568p0) {
            this.f76758n.saveConsent(OTConsentInteractionType.UC_PC_CONFIRM);
            dismiss();
        } else if (id2 == ry.d.E0) {
            dismiss();
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f76762r.k(getActivity(), this.f76754j);
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
        Context applicationContext = getContext().getApplicationContext();
        if (applicationContext != null && this.f76758n == null) {
            this.f76758n = new OTPublishersHeadlessSDK(applicationContext);
        }
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f76758n;
        if (oTPublishersHeadlessSDK != null) {
            this.f76763x = oTPublishersHeadlessSDK.getUcpHandler();
        }
        this.f76762r = new o.j();
        androidx.fragment.app.u activity = getActivity();
        if (w.b.i(activity, OTFragmentTags.OT_UC_PURPOSES_FRAGMENT_TAG)) {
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
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: v.e1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f76710a.B(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = getContext();
        this.f76757m = context;
        int i11 = ry.e.f66661g;
        if (new c.b().w(context)) {
            layoutInflater = layoutInflater.cloneInContext(new androidx.appcompat.view.c(context, ry.g.f66702b));
        }
        View viewInflate = layoutInflater.inflate(i11, viewGroup, false);
        int iB = o.j.b(this.f76757m, null);
        C(viewInflate);
        this.f76752h.setOnClickListener(this);
        this.f76755k.setOnClickListener(this);
        Context context2 = this.f76757m;
        try {
            this.f76759o = this.f76758n.getPreferenceCenterData();
        } catch (JSONException e11) {
            OTLogger.a(6, "OTUCPurposesFragment", "Error in PC data initialization. Error msg = " + e11.getMessage());
        }
        try {
            s.b0 b0Var = new s.b0(context2);
            this.f76760p = b0Var.c(this.f76763x, iB);
            this.f76761q = b0Var.b(iB);
        } catch (JSONException e12) {
            OTLogger.a(6, "OTUCPurposesFragment", "Error in ui property object, error message = " + e12.getMessage());
        }
        s.a0 a0Var = this.f76760p;
        if (a0Var != null && this.f76761q != null) {
            this.f76749e.setText(a0Var.f66715c);
            this.f76746b.setBackgroundColor(Color.parseColor(A(this.f76761q.f66856a, "PcBackgroundColor")));
            s.c cVar = this.f76760p.f66717e;
            s.c cVar2 = this.f76761q.f66866k;
            this.f76749e.setTextColor(Color.parseColor(A(cVar2.f66730c, "PcTextColor")));
            D(cVar2, this.f76748d);
            this.f76748d.setVisibility(cVar.a() ? 0 : 8);
            this.f76762r.i(this.f76757m, this.f76748d, cVar.f66732e);
            s.c cVar3 = this.f76760p.f66718f;
            s.c cVar4 = this.f76761q.f66867l;
            D(cVar4, this.f76747c);
            this.f76747c.setVisibility(cVar3.a() ? 0 : 8);
            this.f76762r.i(this.f76757m, this.f76747c, cVar3.f66732e);
            this.f76756l.setVisibility(this.f76760p.f66716d ? 0 : 8);
            D(cVar4, this.f76756l);
            this.f76756l.setText(requireContext().getString(ry.f.f66683c));
            if (this.f76760p.f66720h.size() == 0) {
                this.f76750f.setVisibility(8);
            }
            String str = this.f76761q.f66857b;
            if (!c.b.n(str)) {
                this.f76750f.setBackgroundColor(Color.parseColor(str));
                this.f76751g.setBackgroundColor(Color.parseColor(str));
            }
            this.f76753i.setAdapter(new t.u(this.f76757m, this.f76760p, this.f76761q, this.f76759o.optString("PcTextColor"), this, this.f76763x, null));
            s.f fVar = this.f76760p.f66719g;
            s.f fVar2 = this.f76761q.f66880y;
            Button button = this.f76752h;
            button.setText(fVar2.a());
            s.m mVar = fVar2.f66766a;
            if (!c.b.n(mVar.f66789b)) {
                button.setTextSize(Float.parseFloat(mVar.f66789b));
            }
            button.setTextColor(Color.parseColor(!c.b.n(fVar2.c()) ? fVar2.c() : this.f76759o.optString("PcButtonTextColor")));
            o.j.h(this.f76757m, button, fVar2, !c.b.n(fVar2.f66767b) ? fVar2.f66767b : this.f76759o.optString("PcButtonColor"), fVar2.f66769d);
            this.f76752h.setText(fVar.a());
            String strA = this.f76761q.f66881z.f66783e;
            if (c.b.n(strA)) {
                strA = A(this.f76761q.f66867l.f66730c, "PcTextColor");
            }
            this.f76755k.setColorFilter(Color.parseColor(strA));
        }
        return viewInflate;
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }
}
