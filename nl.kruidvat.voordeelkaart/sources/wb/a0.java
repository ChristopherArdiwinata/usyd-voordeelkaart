package wb;

import ac.e;
import ac.z;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import cc.a;
import cc.b;
import cc.f;
import cc.h;
import cc.n;
import com.adyen.threeds2.R;
import f70.v0;
import kotlin.Metadata;
import kotlin.jvm.internal.o0;
import lc.ImageRequest;
import wb.h;
import wb.w;

/* JADX INFO: compiled from: RealImageLoader.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a%\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\u000e\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0010\u001a\u00020\u0002*\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Llc/f;", "request", "", "d", "(Llc/f;)Z", "Lf70/v0;", "Llc/i;", "job", "Llc/d;", "c", "(Llc/f;Lf70/v0;)Llc/d;", "Lwb/h$a;", "Lwb/w$a;", "options", "a", "(Lwb/h$a;Lwb/w$a;)Lwb/h$a;", "b", "(Lwb/w$a;)Z", "coil-core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a0 {
    public static final h.a a(h.a aVar, w.Options options) {
        aVar.k(new fc.a(), o0.c(Uri.class));
        aVar.k(new fc.e(), o0.c(Integer.class));
        aVar.j(new ec.a(), o0.c(h0.class));
        aVar.h(new a.C0200a(), o0.c(h0.class));
        aVar.h(new f.a(), o0.c(h0.class));
        aVar.h(new n.a(), o0.c(h0.class));
        aVar.h(new h.a(), o0.c(Drawable.class));
        aVar.h(new b.a(), o0.c(Bitmap.class));
        o70.h hVarB = o70.l.b(u.b(options), 0, 2, null);
        if (b(options)) {
            aVar.g(new z.a(hVarB));
        }
        aVar.g(new e.c(hVarB, u.a(options)));
        return aVar;
    }

    private static final boolean b(w.Options options) {
        return Build.VERSION.SDK_INT >= 29 && u.c(options) && kotlin.jvm.internal.s.e(u.a(options), ac.q.f1517c);
    }

    public static final lc.d c(ImageRequest imageRequest, v0<? extends lc.i> v0Var) {
        return imageRequest.getTarget() instanceof pc.b ? lc.u.a(((pc.b) imageRequest.getTarget()).getView()).b(v0Var) : new lc.l(v0Var);
    }

    public static final boolean d(ImageRequest imageRequest) {
        return (imageRequest.getTarget() instanceof pc.b) || (imageRequest.getSizeResolver() instanceof mc.k) || lc.h.j(imageRequest) != null;
    }
}
