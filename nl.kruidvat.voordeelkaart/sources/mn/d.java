package mn;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: BitmapPool.java */
/* JADX INFO: loaded from: classes3.dex */
public interface d {
    void a(int i11);

    void b();

    void c(Bitmap bitmap);

    @NonNull
    Bitmap d(int i11, int i12, Bitmap.Config config);

    @NonNull
    Bitmap e(int i11, int i12, Bitmap.Config config);
}
