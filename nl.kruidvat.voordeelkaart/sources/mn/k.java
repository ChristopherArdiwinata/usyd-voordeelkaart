package mn;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: LruPoolStrategy.java */
/* JADX INFO: loaded from: classes3.dex */
interface k {
    String a(Bitmap bitmap);

    String b(int i11, int i12, Bitmap.Config config);

    void c(Bitmap bitmap);

    Bitmap d(int i11, int i12, Bitmap.Config config);

    int e(Bitmap bitmap);

    Bitmap removeLast();
}
