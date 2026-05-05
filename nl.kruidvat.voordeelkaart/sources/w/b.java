package w;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.o;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.u;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;

/* JADX INFO: loaded from: classes.dex */
public class b {

    public class a extends androidx.core.view.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f82074a;

        public a(String str) {
            this.f82074a = str;
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.b(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(16, this.f82074a));
        }
    }

    public static void b(@NonNull Context context, @NonNull String str, ViewGroup viewGroup, int i11) {
        if (viewGroup != null) {
            TextView textView = new TextView(context);
            textView.setVisibility(0);
            textView.setHeight(0);
            textView.setWidth(0);
            textView.setText(str);
            viewGroup.addView(textView);
            ViewCompat.t0(textView, i11);
        }
    }

    public static void c(@NonNull View view, String str) {
        if (c.b.n(str)) {
            return;
        }
        view.setBackgroundColor(Color.parseColor(str));
    }

    public static void d(@NonNull CompoundButton compoundButton, int i11, int i12) {
        compoundButton.setButtonTintList(new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{i11, i12}));
    }

    public static void e(@NonNull TextView textView, String str) {
        ViewCompat.j0(textView, new a(str));
    }

    public static void f(@NonNull u uVar, @NonNull o oVar, @NonNull String str) {
        try {
            oVar.show(uVar.getSupportFragmentManager(), str);
        } catch (IllegalStateException e11) {
            OTLogger.a(3, "OneTrust", "Activity in illegal state to add a Banner fragment " + e11);
            if (uVar == null) {
                OTLogger.a(6, "OneTrust", "showUIOnForeground : Activity is null - " + str);
                return;
            }
            if (!uVar.isDestroyed()) {
                uVar.getLifecycle().a(new ty.a(oVar, uVar, str));
                return;
            }
            OTLogger.a(6, "OneTrust", "showUIOnForeground : Activity is destroyed - " + str);
        }
    }

    public static boolean g(int i11, KeyEvent keyEvent) {
        return i11 == 4 && keyEvent.getAction() == 1;
    }

    public static boolean h(@NonNull Context context) {
        if (!((AccessibilityManager) context.getSystemService("accessibility")).isEnabled()) {
            return false;
        }
        OTLogger.a(3, "OneTrust", "isAccessibilityEnabled - true");
        return true;
    }

    public static boolean i(Context context, String str) {
        if (context != null) {
            return true;
        }
        OTLogger.a(6, "OneTrust", "Context is null - " + str);
        return false;
    }

    public void a(Context context, com.google.android.material.bottomsheet.a aVar) {
        int i11;
        FrameLayout frameLayout = (FrameLayout) aVar.findViewById(ry.d.Y0);
        if (frameLayout != null) {
            BottomSheetBehavior bottomSheetBehaviorQ0 = BottomSheetBehavior.q0(frameLayout);
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            if (context == null) {
                i11 = 0;
            } else {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                ((Activity) context).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
                i11 = displayMetrics.heightPixels;
            }
            if (layoutParams != null) {
                layoutParams.height = (i11 * 2) / 3;
            }
            frameLayout.setLayoutParams(layoutParams);
            bottomSheetBehaviorQ0.Z0(3);
            bottomSheetBehaviorQ0.U0(frameLayout.getMeasuredHeight());
        }
    }
}
