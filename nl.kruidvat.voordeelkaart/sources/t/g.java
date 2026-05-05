package t;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class g extends RecyclerView.h<b> {
    public s.w A;
    public JSONObject B;
    public w.d C;
    public String D;
    public String E;
    public String F;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final OTConfiguration f70098d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public JSONArray f70099e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f70100f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Boolean f70101g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Boolean f70102h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Boolean f70103i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public OTPublishersHeadlessSDK f70104j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Context f70105k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f70106l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public a f70107m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f70108n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f70109o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f70110p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f70111q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public e.a f70112r = new e.a();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f70113x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f70114y;

    public interface a {
    }

    public static class b extends RecyclerView.g0 {
        public SwitchCompat A;
        public SwitchCompat B;
        public SwitchCompat C;
        public View D;
        public LinearLayout E;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public TextView f70115u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public TextView f70116v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public TextView f70117w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public TextView f70118x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public TextView f70119y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public TextView f70120z;

        public b(View view) {
            super(view);
            this.f70117w = (TextView) view.findViewById(ry.d.D4);
            this.f70118x = (TextView) view.findViewById(ry.d.C4);
            this.A = (SwitchCompat) view.findViewById(ry.d.R0);
            this.B = (SwitchCompat) view.findViewById(ry.d.f66474d2);
            this.f70115u = (TextView) view.findViewById(ry.d.f66477d5);
            this.f70116v = (TextView) view.findViewById(ry.d.f66613u5);
            this.f70119y = (TextView) view.findViewById(ry.d.D);
            this.f70120z = (TextView) view.findViewById(ry.d.F);
            this.C = (SwitchCompat) view.findViewById(ry.d.S0);
            this.D = view.findViewById(ry.d.Y1);
            this.E = (LinearLayout) view.findViewById(ry.d.O1);
        }
    }

    public g(a aVar, Context context, @NonNull int i11, boolean z11, OTConfiguration oTConfiguration, w.d dVar, @NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        this.C = dVar;
        this.f70099e = dVar.b().optJSONArray("SubGroups");
        this.f70101g = Boolean.valueOf(z11);
        this.f70102h = Boolean.valueOf(dVar.l());
        this.f70103i = Boolean.valueOf(dVar.m());
        this.f70108n = dVar.k();
        this.f70104j = oTPublishersHeadlessSDK;
        this.f70105k = context;
        this.f70106l = i11;
        this.f70107m = aVar;
        this.f70114y = dVar.h();
        this.A = dVar.j();
        this.f70098d = oTConfiguration;
        this.D = dVar.j().c();
        this.E = dVar.j().b();
        this.F = dVar.j().a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H(int i11, b bVar, View view) {
        try {
            K(this.f70099e.getJSONObject(i11).getString("Parent"), this.f70099e.getJSONObject(i11).optString("CustomGroupId", ""), bVar.A.isChecked(), false);
        } catch (JSONException e11) {
            OTLogger.a(6, "OTPCDetailsAdapter", "Error while setting parent status " + e11.getMessage());
        }
    }

    public static void I(@NonNull TextView textView, int i11, View view) {
        textView.setVisibility(i11);
        if (view != null) {
            view.setVisibility(i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L(JSONObject jSONObject, int i11, b bVar, View view) {
        try {
            K(jSONObject.getString("Parent"), this.f70099e.getJSONObject(i11).optString("CustomGroupId", ""), bVar.B.isChecked(), true);
        } catch (JSONException e11) {
            OTLogger.a(6, "OTPCDetailsAdapter", "Error while updating parent status " + e11.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M(JSONObject jSONObject, b bVar, CompoundButton compoundButton, boolean z11) {
        Drawable trackDrawable;
        int iD;
        Drawable thumbDrawable;
        int iD2;
        Drawable thumbDrawable2;
        int color;
        Drawable trackDrawable2;
        int iD3;
        try {
            String string = jSONObject.getString("CustomGroupId");
            this.f70104j.updatePurposeLegitInterest(string, z11);
            e.b bVar2 = new e.b(11);
            bVar2.f24613b = string;
            bVar2.f24614c = z11 ? 1 : 0;
            e.a aVar = this.f70112r;
            if (aVar != null) {
                aVar.a(bVar2);
            } else {
                OTLogger.a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
            }
            if (z11) {
                Context context = this.f70105k;
                SwitchCompat switchCompat = bVar.B;
                String str = this.D;
                String str2 = this.E;
                if (c.b.n(str)) {
                    trackDrawable2 = switchCompat.getTrackDrawable();
                    iD3 = b7.a.d(context, ry.a.f66434e);
                } else {
                    trackDrawable2 = switchCompat.getTrackDrawable();
                    iD3 = Color.parseColor(str);
                }
                trackDrawable2.setTint(iD3);
                if (c.b.n(str2)) {
                    thumbDrawable = switchCompat.getThumbDrawable();
                    iD2 = b7.a.d(context, ry.a.f66432c);
                    Drawable drawable = thumbDrawable;
                    color = iD2;
                    thumbDrawable2 = drawable;
                } else {
                    thumbDrawable2 = switchCompat.getThumbDrawable();
                    color = Color.parseColor(str2);
                }
            } else {
                Context context2 = this.f70105k;
                SwitchCompat switchCompat2 = bVar.B;
                String str3 = this.D;
                String str4 = this.F;
                if (c.b.n(str3)) {
                    trackDrawable = switchCompat2.getTrackDrawable();
                    iD = b7.a.d(context2, ry.a.f66434e);
                } else {
                    trackDrawable = switchCompat2.getTrackDrawable();
                    iD = Color.parseColor(str3);
                }
                trackDrawable.setTint(iD);
                if (c.b.n(str4)) {
                    thumbDrawable = switchCompat2.getThumbDrawable();
                    iD2 = b7.a.d(context2, ry.a.f66432c);
                    Drawable drawable2 = thumbDrawable;
                    color = iD2;
                    thumbDrawable2 = drawable2;
                } else {
                    thumbDrawable2 = switchCompat2.getThumbDrawable();
                    color = Color.parseColor(str4);
                }
            }
            thumbDrawable2.setTint(color);
        } catch (JSONException e11) {
            OTLogger.a(6, "OTPCDetailsAdapter", "Error while updating LI status " + e11.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U(int i11, b bVar, View view) {
        try {
            K(this.f70099e.getJSONObject(i11).getString("Parent"), this.f70099e.getJSONObject(i11).optString("CustomGroupId", ""), bVar.C.isChecked(), false);
        } catch (JSONException e11) {
            OTLogger.a(6, "OTPCDetailsAdapter", "Error while setting parent status " + e11.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V(JSONObject jSONObject, b bVar, CompoundButton compoundButton, boolean z11) {
        Drawable trackDrawable;
        int iD;
        Drawable thumbDrawable;
        int iD2;
        Drawable thumbDrawable2;
        int color;
        Drawable trackDrawable2;
        int iD3;
        try {
            String string = jSONObject.getString("CustomGroupId");
            this.f70104j.updatePurposeConsent(string, z11);
            e.b bVar2 = new e.b(7);
            bVar2.f24613b = string;
            bVar2.f24614c = z11 ? 1 : 0;
            e.a aVar = this.f70112r;
            if (aVar != null) {
                aVar.a(bVar2);
            } else {
                OTLogger.a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
            }
            if (z11) {
                Context context = this.f70105k;
                SwitchCompat switchCompat = bVar.A;
                String str = this.D;
                String str2 = this.E;
                if (c.b.n(str)) {
                    trackDrawable2 = switchCompat.getTrackDrawable();
                    iD3 = b7.a.d(context, ry.a.f66434e);
                } else {
                    trackDrawable2 = switchCompat.getTrackDrawable();
                    iD3 = Color.parseColor(str);
                }
                trackDrawable2.setTint(iD3);
                if (c.b.n(str2)) {
                    thumbDrawable = switchCompat.getThumbDrawable();
                    iD2 = b7.a.d(context, ry.a.f66432c);
                    Drawable drawable = thumbDrawable;
                    color = iD2;
                    thumbDrawable2 = drawable;
                } else {
                    thumbDrawable2 = switchCompat.getThumbDrawable();
                    color = Color.parseColor(str2);
                }
            } else {
                Context context2 = this.f70105k;
                SwitchCompat switchCompat2 = bVar.A;
                String str3 = this.D;
                String str4 = this.F;
                if (c.b.n(str3)) {
                    trackDrawable = switchCompat2.getTrackDrawable();
                    iD = b7.a.d(context2, ry.a.f66434e);
                } else {
                    trackDrawable = switchCompat2.getTrackDrawable();
                    iD = Color.parseColor(str3);
                }
                trackDrawable.setTint(iD);
                if (c.b.n(str4)) {
                    thumbDrawable = switchCompat2.getThumbDrawable();
                    iD2 = b7.a.d(context2, ry.a.f66432c);
                    Drawable drawable2 = thumbDrawable;
                    color = iD2;
                    thumbDrawable2 = drawable2;
                } else {
                    thumbDrawable2 = switchCompat2.getThumbDrawable();
                    color = Color.parseColor(str4);
                }
            }
            thumbDrawable2.setTint(color);
        } catch (JSONException e11) {
            OTLogger.a(6, "OTPCDetailsAdapter", "Error while updating consent status " + e11.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X(JSONObject jSONObject, b bVar, CompoundButton compoundButton, boolean z11) {
        try {
            String string = jSONObject.getString("CustomGroupId");
            this.f70104j.updatePurposeConsent(string, z11);
            e.b bVar2 = new e.b(7);
            bVar2.f24613b = string;
            bVar2.f24614c = z11 ? 1 : 0;
            e.a aVar = this.f70112r;
            if (aVar != null) {
                aVar.a(bVar2);
            } else {
                OTLogger.a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
            }
            T(z11, bVar);
        } catch (JSONException e11) {
            OTLogger.a(6, "OTPCDetailsAdapter", "Error while updating consent status " + e11.getMessage());
        }
    }

    public final void J(@NonNull TextView textView, s.c cVar) {
        Typeface typeface;
        Typeface otTypeFaceMap;
        textView.setText(cVar.f66732e);
        textView.setTextColor(Color.parseColor(cVar.f66730c));
        s.m mVar = cVar.f66728a;
        OTConfiguration oTConfiguration = this.f70098d;
        String str = mVar.f66791d;
        if (c.b.n(str) || oTConfiguration == null || (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) == null) {
            int style = mVar.f66790c;
            if (style == -1 && (typeface = textView.getTypeface()) != null) {
                style = typeface.getStyle();
            }
            textView.setTypeface(!c.b.n(mVar.f66788a) ? Typeface.create(mVar.f66788a, style) : Typeface.create(textView.getTypeface(), style));
        } else {
            textView.setTypeface(otTypeFaceMap);
        }
        if (!c.b.n(mVar.f66789b)) {
            textView.setTextSize(Float.parseFloat(mVar.f66789b));
        }
        if (c.b.n(cVar.f66729b)) {
            return;
        }
        textView.setTextAlignment(Integer.parseInt(cVar.f66729b));
    }

    public final void K(@NonNull String str, @NonNull String str2, boolean z11, boolean z12) {
        int purposeLegitInterestLocal;
        i.f fVar;
        boolean z13 = true;
        if (z11) {
            int length = this.f70099e.length();
            int i11 = 0;
            for (int i12 = 0; i12 < this.f70099e.length(); i12++) {
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f70104j;
                JSONObject jSONObject = this.f70099e.getJSONObject(i12);
                if (!z12) {
                    purposeLegitInterestLocal = oTPublishersHeadlessSDK.getPurposeConsentLocal(jSONObject.optString("CustomGroupId", ""));
                } else if (oTPublishersHeadlessSDK.getPurposeLegitInterestLocal(jSONObject.optString("CustomGroupId", "")) >= 0) {
                    purposeLegitInterestLocal = this.f70104j.getPurposeLegitInterestLocal(this.f70099e.getJSONObject(i12).optString("CustomGroupId", ""));
                } else {
                    length--;
                }
                i11 += purposeLegitInterestLocal;
            }
            if (z12) {
                if (i11 == length) {
                    ((v.d0) this.f70107m).K(str, this.f70106l, true, true);
                }
            } else if (this.f70099e.length() == i11) {
                ((v.d0) this.f70107m).K(str, this.f70106l, true, false);
            }
        } else {
            ((v.d0) this.f70107m).K(str, this.f70106l, false, z12);
        }
        Context context = this.f70105k;
        new JSONObject();
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (f.x.v(context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            fVar = new i.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
            z13 = false;
        }
        if (z13) {
            sharedPreferences = fVar;
        }
        new i.d(context, "OTT_DEFAULT_USER");
        String string = sharedPreferences.getString("OTT_INTERNAL_SDK_GROUP_MAP", "");
        JSONArray jSONArray = new JSONArray();
        if (!c.b.n(string)) {
            try {
                JSONObject jSONObject2 = new JSONObject(string);
                if (jSONObject2.has(str2)) {
                    jSONArray = new JSONArray(jSONObject2.get(str2).toString());
                }
            } catch (JSONException e11) {
                OTLogger.a(6, "SdkListHelper", "Error while fetching Sdks by group : " + e11.getMessage());
            }
        }
        OTLogger.a(4, "OTPCDetailsAdapter", "SDK Ids of  : " + str2 + " is " + jSONArray);
        for (int i13 = 0; i13 < jSONArray.length(); i13++) {
            try {
                this.f70104j.updateSDKConsentStatus(jSONArray.get(i13).toString(), z11);
            } catch (JSONException e12) {
                OTLogger.a(6, "OneTrust", "Error in setting group sdk status " + e12.getMessage());
            }
        }
    }

    public final void N(@NonNull b bVar) {
        try {
            s.w wVar = this.A;
            if (wVar != null) {
                J(bVar.f70117w, wVar.f66847h);
                J(bVar.f70118x, this.A.f66848i);
                J(bVar.f70115u, this.A.f66849j);
                J(bVar.f70116v, this.A.f66850k);
                J(bVar.f70119y, this.A.f66851l);
                J(bVar.f70120z, this.A.f66851l);
                String str = this.A.f66841b;
                w.b.c(bVar.D, str);
                if (bVar.k() == 0) {
                    OTLogger.a(3, "OT_Automation", "setLineBreakColor PC Detail Subgroups List: " + str);
                }
                String str2 = this.A.f66849j.f66732e;
                bVar.A.setContentDescription(str2);
                bVar.C.setContentDescription(str2);
                bVar.B.setContentDescription(this.A.f66850k.f66732e);
            }
        } catch (IllegalArgumentException e11) {
            OTLogger.a(6, "OneTrust", "Error while applying Styles to PC Details view, err : " + e11.getMessage());
        }
    }

    public final void O(@NonNull final b bVar, final int i11) {
        bVar.A.setOnClickListener(new View.OnClickListener() { // from class: t.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f70057a.H(i11, bVar, view);
            }
        });
        bVar.C.setOnClickListener(new View.OnClickListener() { // from class: t.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f70075a.U(i11, bVar, view);
            }
        });
    }

    public final void P(@NonNull final b bVar, final int i11, final JSONObject jSONObject) {
        bVar.B.setOnClickListener(new View.OnClickListener() { // from class: t.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f70036a.L(jSONObject, i11, bVar, view);
            }
        });
        bVar.B.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: t.b
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                this.f70051a.M(jSONObject, bVar, compoundButton, z11);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0088 A[PHI: r1 r6
      0x0088: PHI (r1v5 java.lang.String) = (r1v4 java.lang.String), (r1v6 java.lang.String) binds: [B:22:0x0086, B:15:0x0058] A[DONT_GENERATE, DONT_INLINE]
      0x0088: PHI (r6v2 androidx.appcompat.widget.SwitchCompat) = (r6v1 androidx.appcompat.widget.SwitchCompat), (r6v7 androidx.appcompat.widget.SwitchCompat) binds: [B:22:0x0086, B:15:0x0058] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0094 A[PHI: r6 r7
      0x0094: PHI (r6v5 androidx.appcompat.widget.SwitchCompat) = (r6v1 androidx.appcompat.widget.SwitchCompat), (r6v7 androidx.appcompat.widget.SwitchCompat) binds: [B:22:0x0086, B:15:0x0058] A[DONT_GENERATE, DONT_INLINE]
      0x0094: PHI (r7v6 android.content.Context) = (r7v3 android.content.Context), (r7v8 android.content.Context) binds: [B:22:0x0086, B:15:0x0058] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Q(@androidx.annotation.NonNull t.g.b r6, @androidx.annotation.NonNull org.json.JSONObject r7) {
        /*
            r5 = this;
            androidx.appcompat.widget.SwitchCompat r0 = r6.B
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L9f
            androidx.appcompat.widget.SwitchCompat r0 = r6.B
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r1 = r5.f70104j
            java.lang.String r2 = "CustomGroupId"
            java.lang.String r3 = ""
            java.lang.String r4 = r7.optString(r2, r3)
            int r1 = r1.getPurposeLegitInterestLocal(r4)
            r4 = 1
            if (r1 != r4) goto L1d
            r1 = r4
            goto L1e
        L1d:
            r1 = 0
        L1e:
            r0.setChecked(r1)
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r0 = r5.f70104j
            java.lang.String r7 = r7.optString(r2, r3)
            int r7 = r0.getPurposeLegitInterestLocal(r7)
            if (r7 != r4) goto L5b
            android.content.Context r7 = r5.f70105k
            androidx.appcompat.widget.SwitchCompat r6 = r6.B
            java.lang.String r0 = r5.D
            java.lang.String r1 = r5.E
            boolean r2 = c.b.n(r0)
            if (r2 != 0) goto L47
            android.graphics.drawable.Drawable r2 = r6.getTrackDrawable()
            int r0 = android.graphics.Color.parseColor(r0)
            r2.setTint(r0)
            goto L54
        L47:
            android.graphics.drawable.Drawable r0 = r6.getTrackDrawable()
            int r2 = ry.a.f66434e
            int r2 = b7.a.d(r7, r2)
            r0.setTint(r2)
        L54:
            boolean r0 = c.b.n(r1)
            if (r0 != 0) goto L94
            goto L88
        L5b:
            android.content.Context r7 = r5.f70105k
            androidx.appcompat.widget.SwitchCompat r6 = r6.B
            java.lang.String r0 = r5.D
            java.lang.String r1 = r5.F
            boolean r2 = c.b.n(r0)
            if (r2 != 0) goto L75
            android.graphics.drawable.Drawable r2 = r6.getTrackDrawable()
            int r0 = android.graphics.Color.parseColor(r0)
            r2.setTint(r0)
            goto L82
        L75:
            android.graphics.drawable.Drawable r0 = r6.getTrackDrawable()
            int r2 = ry.a.f66434e
            int r2 = b7.a.d(r7, r2)
            r0.setTint(r2)
        L82:
            boolean r0 = c.b.n(r1)
            if (r0 != 0) goto L94
        L88:
            android.graphics.drawable.Drawable r6 = r6.getThumbDrawable()
            int r7 = android.graphics.Color.parseColor(r1)
        L90:
            r6.setTint(r7)
            return
        L94:
            android.graphics.drawable.Drawable r6 = r6.getThumbDrawable()
            int r0 = ry.a.f66432c
            int r7 = b7.a.d(r7, r0)
            goto L90
        L9f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: t.g.Q(t.g$b, org.json.JSONObject):void");
    }

    public final void R(@NonNull b bVar, @NonNull JSONObject jSONObject, @NonNull String str) {
        if (this.B != null) {
            o.j jVar = new o.j();
            if (c.b.n(str)) {
                I(bVar.f70118x, 8, null);
            } else {
                I(bVar.f70118x, 0, null);
            }
            if (!this.f70114y.equalsIgnoreCase("user_friendly")) {
                if (this.f70114y.equalsIgnoreCase("legal")) {
                    if (!jSONObject.getString("Type").equals("COOKIE")) {
                        jVar.i(this.f70105k, bVar.f70118x, this.f70113x);
                        return;
                    }
                } else if (!this.B.isNull(this.f70114y) && !c.b.n(this.f70114y)) {
                    return;
                }
            }
            jVar.i(this.f70105k, bVar.f70118x, str);
        }
    }

    public final void S(@NonNull b bVar, @NonNull JSONObject jSONObject, boolean z11) {
        TextView textView;
        if (!this.f70103i.booleanValue()) {
            I(bVar.f70117w, 8, null);
            I(bVar.f70118x, 8, null);
            I(bVar.A, 8, null);
            I(bVar.B, 8, null);
            I(bVar.f70116v, 8, null);
            I(bVar.f70115u, 8, null);
            I(bVar.f70119y, 8, null);
            I(bVar.f70120z, 8, null);
            I(bVar.C, 8, null);
            return;
        }
        I(bVar.f70117w, 0, bVar.D);
        if (!jSONObject.getString("Status").contains("always") && !jSONObject.getString("Type").equals("IAB2_SPL_PURPOSE") && !jSONObject.getString("Type").equals("IAB2_FEATURE")) {
            if (this.f70109o && this.f70100f.equals("IAB2_PURPOSE") && this.f70101g.booleanValue()) {
                I(bVar.B, 0, null);
                I(bVar.f70116v, 0, null);
            } else {
                I(bVar.B, 8, null);
                I(bVar.f70116v, 8, null);
            }
            if (!this.C.f82101a.getString("Status").contains("always") || !jSONObject.getString("Type").equals("COOKIE")) {
                if (!this.f70111q) {
                    I(bVar.A, 8, null);
                    I(bVar.f70115u, 8, null);
                    I(bVar.f70119y, 8, null);
                    textView = bVar.f70120z;
                } else if (this.f70110p) {
                    I(bVar.A, 0, null);
                    textView = bVar.f70119y;
                } else {
                    I(bVar.A, 8, null);
                    I(bVar.f70119y, 8, null);
                    I(bVar.C, 0, null);
                    I(bVar.f70120z, 8, null);
                }
                I(textView, 8, null);
            } else if (this.f70110p) {
                I(bVar.A, 8, null);
                I(bVar.f70119y, 0, null);
            } else {
                I(bVar.A, 8, null);
                I(bVar.f70119y, 8, null);
                I(bVar.f70120z, 0, null);
            }
            textView = bVar.f70115u;
            I(textView, 8, null);
        } else if (this.f70110p) {
            I(bVar.A, 8, null);
            I(bVar.B, 8, null);
            I(bVar.f70115u, 0, null);
            I(bVar.f70116v, 8, null);
            I(bVar.f70119y, 0, null);
        } else {
            I(bVar.A, 8, null);
            I(bVar.f70119y, 8, null);
            I(bVar.f70120z, 0, null);
            I(bVar.f70115u, 8, null);
        }
        if (!this.f70102h.booleanValue()) {
            I(bVar.A, 8, null);
            I(bVar.B, 8, null);
            I(bVar.f70116v, 8, null);
            I(bVar.f70115u, 8, null);
            I(bVar.f70119y, 8, null);
            I(bVar.f70120z, 8, null);
            I(bVar.C, 8, null);
            return;
        }
        if (z11 && jSONObject.optString("CustomGroupId", "").startsWith("IABV2_") && this.f70101g.booleanValue()) {
            I(bVar.B, 0, null);
            I(bVar.f70116v, 0, null);
        } else {
            I(bVar.B, 8, null);
            I(bVar.f70116v, 8, null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x005b, code lost:
    
        if (c.b.n(r1) == false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005d, code lost:
    
        r5.getThumbDrawable().setTint(android.graphics.Color.parseColor(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0068, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0069, code lost:
    
        r5.getThumbDrawable().setTint(b7.a.d(r4, ry.a.f66432c));
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0076, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002d, code lost:
    
        if (c.b.n(r1) == false) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void T(boolean r4, @androidx.annotation.NonNull t.g.b r5) {
        /*
            r3 = this;
            if (r4 == 0) goto L30
            android.content.Context r4 = r3.f70105k
            androidx.appcompat.widget.SwitchCompat r5 = r5.C
            java.lang.String r0 = r3.D
            java.lang.String r1 = r3.E
            boolean r2 = c.b.n(r0)
            if (r2 != 0) goto L1c
            android.graphics.drawable.Drawable r2 = r5.getTrackDrawable()
            int r0 = android.graphics.Color.parseColor(r0)
            r2.setTint(r0)
            goto L29
        L1c:
            android.graphics.drawable.Drawable r0 = r5.getTrackDrawable()
            int r2 = ry.a.f66434e
            int r2 = b7.a.d(r4, r2)
            r0.setTint(r2)
        L29:
            boolean r0 = c.b.n(r1)
            if (r0 != 0) goto L69
            goto L5d
        L30:
            android.content.Context r4 = r3.f70105k
            androidx.appcompat.widget.SwitchCompat r5 = r5.C
            java.lang.String r0 = r3.D
            java.lang.String r1 = r3.F
            boolean r2 = c.b.n(r0)
            if (r2 != 0) goto L4a
            android.graphics.drawable.Drawable r2 = r5.getTrackDrawable()
            int r0 = android.graphics.Color.parseColor(r0)
            r2.setTint(r0)
            goto L57
        L4a:
            android.graphics.drawable.Drawable r0 = r5.getTrackDrawable()
            int r2 = ry.a.f66434e
            int r2 = b7.a.d(r4, r2)
            r0.setTint(r2)
        L57:
            boolean r0 = c.b.n(r1)
            if (r0 != 0) goto L69
        L5d:
            android.graphics.drawable.Drawable r4 = r5.getThumbDrawable()
            int r5 = android.graphics.Color.parseColor(r1)
            r4.setTint(r5)
            return
        L69:
            android.graphics.drawable.Drawable r5 = r5.getThumbDrawable()
            int r0 = ry.a.f66432c
            int r4 = b7.a.d(r4, r0)
            r5.setTint(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: t.g.T(boolean, t.g$b):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ff A[PHI: r1 r8
      0x00ff: PHI (r1v5 java.lang.String) = (r1v2 java.lang.String), (r1v3 java.lang.String), (r1v7 java.lang.String), (r1v8 java.lang.String) binds: [B:40:0x00fd, B:33:0x00cf, B:21:0x0082, B:14:0x0053] A[DONT_GENERATE, DONT_INLINE]
      0x00ff: PHI (r8v3 androidx.appcompat.widget.SwitchCompat) = 
      (r8v1 androidx.appcompat.widget.SwitchCompat)
      (r8v2 androidx.appcompat.widget.SwitchCompat)
      (r8v8 androidx.appcompat.widget.SwitchCompat)
      (r8v9 androidx.appcompat.widget.SwitchCompat)
     binds: [B:40:0x00fd, B:33:0x00cf, B:21:0x0082, B:14:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x010b A[PHI: r8 r9
      0x010b: PHI (r8v6 androidx.appcompat.widget.SwitchCompat) = 
      (r8v1 androidx.appcompat.widget.SwitchCompat)
      (r8v2 androidx.appcompat.widget.SwitchCompat)
      (r8v8 androidx.appcompat.widget.SwitchCompat)
      (r8v9 androidx.appcompat.widget.SwitchCompat)
     binds: [B:40:0x00fd, B:33:0x00cf, B:21:0x0082, B:14:0x0053] A[DONT_GENERATE, DONT_INLINE]
      0x010b: PHI (r9v7 android.content.Context) = 
      (r9v3 android.content.Context)
      (r9v4 android.content.Context)
      (r9v11 android.content.Context)
      (r9v12 android.content.Context)
     binds: [B:40:0x00fd, B:33:0x00cf, B:21:0x0082, B:14:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void W(@androidx.annotation.NonNull t.g.b r8, @androidx.annotation.NonNull org.json.JSONObject r9) {
        /*
            Method dump skipped, instruction units count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: t.g.W(t.g$b, org.json.JSONObject):void");
    }

    public final void Y(@NonNull final b bVar, final JSONObject jSONObject) {
        bVar.A.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: t.e
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                this.f70080a.V(jSONObject, bVar, compoundButton, z11);
            }
        });
        bVar.C.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: t.f
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                this.f70085a.X(jSONObject, bVar, compoundButton, z11);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int e() {
        JSONArray jSONArray = this.f70099e;
        if (jSONArray != null) {
            return jSONArray.length();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void q(@NonNull RecyclerView.g0 g0Var, int i11) {
        boolean z11;
        i.f fVar;
        b bVar = (b) g0Var;
        bVar.I(false);
        try {
            this.B = this.f70104j.getPreferenceCenterData();
            Context context = this.f70105k;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            String str = "";
            if (f.x.v(context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                fVar = new i.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z11 = true;
            } else {
                z11 = false;
                fVar = null;
            }
            if (z11) {
                sharedPreferences = fVar;
            }
            String string = sharedPreferences.getString("OT_TEMPLATE_TYPE", "");
            if (!c.b.n(string)) {
                str = string;
            }
            this.f70110p = "IAB2".equalsIgnoreCase(str);
            N(bVar);
            JSONObject jSONObject = this.f70099e.getJSONObject(bVar.k());
            this.f70109o = jSONObject.optBoolean("HasLegIntOptOut", false);
            this.f70111q = jSONObject.optBoolean("HasConsentOptOut", false);
            this.f70100f = jSONObject.getString("Type");
            boolean zOptBoolean = jSONObject.optBoolean("HasLegIntOptOut", false);
            if (this.f70110p && jSONObject.getString("Type").contains("IAB")) {
                I(bVar.f70116v, 0, null);
            } else {
                I(bVar.f70116v, 8, null);
            }
            String strOptString = jSONObject.optString("GroupNameMobile");
            if (c.b.n(strOptString)) {
                strOptString = jSONObject.optString("GroupName");
            }
            bVar.f70117w.setText(strOptString);
            ViewCompat.k0(bVar.f70117w, true);
            if (w.b.h(this.f70105k)) {
                w.b.b(this.f70105k, strOptString, bVar.E, ry.d.R0);
                w.b.b(this.f70105k, strOptString, bVar.E, ry.d.f66474d2);
                w.b.b(this.f70105k, strOptString, bVar.E, ry.d.S0);
            }
            String strOptString2 = jSONObject.optString("GroupDescription");
            if (jSONObject.has("DescriptionLegal")) {
                this.f70113x = jSONObject.getString("DescriptionLegal");
            }
            String str2 = this.A.f66851l.f66732e;
            bVar.f70119y.setText(str2);
            bVar.f70120z.setText(str2);
            R(bVar, jSONObject, strOptString2);
            W(bVar, jSONObject);
            O(bVar, i11);
            Y(bVar, jSONObject);
            Q(bVar, jSONObject);
            P(bVar, i11, jSONObject);
            if (this.f70108n) {
                I(bVar.f70118x, 0, null);
            } else {
                I(bVar.f70118x, 8, null);
            }
            S(bVar, jSONObject, zOptBoolean);
            TextView textView = bVar.f70119y;
            TextView textView2 = bVar.f70115u;
            if (jSONObject.optString("Status").contains("always") && c.b.n(str2)) {
                textView.setVisibility(8);
                textView2.setVisibility(8);
            }
        } catch (JSONException e11) {
            OTLogger.a(6, "OneTrust", "error while rendering purpose items in Vendor detail screen " + e11.getMessage());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    @NonNull
    public RecyclerView.g0 s(@NonNull ViewGroup viewGroup, int i11) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(ry.e.f66674t, viewGroup, false));
    }
}
