package o;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Insets;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.Editable;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.util.DisplayMetrics;
import android.util.Size;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowMetrics;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.SwitchCompat;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import f.x;
import java.util.Objects;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;
import org.xml.sax.XMLReader;
import s.m;

/* JADX INFO: loaded from: classes.dex */
public class j {

    public static class a implements Html.TagHandler {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f55408b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f55407a = true;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f55409c = 1;

        @Override // android.text.Html.TagHandler
        public void handleTag(boolean z11, @NonNull String str, @NonNull Editable editable, @NonNull XMLReader xMLReader) {
            if ("ul".equals(str)) {
                this.f55408b = "UL";
            } else if ("ol".equals(str)) {
                this.f55408b = "OL";
            }
            if ("li".equals(str)) {
                if ("UL".equals(this.f55408b)) {
                    if (this.f55407a) {
                        editable.append("\n\t•");
                        this.f55407a = false;
                        return;
                    }
                } else if (this.f55407a) {
                    editable.append("\n\t").append((CharSequence) String.valueOf(this.f55409c)).append(". ");
                    this.f55407a = false;
                    this.f55409c++;
                    return;
                }
                this.f55407a = true;
            }
        }
    }

    public static int b(@NonNull Context context, OTConfiguration oTConfiguration) {
        return (oTConfiguration == null || c.b.n(oTConfiguration.getDarkModeThemeValue())) ? 32 == (context.getResources().getConfiguration().uiMode & 48) ? 11 : 22 : x.v(oTConfiguration.getDarkModeThemeValue(), false) ? 11 : 22;
    }

    @NonNull
    public static String e(@NonNull String str) {
        int i11;
        if (c.b.n(str)) {
            return "";
        }
        if ("center".equalsIgnoreCase(str)) {
            i11 = 4;
        } else if ("left".equalsIgnoreCase(str)) {
            i11 = 2;
        } else {
            if (!"right".equalsIgnoreCase(str)) {
                return "";
            }
            i11 = 3;
        }
        return String.valueOf(i11);
    }

    public static void h(@NonNull Context context, @NonNull Button button, s.f fVar, String str, String str2) {
        if (c.b.n(str)) {
            OTLogger.a(3, "UIUtils", "Button set background color called with empty buttonBackGroundColor.");
            return;
        }
        if (new c.b().w(context)) {
            button.setBackgroundColor(Color.parseColor(str));
            return;
        }
        if (fVar != null) {
            String str3 = fVar.f66770e;
            String str4 = fVar.f66771f;
            if (!c.b.n(str3) || !c.b.n(str4)) {
                String str5 = fVar.f66770e;
                if (c.b.n(str5)) {
                    str5 = "4";
                }
                if (c.b.n(str2)) {
                    str2 = str;
                }
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setStroke(Integer.parseInt(str5), Color.parseColor(str2));
                gradientDrawable.setColor(Color.parseColor(str));
                if (!c.b.n(fVar.f66771f)) {
                    gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, Integer.parseInt(fVar.f66771f), context.getResources().getDisplayMetrics()));
                }
                button.setBackground(gradientDrawable);
                return;
            }
        }
        n(button, str, str2, ry.d.W0);
    }

    public static void l(@NonNull View view, int i11) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = i11;
        }
        view.setLayoutParams(layoutParams);
    }

    public static void n(@NonNull Button button, String str, String str2, int i11) {
        if (button.getId() != i11) {
            button.setBackgroundColor(Color.parseColor(str));
            return;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setStroke(Integer.parseInt("3"), Color.parseColor(str2));
        gradientDrawable.setColor(Color.parseColor(str));
        gradientDrawable.setCornerRadius(Float.parseFloat(com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2));
        button.setBackground(gradientDrawable);
    }

    public static void p(@NonNull ImageView imageView, @NonNull String str) {
        imageView.getDrawable().setTint(Color.parseColor(str));
    }

    public static void q(@NonNull TextView textView, int i11) {
        if ((textView.getContext().getApplicationInfo().flags & 4194304) != 0) {
            textView.setTextAlignment(i11);
            return;
        }
        int i12 = 8388613;
        int i13 = 8388611;
        if (textView.getContext().getResources().getConfiguration().getLayoutDirection() != 1) {
            i13 = 8388613;
            i12 = 8388611;
        }
        if (i11 == 2) {
            textView.setGravity(3);
            return;
        }
        if (i11 == 3) {
            textView.setGravity(5);
            return;
        }
        if (i11 == 4) {
            textView.setGravity(1);
        } else if (i11 == 5) {
            textView.setGravity(i12);
        } else {
            if (i11 != 6) {
                return;
            }
            textView.setGravity(i13);
        }
    }

    public static void t(JSONArray jSONArray, JSONObject jSONObject) {
        if (jSONObject.has("SubGroups")) {
            JSONArray jSONArray2 = new JSONArray();
            JSONArray jSONArray3 = jSONObject.getJSONArray("SubGroups");
            for (int i11 = 0; i11 < jSONArray3.length(); i11++) {
                if (!jSONArray3.getJSONObject(i11).getString("Type").contains("COOKIE")) {
                    jSONArray2.put(jSONArray3.getJSONObject(i11));
                }
            }
            for (int i12 = 0; i12 < jSONArray2.length(); i12++) {
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = jSONArray2.getJSONObject(i12);
                u(jSONArray, jSONObject2, jSONObject3, "IAB2_STACK".equals(jSONObject3.getString("Type")));
            }
        }
    }

    public static void u(JSONArray jSONArray, JSONObject jSONObject, JSONObject jSONObject2, boolean z11) {
        if (z11 || jSONObject2.getString("Type").contains("COOKIE") || jSONObject2.getString("Type").contains("BRANCH")) {
            return;
        }
        jSONObject.put("CustomGroupId", jSONObject2.optString("CustomGroupId", ""));
        jSONObject.put("GroupName", jSONObject2.optString("GroupName", ""));
        jSONObject.put("Type", jSONObject2.optString("Type", ""));
        jSONArray.put(jSONObject);
    }

    public static boolean v(JSONObject jSONObject, boolean z11) {
        if (jSONObject == null) {
            return false;
        }
        if (z11) {
            if (!jSONObject.has("BannerMPButtonColor")) {
                OTLogger.a(6, "OneTrust", "Downloaded data does not contain the required fields to render the UI. \nPlease publish the application to a version that matches the SDK version from the admin UI.");
                return true;
            }
        } else if (!jSONObject.has("IsIabEnabled") || !jSONObject.has("PCGrpDescType") || !jSONObject.has("BConsentText")) {
            OTLogger.a(6, "OneTrust", "Downloaded data does not contain the required fields to render the UI. \nPlease publish the application to a version that matches the SDK version from the admin UI.");
            return true;
        }
        return false;
    }

    public int a(Context context) {
        if (Build.VERSION.SDK_INT < 30) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            Objects.requireNonNull(context);
            ((Activity) context).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            return displayMetrics.heightPixels;
        }
        Objects.requireNonNull(context);
        WindowMetrics currentWindowMetrics = ((Activity) context).getWindowManager().getCurrentWindowMetrics();
        Insets insetsIgnoringVisibility = currentWindowMetrics.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.navigationBars() | WindowInsets.Type.displayCutout());
        int i11 = insetsIgnoringVisibility.right + insetsIgnoringVisibility.left;
        int i12 = insetsIgnoringVisibility.top + insetsIgnoringVisibility.bottom;
        Rect bounds = currentWindowMetrics.getBounds();
        return new Size(bounds.width() - i11, bounds.height() - i12).getHeight();
    }

    @NonNull
    public View c(@NonNull Context context, @NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, int i11) {
        return new c.b().w(context) ? layoutInflater.cloneInContext(new androidx.appcompat.view.c(context, ry.g.f66702b)).inflate(i11, viewGroup, false) : layoutInflater.inflate(i11, viewGroup, false);
    }

    @NonNull
    public String d(long j11, @NonNull JSONObject jSONObject) {
        String string;
        StringBuilder sb2;
        String strOptString;
        if (j11 <= 0) {
            return "0 " + jSONObject.optString("PCenterVendorListLifespanDays");
        }
        int i11 = (int) (j11 / 2629746);
        int i12 = ((int) (j11 % 2629746)) / 86400;
        String str = "";
        if (i11 != 0) {
            if (i11 != 1) {
                sb2 = new StringBuilder();
                sb2.append(i11);
                sb2.append(" ");
                strOptString = jSONObject.optString("PCenterVendorListLifespanMonths");
            } else {
                sb2 = new StringBuilder();
                sb2.append(i11);
                sb2.append(" ");
                strOptString = jSONObject.optString("PCenterVendorListLifespanMonth");
            }
            sb2.append(strOptString);
            string = sb2.toString();
        } else {
            string = "";
        }
        if (i12 == 0) {
            boolean z11 = i11 == 0;
            String str2 = "0 " + jSONObject.optString("PCenterVendorListLifespanDays");
            if (z11) {
                str = str2;
            }
        } else if (i12 != 1) {
            if (30 != i12) {
                str = i12 + " " + jSONObject.optString("PCenterVendorListLifespanDays");
            }
            if (30 == i12) {
                int i13 = i11 + 1;
                string = i13 + " " + (i13 == 1 ? jSONObject.optString("PCenterVendorListLifespanMonth") : jSONObject.optString("PCenterVendorListLifespanMonths"));
            }
        } else {
            str = i12 + " " + jSONObject.optString("PCenterVendorListLifespanDay");
        }
        return string + " " + str;
    }

    @NonNull
    public String f(@NonNull JSONObject jSONObject) {
        String strOptString = jSONObject.optString("GroupNameMobile");
        return c.b.n(strOptString) ? jSONObject.optString("GroupName") : strOptString;
    }

    @NonNull
    public String g(@NonNull s.c cVar, @NonNull String str) {
        return !c.b.n(cVar.f66730c) ? cVar.f66730c : str;
    }

    public void i(@NonNull Context context, @NonNull TextView textView, String str) {
        if (str == null || c.b.n(str)) {
            OTLogger.a(3, "UIUtils", "renderHtmlText called with 'null' text content.");
            return;
        }
        if (!Pattern.compile(".*\\<[^>]+>.*", 32).matcher(str).matches()) {
            textView.setText(str);
            return;
        }
        OTLogger.a(3, "UIUtils", "Rendering html content");
        Spanned spannedFromHtml = Html.fromHtml(str, 0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannedFromHtml);
        for (URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, spannedFromHtml.length(), URLSpan.class)) {
            spannableStringBuilder.setSpan(new e(this, context, uRLSpan), spannableStringBuilder.getSpanStart(uRLSpan), spannableStringBuilder.getSpanEnd(uRLSpan), spannableStringBuilder.getSpanFlags(uRLSpan));
            spannableStringBuilder.removeSpan(uRLSpan);
        }
        textView.setText(spannableStringBuilder);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public void j(@NonNull Context context, @NonNull SwitchCompat switchCompat, String str, String str2) {
        if (c.b.n(str)) {
            switchCompat.getTrackDrawable().setTint(b7.a.d(context, ry.a.f66434e));
        } else {
            switchCompat.getTrackDrawable().setTint(Color.parseColor(str));
        }
        if (c.b.n(str2)) {
            switchCompat.getThumbDrawable().setTint(b7.a.d(context, ry.a.f66432c));
        } else {
            switchCompat.getThumbDrawable().setTint(Color.parseColor(str2));
        }
    }

    public void k(Context context, com.google.android.material.bottomsheet.a aVar) {
        if (context != null && aVar == null) {
            OTLogger.a(3, "UIUtils", "setupFullHeight: null instance found, recreating bottomSheetDialog");
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0);
            String str = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            String string = sharedPreferences.getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
            if (!c.b.n(string)) {
                str = string;
            }
            aVar = str.equals(OTThemeConstants.OT_SDK_UI_THEME) ? new com.google.android.material.bottomsheet.a(context, ry.g.f66701a) : new com.google.android.material.bottomsheet.a(context);
        }
        FrameLayout frameLayout = (FrameLayout) aVar.findViewById(ry.d.Y0);
        if (frameLayout != null) {
            BottomSheetBehavior bottomSheetBehaviorQ0 = BottomSheetBehavior.q0(frameLayout);
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            int iA = a(context);
            if (layoutParams != null) {
                layoutParams.height = iA;
            }
            frameLayout.setLayoutParams(layoutParams);
            bottomSheetBehaviorQ0.Z0(3);
            bottomSheetBehaviorQ0.U0(a(context));
        }
    }

    public void m(@NonNull View view, @NonNull Context context) {
        if (Build.VERSION.SDK_INT < 28) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
            layoutParams.setMargins(0, 0, 0, 60);
            view.setLayoutParams(layoutParams);
            return;
        }
        Objects.requireNonNull(context);
        View decorView = ((Activity) context).getWindow().getDecorView();
        if ((decorView.getRootWindowInsets() != null ? decorView.getRootWindowInsets().getDisplayCutout() : null) != null) {
            OTLogger.a(5, "UIUtils", "Device is notch enabled");
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) view.getLayoutParams();
            layoutParams2.setMargins(0, 0, 0, 50);
            view.setLayoutParams(layoutParams2);
            return;
        }
        OTLogger.a(5, "UIUtils", "Device is not notch enabled");
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) view.getLayoutParams();
        layoutParams3.setMargins(0, 0, 0, 70);
        view.setLayoutParams(layoutParams3);
    }

    public void o(@NonNull Button button, @NonNull m mVar, OTConfiguration oTConfiguration) {
        Typeface typeface;
        Typeface otTypeFaceMap;
        String str = mVar.f66791d;
        if (!c.b.n(str) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) != null) {
            button.setTypeface(otTypeFaceMap);
            return;
        }
        int style = mVar.f66790c;
        if (style == -1 && (typeface = button.getTypeface()) != null) {
            style = typeface.getStyle();
        }
        button.setTypeface(!c.b.n(mVar.f66788a) ? Typeface.create(mVar.f66788a, style) : Typeface.create(button.getTypeface(), style));
    }

    public void r(@NonNull TextView textView, @NonNull m mVar, OTConfiguration oTConfiguration) {
        Typeface typeface;
        Typeface otTypeFaceMap;
        String str = mVar.f66791d;
        if (!c.b.n(str) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) != null) {
            textView.setTypeface(otTypeFaceMap);
            return;
        }
        int style = mVar.f66790c;
        if (style == -1 && (typeface = textView.getTypeface()) != null) {
            style = typeface.getStyle();
        }
        textView.setTypeface(!c.b.n(mVar.f66788a) ? Typeface.create(mVar.f66788a, style) : Typeface.create(textView.getTypeface(), style));
    }

    public void s(@NonNull e.b bVar, e.a aVar) {
        if (aVar != null) {
            aVar.a(bVar);
        } else {
            OTLogger.a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
    }
}
