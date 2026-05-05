package xb;

import android.content.Context;
import android.graphics.Canvas;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import v4.f0;
import v4.l1;
import v4.o0;
import wb.BitmapImage;
import wb.DrawableImage;

/* JADX INFO: compiled from: ImagePainter.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b\"\u001c\u0010\u000e\u001a\u00060\nj\u0002`\u000b*\u00020\t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lwb/n;", "Landroid/content/Context;", "Lcoil3/PlatformContext;", "context", "Lv4/y2;", "filterQuality", "Lz4/c;", "a", "(Lwb/n;Landroid/content/Context;I)Lz4/c;", "Lv4/l1;", "Landroid/graphics/Canvas;", "Landroidx/compose/ui/graphics/NativeCanvas;", "c", "(Lv4/l1;)Landroid/graphics/Canvas;", "nativeCanvas", "coil-compose-core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n {
    public static final z4.c a(wb.n nVar, Context context, int i11) {
        return nVar instanceof BitmapImage ? z4.b.b(o0.c(((BitmapImage) nVar).getBitmap()), 0L, 0L, i11, 6, null) : nVar instanceof DrawableImage ? new kp.b(wb.v.a(nVar, context.getResources()).mutate()) : new m(nVar);
    }

    public static /* synthetic */ z4.c b(wb.n nVar, Context context, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = x4.f.INSTANCE.b();
        }
        return a(nVar, context, i11);
    }

    public static final Canvas c(l1 l1Var) {
        return f0.d(l1Var);
    }
}
