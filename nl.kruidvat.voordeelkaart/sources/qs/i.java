package qs;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.NonNull;
import com.google.android.material.internal.z;

/* JADX INFO: compiled from: MaterialShapeUtils.java */
/* JADX INFO: loaded from: classes4.dex */
public class i {
    @NonNull
    static e a(int i11) {
        return i11 != 0 ? i11 != 1 ? b() : new f() : new k();
    }

    @NonNull
    static e b() {
        return new k();
    }

    @NonNull
    static g c() {
        return new g();
    }

    public static void d(@NonNull View view, float f11) {
        Drawable background = view.getBackground();
        if (background instanceof h) {
            ((h) background).h0(f11);
        }
    }

    public static void e(@NonNull View view) {
        Drawable background = view.getBackground();
        if (background instanceof h) {
            f(view, (h) background);
        }
    }

    public static void f(@NonNull View view, @NonNull h hVar) {
        if (hVar.Y()) {
            hVar.n0(z.j(view));
        }
    }
}
