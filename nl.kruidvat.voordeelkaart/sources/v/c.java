package v;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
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
import com.bumptech.glide.load.engine.GlideException;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTConsentUICallback;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public class c extends com.google.android.material.bottomsheet.b implements View.OnClickListener, m.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f76624b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f76625c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f76626d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Button f76627e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Button f76628f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ImageView f76629g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.android.material.bottomsheet.a f76630h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public RelativeLayout f76631i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public TextView f76632j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public o.j f76633k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public OTConfiguration f76634l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public OTPublishersHeadlessSDK f76635m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public s.s f76636n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public OTConsentUICallback f76637o;

    public class a implements ao.h<Drawable> {
        public a() {
        }

        @Override // ao.h
        public boolean a(GlideException glideException, Object obj, bo.h<Drawable> hVar, boolean z11) {
            OTLogger.a(3, "OTAgeGateFragment", "Logo shown for Age Gate Prompt failed for url " + c.this.f76636n.f66812c);
            return false;
        }

        @Override // ao.h
        public boolean j(Drawable drawable, Object obj, bo.h<Drawable> hVar, jn.a aVar, boolean z11) {
            OTLogger.a(3, "OTAgeGateFragment", "Logo shown for Age Gate Prompt for url " + c.this.f76636n.f66812c);
            return false;
        }
    }

    public static /* synthetic */ boolean C(DialogInterface dialogInterface, int i11, KeyEvent keyEvent) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y(DialogInterface dialogInterface) {
        this.f76630h = (com.google.android.material.bottomsheet.a) dialogInterface;
        this.f76633k.k(getActivity(), this.f76630h);
        this.f76630h.setCancelable(false);
        this.f76630h.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: v.b
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i11, KeyEvent keyEvent) {
                return c.C(dialogInterface2, i11, keyEvent);
            }
        });
    }

    public final void A(@NonNull TextView textView, @NonNull s.c cVar, String str) {
        s.m mVar = cVar.f66728a;
        textView.setText(cVar.f66732e);
        this.f76633k.r(textView, cVar.f66728a, this.f76634l);
        if (!c.b.n(mVar.f66789b)) {
            textView.setTextSize(Float.parseFloat(mVar.f66789b));
        }
        if (!c.b.n(cVar.f66729b)) {
            o.j.q(textView, Integer.parseInt(cVar.f66729b));
        }
        textView.setTextColor(!c.b.n(str) ? Color.parseColor(str) : b7.a.d(this.f76624b, ry.a.f66430a));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void B(@androidx.annotation.NonNull f.b r4, @androidx.annotation.NonNull java.lang.String r5) {
        /*
            r3 = this;
            java.lang.String r0 = "OPT_IN"
            boolean r0 = r5.equals(r0)
            r1 = -1
            java.lang.String r2 = "OT_AGE_GATE_USER_CONSENT_STATUS"
            if (r0 == 0) goto L1e
            i.d r5 = r4.f26752a
            android.content.SharedPreferences r5 = r5.a()
            android.content.SharedPreferences$Editor r5 = r5.edit()
            r0 = 1
        L16:
            android.content.SharedPreferences$Editor r5 = r5.putInt(r2, r0)
            r5.apply()
            goto L43
        L1e:
            java.lang.String r0 = "OPT_OUT"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L32
            i.d r5 = r4.f26752a
            android.content.SharedPreferences r5 = r5.a()
            android.content.SharedPreferences$Editor r5 = r5.edit()
            r0 = 0
            goto L16
        L32:
            i.d r5 = r4.f26752a
            android.content.SharedPreferences r5 = r5.a()
            android.content.SharedPreferences$Editor r5 = r5.edit()
            android.content.SharedPreferences$Editor r5 = r5.putInt(r2, r1)
            r5.apply()
        L43:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r0 = "Saving Age Gate Consent :"
            r5.append(r0)
            i.d r4 = r4.f26752a
            android.content.SharedPreferences r4 = r4.a()
            int r4 = r4.getInt(r2, r1)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            java.lang.String r5 = "AgeGateConsentHandler"
            r0 = 3
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r0, r5, r4)
            r3.dismiss()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Age-Gate Consent Status: "
            r4.append(r5)
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r5 = r3.f76635m
            int r5 = r5.getAgeGatePromptValue()
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.String r5 = "OTAgeGateFragment"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r0, r5, r4)
            com.onetrust.otpublishers.headless.Public.OTConsentUICallback r4 = r3.f76637o
            if (r4 == 0) goto L8a
            r4.onCompletion()
        L8a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: v.c.B(f.b, java.lang.String):void");
    }

    public final void a() {
        RelativeLayout relativeLayout;
        int iD;
        s.s sVar = this.f76636n;
        if (sVar != null) {
            if (c.b.n(sVar.f66813d)) {
                relativeLayout = this.f76631i;
                iD = b7.a.d(this.f76624b, ry.a.f66435f);
            } else {
                relativeLayout = this.f76631i;
                iD = Color.parseColor(this.f76636n.f66813d);
            }
            relativeLayout.setBackgroundColor(iD);
            int iD2 = b7.a.d(this.f76624b, ry.a.f66433d);
            int iD3 = b7.a.d(this.f76624b, ry.a.f66435f);
            s.c cVar = this.f76636n.f66814e;
            A(this.f76625c, cVar, !c.b.n(cVar.f66730c) ? cVar.f66730c : "");
            s.c cVar2 = this.f76636n.f66815f;
            A(this.f76626d, cVar2, c.b.n(cVar2.f66730c) ? "" : cVar2.f66730c);
            z(this.f76627e, this.f76636n.f66816g, iD2, iD3);
            z(this.f76628f, this.f76636n.f66817h, iD2, iD3);
            a aVar = new a();
            s.s sVar2 = this.f76636n;
            if (!sVar2.f66811b) {
                this.f76629g.getLayoutParams().height = 20;
            } else if (c.b.n(sVar2.f66812c)) {
                this.f76629g.setImageResource(ry.c.f66443a);
            } else {
                com.bumptech.glide.b.v(this).s(this.f76636n.f66812c).l().K0(aVar).k(ry.c.f66443a).m0(10000).I0(this.f76629g);
            }
        }
    }

    @Override // m.a
    public void m(int i11) {
        dismiss();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str;
        int id2 = view.getId();
        f.b bVar = new f.b(this.f76624b);
        if (id2 == ry.d.f66480e0) {
            str = "OPT_IN";
        } else if (id2 != ry.d.f66536l0) {
            return;
        } else {
            str = "OPT_OUT";
        }
        B(bVar, str);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f76633k.k(getActivity(), this.f76630h);
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
        this.f76635m = new OTPublishersHeadlessSDK(getContext().getApplicationContext());
        androidx.fragment.app.u activity = getActivity();
        if (w.b.i(activity, OTFragmentTags.OT_AGE_GATE_FRAGMENT_TAG)) {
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
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: v.a
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f76615a.y(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f76624b = getContext();
        w.c cVar = new w.c();
        if (!cVar.m(this.f76635m, this.f76624b, o.j.b(this.f76624b, this.f76634l))) {
            dismiss();
            return null;
        }
        o.j jVar = new o.j();
        this.f76633k = jVar;
        View viewC = jVar.c(this.f76624b, layoutInflater, viewGroup, ry.e.f66655a);
        this.f76627e = (Button) viewC.findViewById(ry.d.f66480e0);
        this.f76628f = (Button) viewC.findViewById(ry.d.f66536l0);
        this.f76631i = (RelativeLayout) viewC.findViewById(ry.d.f66623w);
        this.f76625c = (TextView) viewC.findViewById(ry.d.f66631x);
        this.f76626d = (TextView) viewC.findViewById(ry.d.f66607u);
        this.f76629g = (ImageView) viewC.findViewById(ry.d.f66615v);
        this.f76632j = (TextView) viewC.findViewById(ry.d.O6);
        this.f76627e.setOnClickListener(this);
        this.f76628f.setOnClickListener(this);
        try {
            this.f76636n = new s.b0(this.f76624b).a();
        } catch (JSONException e11) {
            OTLogger.a(6, "OTAgeGateFragment", "Error in ui property object, error message = " + e11.getMessage());
        }
        try {
            a();
            cVar.d(this.f76632j, this.f76634l);
        } catch (JSONException e12) {
            OTLogger.a(6, "OTAgeGateFragment", "error while populating Age-Gate UI " + e12.getMessage());
        }
        return viewC;
    }

    public final void z(@NonNull Button button, @NonNull s.f fVar, int i11, int i12) {
        s.m mVar = fVar.f66766a;
        this.f76633k.o(button, mVar, this.f76634l);
        if (!c.b.n(mVar.f66789b)) {
            button.setTextSize(Float.parseFloat(mVar.f66789b));
        }
        button.setText(fVar.a());
        if (!c.b.n(fVar.c())) {
            i12 = Color.parseColor(fVar.c());
        } else if (button.equals(this.f76628f)) {
            i12 = b7.a.d(this.f76624b, ry.a.f66430a);
        }
        button.setTextColor(i12);
        if (!c.b.n(fVar.f66767b)) {
            o.j.h(this.f76624b, button, fVar, fVar.f66767b, fVar.f66769d);
            return;
        }
        if (!button.equals(this.f76628f)) {
            button.setBackgroundColor(i11);
            return;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setStroke(Integer.parseInt("3"), b7.a.d(this.f76624b, ry.a.f66430a));
        gradientDrawable.setColor(b7.a.d(this.f76624b, ry.a.f66435f));
        button.setBackground(gradientDrawable);
    }
}
