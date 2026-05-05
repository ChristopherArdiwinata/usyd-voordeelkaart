package as;

import android.graphics.Canvas;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: CanvasCompat.java */
/* JADX INFO: loaded from: classes4.dex */
public class a {
    public static int a(@NonNull Canvas canvas, float f11, float f12, float f13, float f14, int i11) {
        return canvas.saveLayerAlpha(f11, f12, f13, f14, i11);
    }
}
