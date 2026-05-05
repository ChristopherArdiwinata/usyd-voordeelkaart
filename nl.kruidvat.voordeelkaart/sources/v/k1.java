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
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.adyen.checkout.components.core.Address;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class k1 extends com.google.android.material.bottomsheet.b {
    public JSONObject C;
    public OTConfiguration D;
    public s.x E;
    public RelativeLayout F;
    public View H;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f76822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f76823c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f76824d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextView f76825e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public RecyclerView f76826f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.material.bottomsheet.a f76827g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageView f76828h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TextView f76829i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public t.a0 f76830j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public OTPublishersHeadlessSDK f76831k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public m.a f76832l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f76833m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f76834n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f76835o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public o.j f76837q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f76838r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public f.c0 f76839x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f76840y;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public e.a f76836p = new e.a();
    public List<n.e> A = new ArrayList();
    public List<n.b> B = new ArrayList();

    @NonNull
    public static String A(String str, String str2) {
        return c.b.n(str) ? str2 : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(DialogInterface dialogInterface) {
        this.f76827g = (com.google.android.material.bottomsheet.a) dialogInterface;
        this.f76837q.k(getActivity(), this.f76827g);
        this.f76827g.setCancelable(false);
        this.f76827g.setCanceledOnTouchOutside(false);
        this.f76827g.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: v.j1
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i11, KeyEvent keyEvent) {
                return this.f76818a.E(dialogInterface2, i11, keyEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C(View view) {
        dismiss();
        m.a aVar = this.f76832l;
        if (aVar != null) {
            aVar.m(6);
        }
    }

    public static void D(@NonNull s.c cVar, String str, @NonNull TextView textView) {
        if (!c.b.n(str)) {
            textView.setTextColor(Color.parseColor(str));
        }
        String str2 = cVar.f66728a.f66789b;
        if (c.b.n(str2)) {
            return;
        }
        textView.setTextSize(Float.parseFloat(str2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean E(DialogInterface dialogInterface, int i11, KeyEvent keyEvent) {
        if (i11 == 4 && keyEvent.getAction() == 1) {
            this.f76836p.a(new e.b(6));
            dismiss();
            m.a aVar = this.f76832l;
            if (aVar != null) {
                aVar.m(6);
            }
        }
        return true;
    }

    public final void a() {
        this.f76828h.setOnClickListener(new View.OnClickListener() { // from class: v.h1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f76768a.C(view);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f76837q.k(getActivity(), this.f76827g);
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
        Context applicationContext = getContext().getApplicationContext();
        if (applicationContext != null && this.f76831k == null) {
            this.f76831k = new OTPublishersHeadlessSDK(applicationContext);
        }
        this.f76837q = new o.j();
        try {
            this.C = this.f76831k.getPreferenceCenterData();
        } catch (JSONException e11) {
            OTLogger.a(6, "UCPPurposeDetails", "error while fetching PC Data " + e11);
        }
        if (getArguments() != null) {
            if (getArguments().getParcelableArrayList("CUSTOM_PREF_ARRAY") != null) {
                this.B = getArguments().getParcelableArrayList("CUSTOM_PREF_ARRAY");
            } else if (getArguments().getParcelableArrayList("TOPIC_PREF_ARRAY") != null) {
                this.A = getArguments().getParcelableArrayList("TOPIC_PREF_ARRAY");
            }
            this.f76833m = getArguments().getString("ITEM_LABEL");
            this.f76834n = getArguments().getString("ITEM_DESC");
            this.f76838r = getArguments().getInt("ITEM_POSITION");
            this.f76835o = getArguments().getString("TITLE_TEXT_COLOR");
            this.f76840y = getArguments().getBoolean("PURPOSE_TOGGLE_STATE");
        }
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
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: v.i1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f76798a.B(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = getContext();
        int i11 = ry.e.f66662h;
        if (new c.b().w(context)) {
            layoutInflater = layoutInflater.cloneInContext(new androidx.appcompat.view.c(context, ry.g.f66702b));
        }
        View viewInflate = layoutInflater.inflate(i11, viewGroup, false);
        try {
            this.E = new s.b0(context).b(o.j.b(context, this.D));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        this.f76822b = (TextView) viewInflate.findViewById(ry.d.K4);
        this.f76823c = (TextView) viewInflate.findViewById(ry.d.f66612u4);
        this.f76824d = (TextView) viewInflate.findViewById(ry.d.f66604t4);
        this.f76825e = (TextView) viewInflate.findViewById(ry.d.f66554n2);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(ry.d.M0);
        this.f76826f = recyclerView;
        recyclerView.setHasFixedSize(true);
        this.f76826f.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f76828h = (ImageView) viewInflate.findViewById(ry.d.I);
        this.f76829i = (TextView) viewInflate.findViewById(ry.d.O6);
        this.F = (RelativeLayout) viewInflate.findViewById(ry.d.f66610u2);
        this.H = viewInflate.findViewById(ry.d.H3);
        a();
        this.f76823c.setText(this.f76833m);
        this.f76824d.setText(this.f76834n);
        String strA = A(this.E.f66856a, this.C.optString("PcBackgroundColor"));
        s.x xVar = this.E;
        s.c cVar = xVar.f66875t;
        s.c cVar2 = xVar.f66867l;
        String strA2 = A(cVar.f66730c, this.f76835o);
        String strA3 = A(this.E.f66866k.f66730c, this.f76835o);
        String strA4 = A(cVar2.f66730c, this.f76835o);
        D(cVar, strA2, this.f76823c);
        D(cVar2, strA2, this.f76824d);
        D(cVar2, strA2, this.f76825e);
        this.f76822b.setTextColor(Color.parseColor(strA3));
        this.f76828h.setColorFilter(Color.parseColor(strA3));
        this.F.setBackgroundColor(Color.parseColor(strA));
        this.f76829i.setVisibility(this.E.f66864i ? 0 : 8);
        D(cVar2, strA4, this.f76829i);
        String str = this.E.f66857b;
        if (!c.b.n(str)) {
            this.H.setBackgroundColor(Color.parseColor(str));
        }
        if (this.B.size() > 0) {
            this.f76825e.setText(this.B.get(this.f76838r).f50163b);
            this.f76822b.setText(this.B.get(this.f76838r).f50163b);
            this.f76830j = new t.a0(this.B.get(this.f76838r).f50167f, "customPrefOptionType", this.B.get(this.f76838r).f50165d, this.f76839x, this.f76840y, strA2, this.E);
        } else if (this.A.size() > 0) {
            this.f76825e.setText(this.A.get(this.f76838r).f50191a);
            this.f76822b.setText(this.A.get(this.f76838r).f50191a);
            this.f76830j = new t.a0(this.A.get(this.f76838r).f50192b, "topicOptionType", Address.ADDRESS_NULL_PLACEHOLDER, this.f76839x, this.f76840y, strA2, this.E);
        }
        this.f76826f.setAdapter(this.f76830j);
        return viewInflate;
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f76832l = null;
    }
}
