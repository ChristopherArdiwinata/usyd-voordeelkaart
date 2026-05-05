package androidx.appcompat.view;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import h0.j;

/* JADX INFO: compiled from: ActionBarPolicy.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f2907a;

    private a(Context context) {
        this.f2907a = context;
    }

    public static a b(Context context) {
        return new a(context);
    }

    public boolean a() {
        return this.f2907a.getApplicationInfo().targetSdkVersion < 14;
    }

    public int c() {
        return this.f2907a.getResources().getDisplayMetrics().widthPixels / 2;
    }

    public int d() {
        Configuration configuration = this.f2907a.getResources().getConfiguration();
        int i11 = configuration.screenWidthDp;
        int i12 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i11 > 600) {
            return 5;
        }
        if (i11 > 960 && i12 > 720) {
            return 5;
        }
        if (i11 > 720 && i12 > 960) {
            return 5;
        }
        if (i11 >= 500) {
            return 4;
        }
        if (i11 > 640 && i12 > 480) {
            return 4;
        }
        if (i11 <= 480 || i12 <= 640) {
            return i11 >= 360 ? 3 : 2;
        }
        return 4;
    }

    public int e() {
        return this.f2907a.getResources().getDimensionPixelSize(h0.d.f33140b);
    }

    public int f() {
        TypedArray typedArrayObtainStyledAttributes = this.f2907a.obtainStyledAttributes(null, j.f33247a, h0.a.f33106c, 0);
        int layoutDimension = typedArrayObtainStyledAttributes.getLayoutDimension(j.f33298j, 0);
        Resources resources = this.f2907a.getResources();
        if (!g()) {
            layoutDimension = Math.min(layoutDimension, resources.getDimensionPixelSize(h0.d.f33139a));
        }
        typedArrayObtainStyledAttributes.recycle();
        return layoutDimension;
    }

    public boolean g() {
        return this.f2907a.getResources().getBoolean(h0.b.f33130a);
    }

    public boolean h() {
        return true;
    }
}
