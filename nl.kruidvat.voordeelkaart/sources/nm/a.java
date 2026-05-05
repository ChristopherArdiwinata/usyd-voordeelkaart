package nm;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashMap;
import java.util.Map;
import om.c;
import om.i;
import vm.e;

/* JADX INFO: compiled from: FontAssetManager.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AssetManager f54910d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i<String> f54907a = new i<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<i<String>, Typeface> f54908b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, Typeface> f54909c = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f54911e = ".ttf";

    public a(Drawable.Callback callback, hm.b bVar) {
        if (callback instanceof View) {
            this.f54910d = ((View) callback).getContext().getAssets();
        } else {
            e.c("LottieDrawable must be inside of a view for images to work.");
            this.f54910d = null;
        }
    }

    private Typeface a(c cVar) {
        String strA = cVar.a();
        Typeface typeface = this.f54909c.get(strA);
        if (typeface != null) {
            return typeface;
        }
        cVar.c();
        cVar.b();
        if (cVar.d() != null) {
            return cVar.d();
        }
        Typeface typefaceCreateFromAsset = Typeface.createFromAsset(this.f54910d, "fonts/" + strA + this.f54911e);
        this.f54909c.put(strA, typefaceCreateFromAsset);
        return typefaceCreateFromAsset;
    }

    private Typeface d(Typeface typeface, String str) {
        boolean zContains = str.contains("Italic");
        boolean zContains2 = str.contains("Bold");
        int i11 = (zContains && zContains2) ? 3 : zContains ? 2 : zContains2 ? 1 : 0;
        return typeface.getStyle() == i11 ? typeface : Typeface.create(typeface, i11);
    }

    public Typeface b(c cVar) {
        this.f54907a.b(cVar.a(), cVar.c());
        Typeface typeface = this.f54908b.get(this.f54907a);
        if (typeface != null) {
            return typeface;
        }
        Typeface typefaceD = d(a(cVar), cVar.c());
        this.f54908b.put(this.f54907a, typefaceD);
        return typefaceD;
    }

    public void c(String str) {
        this.f54911e = str;
    }
}
