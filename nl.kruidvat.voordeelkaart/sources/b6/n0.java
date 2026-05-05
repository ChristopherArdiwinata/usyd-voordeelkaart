package b6;

import android.content.Context;
import android.os.Build;
import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: PlatformFontVariationSettings.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\n\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\f\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lb6/d0;", "Ll6/e;", "density", "", "weightAdjustment", "", "e", "(Lb6/d0;Ll6/e;I)Ljava/lang/String;", "Landroid/content/Context;", "context", "c", "(Landroid/content/Context;)I", "d", "(Lb6/d0;Landroid/content/Context;)Ljava/lang/String;", "", "b", "(F)F", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n0 {
    private static final float b(float f11) {
        return f40.k.m(f11, 1.0f, 1000.0f);
    }

    public static final int c(Context context) {
        if (context == null || Build.VERSION.SDK_INT < 31 || context.getResources().getConfiguration().fontWeightAdjustment == Integer.MAX_VALUE) {
            return 0;
        }
        return context.getResources().getConfiguration().fontWeightAdjustment;
    }

    public static final String d(d0 d0Var, Context context) {
        return e(d0Var, l6.a.a(context), c(context));
    }

    public static final String e(d0 d0Var, final l6.e eVar, int i11) {
        boolean z11;
        float fB;
        if (i11 == 0) {
            return n6.b.e(d0Var.a(), null, null, null, 0, null, new z30.l() { // from class: b6.m0
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return n0.f(eVar, (c0) obj);
                }
            }, 31, null);
        }
        List<c0> listA = d0Var.a();
        int size = listA.size();
        int i12 = 0;
        String str = "";
        boolean z12 = false;
        while (i12 < size) {
            c0 c0Var = listA.get(i12);
            if (kotlin.jvm.internal.s.e(c0Var.c(), "wght")) {
                fB = b(c0Var.b(eVar) + i11);
                z11 = true;
            } else {
                z11 = z12;
                fB = c0Var.b(eVar);
            }
            if (i12 != 0) {
                str = str + ',';
            }
            str = str + '\'' + c0Var.c() + "' " + fB;
            i12++;
            z12 = z11;
        }
        if (z12) {
            return str;
        }
        float fB2 = b(i11 + 400.0f);
        if (!d0Var.a().isEmpty()) {
            str = str + ',';
        }
        return str + "'wght' " + fB2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence f(l6.e eVar, c0 c0Var) {
        return '\'' + c0Var.c() + "' " + c0Var.b(eVar);
    }
}
