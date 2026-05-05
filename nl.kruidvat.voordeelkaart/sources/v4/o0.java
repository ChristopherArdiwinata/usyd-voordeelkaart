package v4;

import android.graphics.Bitmap;
import android.os.Build;
import android.util.DisplayMetrics;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import v4.g3;

/* JADX INFO: compiled from: AndroidImageBitmap.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a7\u0010\r\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0011\u0010\u000f\u001a\u00020\u0000*\u00020\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0012\u001a\u00020\u0011*\u00020\u0007H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0014\u001a\u00020\u0007*\u00020\u0011H\u0000¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroid/graphics/Bitmap;", "Lv4/f3;", "c", "(Landroid/graphics/Bitmap;)Lv4/f3;", "", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "Lv4/g3;", "config", "", "hasAlpha", "Lw4/c;", "colorSpace", "a", "(IIIZLw4/c;)Lv4/f3;", "b", "(Lv4/f3;)Landroid/graphics/Bitmap;", "Landroid/graphics/Bitmap$Config;", "d", "(I)Landroid/graphics/Bitmap$Config;", "e", "(Landroid/graphics/Bitmap$Config;)I", "ui-graphics"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o0 {
    public static final f3 a(int i11, int i12, int i13, boolean z11, w4.c cVar) {
        Bitmap bitmapCreateBitmap;
        Bitmap.Config configD = d(i13);
        if (Build.VERSION.SDK_INT >= 26) {
            bitmapCreateBitmap = a1.a(i11, i12, i13, z11, cVar);
        } else {
            bitmapCreateBitmap = Bitmap.createBitmap((DisplayMetrics) null, i11, i12, configD);
            bitmapCreateBitmap.setHasAlpha(z11);
        }
        return new l0(bitmapCreateBitmap);
    }

    public static final Bitmap b(f3 f3Var) {
        if (f3Var instanceof l0) {
            return ((l0) f3Var).getBitmap();
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Bitmap");
    }

    public static final f3 c(Bitmap bitmap) {
        return new l0(bitmap);
    }

    public static final Bitmap.Config d(int i11) {
        g3.Companion companion = g3.INSTANCE;
        if (g3.i(i11, companion.b())) {
            return Bitmap.Config.ARGB_8888;
        }
        if (g3.i(i11, companion.a())) {
            return Bitmap.Config.ALPHA_8;
        }
        if (g3.i(i11, companion.e())) {
            return Bitmap.Config.RGB_565;
        }
        int i12 = Build.VERSION.SDK_INT;
        return (i12 < 26 || !g3.i(i11, companion.c())) ? (i12 < 26 || !g3.i(i11, companion.d())) ? Bitmap.Config.ARGB_8888 : Bitmap.Config.HARDWARE : Bitmap.Config.RGBA_F16;
    }

    public static final int e(Bitmap.Config config) {
        if (config == Bitmap.Config.ALPHA_8) {
            return g3.INSTANCE.a();
        }
        if (config == Bitmap.Config.RGB_565) {
            return g3.INSTANCE.e();
        }
        if (config == Bitmap.Config.ARGB_4444) {
            return g3.INSTANCE.b();
        }
        int i11 = Build.VERSION.SDK_INT;
        return (i11 < 26 || config != Bitmap.Config.RGBA_F16) ? (i11 < 26 || config != Bitmap.Config.HARDWARE) ? g3.INSTANCE.b() : g3.INSTANCE.d() : g3.INSTANCE.c();
    }
}
