package o;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import s.q;
import s.x;

/* JADX INFO: loaded from: classes.dex */
public class d {
    public static int a(int i11, @NonNull KeyEvent keyEvent) {
        if (keyEvent.getAction() != 0) {
            return 20;
        }
        if (i11 == 4) {
            return 23;
        }
        if (i11 == 61) {
            return 22;
        }
        if (i11 == 66) {
            return 21;
        }
        switch (i11) {
        }
        return 20;
    }

    @NonNull
    public static GradientDrawable b(boolean z11, String str, String str2, String str3, String str4, @NonNull ImageView imageView) {
        float f11;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setCornerRadius(Float.parseFloat("3"));
        if (z11) {
            gradientDrawable.setStroke(Integer.parseInt("2"), k(str));
            gradientDrawable.setColor(k(str2));
            f11 = 6.0f;
        } else {
            gradientDrawable.setStroke(Integer.parseInt("2"), k(str3));
            gradientDrawable.setColor(k(str4));
            f11 = 0.0f;
        }
        imageView.setElevation(f11);
        return gradientDrawable;
    }

    public static void e(@NonNull TextView textView, @NonNull String str) {
        for (Drawable drawable : textView.getCompoundDrawables()) {
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(k(str), PorterDuff.Mode.SRC_IN));
            }
        }
    }

    public static void f(@NonNull s.f fVar, @NonNull Button button) {
        button.setVisibility(fVar.d());
        button.setText(fVar.a());
        i(false, fVar, button);
    }

    public static void g(boolean z11, @NonNull Button button, @NonNull q.c cVar, String str, int i11, boolean z12) {
        String str2;
        String str3;
        String str4;
        x xVar = cVar.f62139i;
        s.f fVar = xVar.f66880y;
        q qVar = xVar.B;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(i11);
        gradientDrawable.setCornerRadius(Float.parseFloat(str));
        if (z11) {
            str2 = fVar.f66776k;
            str3 = fVar.f66774i;
            str4 = fVar.f66775j;
            button.setElevation(6.0f);
        } else if (z12) {
            str4 = qVar.f66806f;
            str3 = qVar.f66805e;
            button.setElevation(0.0f);
            str2 = str4;
        } else {
            String str5 = fVar.f66769d;
            String str6 = fVar.f66767b;
            String strC = fVar.c();
            button.setElevation(0.0f);
            str2 = str5;
            str3 = str6;
            str4 = strC;
        }
        gradientDrawable.setStroke(Integer.parseInt("2"), k(str2));
        gradientDrawable.setColor(k(str3));
        button.setTextColor(k(str4));
        button.setElevation(6.0f);
        button.setBackground(gradientDrawable);
        button.setMinHeight(0);
        button.setMinimumHeight(0);
    }

    public static void h(boolean z11, @NonNull Button button, @NonNull s.f fVar) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(Float.parseFloat("3"));
        if (z11) {
            gradientDrawable.setStroke(Integer.parseInt("2"), k(fVar.f66776k));
            gradientDrawable.setColor(k(fVar.f66774i));
            button.setTextColor(k(fVar.f66775j));
            button.setElevation(6.0f);
        } else {
            gradientDrawable.setStroke(Integer.parseInt("2"), k(fVar.f66769d));
            gradientDrawable.setColor(k(fVar.f66767b));
            button.setTextColor(k(fVar.c()));
            button.setElevation(0.0f);
        }
        button.setBackground(gradientDrawable);
        button.setMinHeight(5);
        button.setMinimumHeight(5);
    }

    public static void i(boolean z11, @NonNull s.f fVar, @NonNull Button button) {
        button.setElevation(0.0f);
        if (fVar.c() != null) {
            button.setTextColor(k(fVar.c()));
        }
        button.getBackground().setTint(k(fVar.f66767b));
        if (c.b.n(fVar.f66769d)) {
            return;
        }
        h(z11, button, fVar);
    }

    public static void j(boolean z11, @NonNull s.f fVar, @NonNull ImageView imageView) {
        Drawable background;
        String str;
        if (z11) {
            imageView.getDrawable().setTint(k(fVar.f66775j));
            if (!c.b.n(fVar.f66769d)) {
                imageView.setBackground(b(true, fVar.f66776k, fVar.f66774i, fVar.f66769d, fVar.f66767b, imageView));
                return;
            } else {
                background = imageView.getBackground();
                str = fVar.f66774i;
            }
        } else {
            imageView.getDrawable().setTint(k(fVar.c()));
            if (!c.b.n(fVar.f66769d)) {
                imageView.setBackground(b(false, fVar.f66776k, fVar.f66774i, fVar.f66769d, fVar.f66767b, imageView));
                return;
            } else {
                background = imageView.getBackground();
                str = fVar.f66767b;
            }
        }
        background.setTint(k(str));
    }

    public static int k(String str) {
        if (c.b.n(str)) {
            return 0;
        }
        return Color.parseColor(str);
    }

    public static void l(boolean z11, Button button, s.f fVar) {
        if (z11) {
            button.setElevation(6.0f);
            if (!c.b.n(fVar.f66774i) && !c.b.n(fVar.f66775j)) {
                button.getBackground().setTint(k(fVar.f66774i));
                button.setTextColor(k(fVar.f66775j));
            }
        } else {
            button.setElevation(0.0f);
            button.getBackground().setTint(k(fVar.f66767b));
            button.setTextColor(k(fVar.c()));
        }
        if (c.b.n(fVar.f66769d)) {
            return;
        }
        h(z11, button, fVar);
    }

    @NonNull
    public String c(@NonNull String str) {
        try {
        } catch (Exception e11) {
            OTLogger.a(6, "TV Utils", "error on computing dark colors " + e11.getMessage());
        }
        String str2 = ((((double) Integer.valueOf(str.substring(1, 3), 16).intValue()) * 0.299d) + (((double) Integer.valueOf(str.substring(3, 5), 16).intValue()) * 0.587d)) + (((double) Integer.valueOf(str.substring(5, 7), 16).intValue()) * 0.114d) <= 90.0d ? "bb" : "F1";
        return str.substring(0, 1) + str2 + str.substring(1, str.length());
    }

    public void d(Activity activity, String str, String str2, s.f fVar) {
        if (activity == null || !w.b.i(activity, "TV Utils")) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        View viewInflate = activity.getLayoutInflater().inflate(ry.e.I, (ViewGroup) null);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(ry.d.f66630w6);
        TextView textView = (TextView) viewInflate.findViewById(ry.d.f66579q3);
        ImageView imageView = (ImageView) viewInflate.findViewById(ry.d.f66571p3);
        textView.setText(str2);
        String str3 = fVar.f66774i;
        String str4 = fVar.f66775j;
        if (!c.b.n(str3)) {
            linearLayout.setBackgroundColor(k(str3));
        }
        if (!c.b.n(str4)) {
            textView.setTextColor(k(str4));
        }
        f.x.s(str, activity, "#00000000", str4, imageView, true);
        builder.setView(viewInflate);
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setCancelable(true);
        alertDialogCreate.show();
        int dimensionPixelSize = activity.getResources().getDimensionPixelSize(ry.b.f66439d);
        int dimensionPixelSize2 = activity.getResources().getDimensionPixelSize(ry.b.f66442g);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.copyFrom(alertDialogCreate.getWindow().getAttributes());
        layoutParams.gravity = 49;
        layoutParams.x = dimensionPixelSize;
        layoutParams.y = dimensionPixelSize2;
        alertDialogCreate.getWindow().setAttributes(layoutParams);
        alertDialogCreate.getWindow().setLayout(activity.getResources().getDimensionPixelSize(ry.b.f66441f), activity.getResources().getDimensionPixelSize(ry.b.f66440e));
        Drawable background = alertDialogCreate.getWindow().getDecorView().getBackground();
        if (background != null) {
            background.setTint(k(str3));
        }
    }
}
