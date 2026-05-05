package nm;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import hm.c;
import hm.d0;
import java.io.IOException;
import java.util.Map;
import vm.e;
import vm.m;

/* JADX INFO: compiled from: ImageAssetManager.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f54912d = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f54913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f54914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, d0> f54915c;

    public b(Drawable.Callback callback, String str, c cVar, Map<String, d0> map) {
        if (TextUtils.isEmpty(str) || str.charAt(str.length() - 1) == '/') {
            this.f54914b = str;
        } else {
            this.f54914b = str + '/';
        }
        this.f54915c = map;
        d(cVar);
        if (callback instanceof View) {
            this.f54913a = ((View) callback).getContext().getApplicationContext();
        } else {
            this.f54913a = null;
        }
    }

    private Bitmap c(String str, Bitmap bitmap) {
        synchronized (f54912d) {
            this.f54915c.get(str).g(bitmap);
        }
        return bitmap;
    }

    public Bitmap a(String str) {
        d0 d0Var = this.f54915c.get(str);
        if (d0Var == null) {
            return null;
        }
        Bitmap bitmapB = d0Var.b();
        if (bitmapB != null) {
            return bitmapB;
        }
        Context context = this.f54913a;
        if (context == null) {
            return null;
        }
        String strC = d0Var.c();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        if (strC.startsWith("data:") && strC.indexOf("base64,") > 0) {
            try {
                byte[] bArrDecode = Base64.decode(strC.substring(strC.indexOf(44) + 1), 0);
                try {
                    Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                    if (bitmapDecodeByteArray != null) {
                        return c(str, m.l(bitmapDecodeByteArray, d0Var.f(), d0Var.d()));
                    }
                    e.c("Decoded image `" + str + "` is null.");
                    return null;
                } catch (IllegalArgumentException e11) {
                    e.d("Unable to decode image `" + str + "`.", e11);
                    return null;
                }
            } catch (IllegalArgumentException e12) {
                e.d("data URL did not have correct base64 format.", e12);
                return null;
            }
        }
        try {
            if (TextUtils.isEmpty(this.f54914b)) {
                throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
            }
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(context.getAssets().open(this.f54914b + strC), null, options);
                if (bitmapDecodeStream != null) {
                    return c(str, m.l(bitmapDecodeStream, d0Var.f(), d0Var.d()));
                }
                e.c("Decoded image `" + str + "` is null.");
                return null;
            } catch (IllegalArgumentException e13) {
                e.d("Unable to decode image `" + str + "`.", e13);
                return null;
            }
        } catch (IOException e14) {
            e.d("Unable to open asset.", e14);
            return null;
        }
    }

    public boolean b(Context context) {
        if (context == null) {
            return this.f54913a == null;
        }
        if (this.f54913a instanceof Application) {
            context = context.getApplicationContext();
        }
        return context == this.f54913a;
    }

    public void d(c cVar) {
    }
}
