package k;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.u;
import com.google.android.material.snackbar.Snackbar;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f42922a;

    public static void d(View view, Drawable drawable, String str, boolean z11) {
        if (drawable != null && !c.b.n(str)) {
            drawable.setTint(Color.parseColor(str));
        }
        view.setVisibility(z11 ? 0 : 8);
    }

    public static void e(@NonNull Button button, JSONObject jSONObject, int i11, String str, String str2) {
        JSONObject jSONObjectA = c.a.a(jSONObject, "button");
        if (c.a.d(jSONObjectA) || !jSONObjectA.optBoolean("show")) {
            return;
        }
        button.setVisibility(0);
        button.setText(jSONObjectA.optString("text"));
        button.setTextColor(Color.parseColor(jSONObjectA.optString(str)));
        if (jSONObjectA.optBoolean("showAsLink")) {
            button.setBackgroundColor(Color.parseColor("#00000000"));
            button.setPaintFlags(button.getPaintFlags() | 8);
            return;
        }
        String strOptString = jSONObjectA.optString(str2);
        String strOptString2 = jSONObjectA.optString(i11 == 22 ? "color" : "colorDark");
        String strOptString3 = jSONObjectA.optString(OTUXParamsKeys.OT_UX_BORDER_RADIUS);
        Context context = button.getContext();
        if (c.b.n(strOptString2)) {
            OTLogger.a(3, "UIUtils", "Button set background color called with empty buttonBackGroundColor.");
            return;
        }
        if (new c.b().w(context)) {
            button.setBackgroundColor(Color.parseColor(strOptString2));
            return;
        }
        if (c.b.n("2") && c.b.n(strOptString3)) {
            o.j.n(button, strOptString2, strOptString, ry.d.W0);
            return;
        }
        String str3 = c.b.n("2") ? "4" : "2";
        if (c.b.n(strOptString)) {
            strOptString = strOptString2;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setStroke(Integer.parseInt(str3), Color.parseColor(strOptString));
        gradientDrawable.setColor(Color.parseColor(strOptString2));
        if (!c.b.n(strOptString3)) {
            gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, Integer.parseInt(strOptString3), context.getResources().getDisplayMetrics()));
        }
        button.setBackground(gradientDrawable);
    }

    public static void f(Button button, s.f fVar, k kVar, View view, boolean z11) {
        if (!z11) {
            OTLogger.a(3, "SyncNotification", "focus: " + z11);
            e(button, kVar.f42924b, 22, OTUXParamsKeys.OT_UX_TEXT_COLOR, OTUXParamsKeys.OT_UX_BORDER_COLOR);
            return;
        }
        OTLogger.a(3, "SyncNotification", "focus: " + z11);
        button.getBackground().setTint(Color.parseColor(fVar.f66774i));
        button.setTextColor(Color.parseColor(fVar.f66775j));
    }

    public static void g(ImageView imageView, s.f fVar, k kVar, View view, boolean z11) {
        if (!z11) {
            k(kVar, imageView);
        } else {
            imageView.getBackground().setTint(Color.parseColor(fVar.f66774i));
            imageView.getDrawable().setTint(Color.parseColor(fVar.f66775j));
        }
    }

    public static void h(@NonNull CardView cardView, @NonNull CardView cardView2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull Button button, @NonNull ImageView imageView, @NonNull ImageView imageView2, JSONObject jSONObject) {
        JSONObject jSONObjectA = c.a.a(jSONObject, OTUXParamsKeys.OT_UX_TITLE);
        if (jSONObjectA != null) {
            textView.setText(jSONObjectA.optString("text"));
            String strOptString = jSONObjectA.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
            if (!c.b.n(strOptString)) {
                textView.setTextColor(Color.parseColor(strOptString));
            }
        }
        JSONObject jSONObjectA2 = c.a.a(jSONObject, OTUXParamsKeys.OT_UX_DESCRIPTION);
        if (jSONObjectA2 != null) {
            textView2.setText(jSONObjectA2.optString("text"));
            String strOptString2 = jSONObjectA2.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
            if (!c.b.n(strOptString2)) {
                textView2.setTextColor(Color.parseColor(strOptString2));
            }
        }
        JSONObject jSONObjectA3 = c.a.a(jSONObject, OTVendorListMode.GENERAL);
        if (!c.a.d(jSONObjectA3)) {
            d(imageView, imageView.getDrawable(), jSONObjectA != null ? jSONObjectA.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR) : null, jSONObjectA3.optBoolean("showClose"));
            d(imageView2, imageView2.getBackground(), jSONObjectA3.optString("iconBackgroundColor"), jSONObjectA3.optBoolean("showIcon"));
            String strOptString3 = jSONObjectA3.optString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR);
            String strOptString4 = jSONObjectA3.optString(OTUXParamsKeys.OT_UX_BORDER_COLOR);
            if (!c.b.n(strOptString3)) {
                cardView2.setBackgroundColor(Color.parseColor(strOptString3));
            }
            if (!c.b.n(strOptString4)) {
                cardView.setBackgroundColor(Color.parseColor(strOptString4));
            }
        }
        e(button, jSONObject, 22, OTUXParamsKeys.OT_UX_TEXT_COLOR, OTUXParamsKeys.OT_UX_BORDER_COLOR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(Snackbar snackbar, View view) {
        snackbar.w();
        if (this.f42922a) {
            return;
        }
        this.f42922a = true;
    }

    public static /* synthetic */ void j(OTPublishersHeadlessSDK oTPublishersHeadlessSDK, u uVar, OTConfiguration oTConfiguration, Snackbar snackbar, View view) {
        oTPublishersHeadlessSDK.showPreferenceCenterUI(uVar, oTConfiguration);
        snackbar.w();
    }

    public static void k(k kVar, ImageView imageView) {
        JSONObject jSONObjectA = c.a.a(kVar.f42924b, "button");
        if (jSONObjectA != null) {
            String strOptString = jSONObjectA.optString("color");
            String strOptString2 = jSONObjectA.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
            imageView.getBackground().setTint(Color.parseColor(strOptString));
            imageView.getDrawable().setTint(Color.parseColor(strOptString2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(k kVar, Snackbar snackbar, CardView cardView, CardView cardView2, TextView textView, TextView textView2, Button button, ImageView imageView, ImageView imageView2) {
        if (kVar.f42927e < 12) {
            snackbar.w();
            return;
        }
        if (this.f42922a) {
            snackbar.V();
        }
        h(cardView, cardView2, textView, textView2, button, imageView, imageView2, kVar.f42924b);
        imageView2.setImageResource(ry.c.f66445c);
        k(kVar, imageView);
    }

    public Snackbar c(@NonNull final u uVar, final OTConfiguration oTConfiguration, @NonNull final OTPublishersHeadlessSDK oTPublishersHeadlessSDK, final k kVar) {
        Snackbar snackbar;
        try {
            q.b.a().c(uVar);
            q.a aVarH = q.a.h();
            aVarH.b(uVar);
            View viewFindViewById = uVar.findViewById(R.id.content);
            if (viewFindViewById == null) {
                OTLogger.a(5, "SyncNotification", "could not find view from activity");
                if (oTConfiguration != null && oTConfiguration.getView() != null) {
                    OTLogger.a(4, "SyncNotification", "checking for view passed by app");
                    viewFindViewById = oTConfiguration.getView();
                }
            }
            if (viewFindViewById == null) {
                OTLogger.a(6, "SyncNotification", "expected valid view but found null, not showing sync notification");
                return null;
            }
            final Snackbar snackbarK0 = Snackbar.k0(viewFindViewById, "", 0);
            Snackbar.SnackbarLayout snackbarLayout = (Snackbar.SnackbarLayout) snackbarK0.F();
            snackbarLayout.setBackgroundColor(Color.parseColor("#00000000"));
            ((TextView) snackbarLayout.findViewById(ry.d.B4)).setVisibility(4);
            View viewInflate = uVar.getLayoutInflater().inflate(ry.e.D, (ViewGroup) null);
            final ImageView imageView = (ImageView) viewInflate.findViewById(ry.d.C2);
            final TextView textView = (TextView) viewInflate.findViewById(ry.d.E2);
            final TextView textView2 = (TextView) viewInflate.findViewById(ry.d.A2);
            final Button button = (Button) viewInflate.findViewById(ry.d.f66642y2);
            final ImageView imageView2 = (ImageView) viewInflate.findViewById(ry.d.f66547m3);
            final CardView cardView = (CardView) viewInflate.findViewById(ry.d.D2);
            final CardView cardView2 = (CardView) viewInflate.findViewById(ry.d.B2);
            h(cardView2, cardView, textView, textView2, button, imageView2, imageView, kVar.f42923a);
            k(kVar, imageView2);
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: k.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f42900a.i(snackbarK0, view);
                }
            });
            snackbar = null;
            try {
                button.setOnClickListener(new View.OnClickListener() { // from class: k.f
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        j.j(oTPublishersHeadlessSDK, uVar, oTConfiguration, snackbarK0, view);
                    }
                });
                final s.f fVar = aVarH.f62105f.f66831i;
                button.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: k.g
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view, boolean z11) {
                        j.f(button, fVar, kVar, view, z11);
                    }
                });
                imageView2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: k.h
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view, boolean z11) {
                        j.g(imageView2, fVar, kVar, view, z11);
                    }
                });
                snackbarLayout.setPadding(6, 6, 6, 6);
                snackbarLayout.addView(viewInflate, 0);
                snackbarK0.R(kVar.f42926d);
                viewInflate.postDelayed(new Runnable() { // from class: k.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f42912a.l(kVar, snackbarK0, cardView2, cardView, textView, textView2, button, imageView2, imageView);
                    }
                }, 1500L);
                return snackbarK0;
            } catch (Exception e11) {
                e = e11;
                OTLogger.a(6, "SyncNotification", e.toString());
                return snackbar;
            }
        } catch (Exception e12) {
            e = e12;
            snackbar = null;
        }
    }
}
