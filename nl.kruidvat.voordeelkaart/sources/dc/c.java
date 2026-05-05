package dc;

import android.graphics.Bitmap;
import com.adyen.threeds2.R;
import com.modiface.mfecommon.utils.h;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o0;
import lc.Options;
import sc.h0;
import sc.t;
import wb.BitmapImage;
import wb.n;
import wb.v;

/* JADX INFO: compiled from: EngineInterceptor.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lwb/n;", "image", "Llc/m;", "options", "", "Lqc/a;", "transformations", "Lsc/t;", "logger", "Landroid/graphics/Bitmap;", "a", "(Lwb/n;Llc/m;Ljava/util/List;Lsc/t;)Landroid/graphics/Bitmap;", "coil-core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {
    public static final Bitmap a(n nVar, Options options, List<? extends qc.a> list, t tVar) {
        if (nVar instanceof BitmapImage) {
            Bitmap bitmap = ((BitmapImage) nVar).getBitmap();
            Bitmap.Config configC = sc.b.c(bitmap);
            if (kotlin.collections.n.d0(h0.f(), configC)) {
                return bitmap;
            }
            if (tVar != null) {
                t.a aVar = t.a.Info;
                if (tVar.a().compareTo(aVar) <= 0) {
                    tVar.b("EngineInterceptor", aVar, "Converting bitmap with config " + configC + " to apply transformations: " + list + h.f20778d, null);
                }
            }
        } else if (tVar != null) {
            t.a aVar2 = t.a.Info;
            if (tVar.a().compareTo(aVar2) <= 0) {
                tVar.b("EngineInterceptor", aVar2, "Converting image of type " + o0.c(nVar.getClass()).t() + " to apply transformations: " + list + h.f20778d, null);
            }
        }
        return sc.h.f68803a.a(v.a(nVar, options.getContext().getResources()), lc.h.g(options), options.getSize(), options.getScale(), options.getPrecision() == mc.c.INEXACT);
    }
}
