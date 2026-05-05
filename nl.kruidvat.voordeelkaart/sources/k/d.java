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
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f42899a;

    public static void d(View view, Drawable drawable, String str, boolean z11) {
        if (drawable != null && !c.b.n(str)) {
            drawable.setTint(Color.parseColor(str));
        }
        view.setVisibility(z11 ? 0 : 8);
    }

    public static void e(@NonNull CardView cardView, @NonNull CardView cardView2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull Button button, @NonNull ImageView imageView, @NonNull ImageView imageView2, JSONObject jSONObject, OTConfiguration oTConfiguration) {
        int iB = o.j.b(textView.getContext(), oTConfiguration);
        String str = iB == 22 ? OTUXParamsKeys.OT_UX_TEXT_COLOR : "textColorDark";
        JSONObject jSONObjectA = c.a.a(jSONObject, OTUXParamsKeys.OT_UX_TITLE);
        if (jSONObjectA != null) {
            textView.setText(jSONObjectA.optString("text"));
            String strOptString = jSONObjectA.optString(str);
            if (!c.b.n(strOptString)) {
                textView.setTextColor(Color.parseColor(strOptString));
            }
        }
        JSONObject jSONObjectA2 = c.a.a(jSONObject, OTUXParamsKeys.OT_UX_DESCRIPTION);
        if (jSONObjectA2 != null) {
            textView2.setText(jSONObjectA2.optString("text"));
            String strOptString2 = jSONObjectA2.optString(str);
            if (!c.b.n(strOptString2)) {
                textView2.setTextColor(Color.parseColor(strOptString2));
            }
        }
        JSONObject jSONObjectA3 = c.a.a(jSONObject, OTVendorListMode.GENERAL);
        String str2 = iB == 22 ? OTUXParamsKeys.OT_UX_BORDER_COLOR : "borderColorDark";
        if (!c.a.d(jSONObjectA3)) {
            d(imageView, imageView.getDrawable(), jSONObjectA != null ? jSONObjectA.optString(str) : null, jSONObjectA3.optBoolean("showClose"));
            d(imageView2, imageView2.getBackground(), jSONObjectA3.optString(iB == 22 ? "iconBackgroundColor" : "iconBackgroundColorDark"), jSONObjectA3.optBoolean("showIcon"));
            String strOptString3 = jSONObjectA3.optString(iB == 22 ? OTUXParamsKeys.OT_UX_BACKGROUND_COLOR : "backgroundColorDark");
            String strOptString4 = jSONObjectA3.optString(str2);
            if (!c.b.n(strOptString3)) {
                cardView2.setBackgroundColor(Color.parseColor(strOptString3));
            }
            if (!c.b.n(strOptString4)) {
                cardView.setBackgroundColor(Color.parseColor(strOptString4));
            }
        }
        JSONObject jSONObjectA4 = c.a.a(jSONObject, "button");
        if (c.a.d(jSONObjectA4) || !jSONObjectA4.optBoolean("show")) {
            return;
        }
        button.setVisibility(0);
        button.setText(jSONObjectA4.optString("text"));
        button.setTextColor(Color.parseColor(jSONObjectA4.optString(str)));
        if (jSONObjectA4.optBoolean("showAsLink")) {
            button.setBackgroundColor(Color.parseColor("#00000000"));
            button.setPaintFlags(button.getPaintFlags() | 8);
            return;
        }
        String strOptString5 = jSONObjectA4.optString(str2);
        String strOptString6 = jSONObjectA4.optString(iB == 22 ? "color" : "colorDark");
        String strOptString7 = jSONObjectA4.optString(OTUXParamsKeys.OT_UX_BORDER_RADIUS);
        Context context = button.getContext();
        if (c.b.n(strOptString6)) {
            OTLogger.a(3, "UIUtils", "Button set background color called with empty buttonBackGroundColor.");
            return;
        }
        if (new c.b().w(context)) {
            button.setBackgroundColor(Color.parseColor(strOptString6));
            return;
        }
        if (c.b.n("2") && c.b.n(strOptString7)) {
            o.j.n(button, strOptString6, strOptString5, ry.d.W0);
            return;
        }
        String str3 = c.b.n("2") ? "4" : "2";
        if (c.b.n(strOptString5)) {
            strOptString5 = strOptString6;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setStroke(Integer.parseInt(str3), Color.parseColor(strOptString5));
        gradientDrawable.setColor(Color.parseColor(strOptString6));
        if (!c.b.n(strOptString7)) {
            gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, Integer.parseInt(strOptString7), context.getResources().getDisplayMetrics()));
        }
        button.setBackground(gradientDrawable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(Snackbar snackbar, View view) {
        snackbar.w();
        if (this.f42899a) {
            return;
        }
        this.f42899a = true;
    }

    public static /* synthetic */ void g(OTPublishersHeadlessSDK oTPublishersHeadlessSDK, u uVar, OTConfiguration oTConfiguration, Snackbar snackbar, View view) {
        oTPublishersHeadlessSDK.showPreferenceCenterUI(uVar, oTConfiguration);
        snackbar.w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(k kVar, Snackbar snackbar, CardView cardView, CardView cardView2, TextView textView, TextView textView2, Button button, ImageView imageView, ImageView imageView2, OTConfiguration oTConfiguration) {
        if (kVar.f42927e < 12) {
            snackbar.w();
            return;
        }
        if (this.f42899a) {
            snackbar.V();
        }
        e(cardView, cardView2, textView, textView2, button, imageView, imageView2, kVar.f42924b, oTConfiguration);
        imageView2.setImageResource(ry.c.f66445c);
    }

    public Snackbar c(@NonNull final u uVar, final OTConfiguration oTConfiguration, @NonNull final OTPublishersHeadlessSDK oTPublishersHeadlessSDK, final k kVar) {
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
        View viewInflate = uVar.getLayoutInflater().inflate(ry.e.A, (ViewGroup) null);
        final ImageView imageView = (ImageView) viewInflate.findViewById(ry.d.C2);
        final TextView textView = (TextView) viewInflate.findViewById(ry.d.E2);
        final TextView textView2 = (TextView) viewInflate.findViewById(ry.d.A2);
        final Button button = (Button) viewInflate.findViewById(ry.d.f66642y2);
        final ImageView imageView2 = (ImageView) viewInflate.findViewById(ry.d.f66650z2);
        final CardView cardView = (CardView) viewInflate.findViewById(ry.d.D2);
        final CardView cardView2 = (CardView) viewInflate.findViewById(ry.d.B2);
        e(cardView2, cardView, textView, textView2, button, imageView2, imageView, kVar.f42923a, oTConfiguration);
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: k.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f42882a.f(snackbarK0, view);
            }
        });
        button.setOnClickListener(new View.OnClickListener() { // from class: k.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                d.g(oTPublishersHeadlessSDK, uVar, oTConfiguration, snackbarK0, view);
            }
        });
        snackbarLayout.setPadding(6, 6, 6, 6);
        snackbarLayout.addView(viewInflate, 0);
        snackbarK0.R(kVar.f42926d);
        viewInflate.postDelayed(new Runnable() { // from class: k.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f42888a.h(kVar, snackbarK0, cardView2, cardView, textView, textView2, button, imageView2, imageView, oTConfiguration);
            }
        }, 1500L);
        return snackbarK0;
    }
}
