package m8;

import android.content.res.Resources;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.OTCCPAGeolocationConstants;
import d8.t;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: Padding.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a(\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001c\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0001ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0016\u0010\n\u001a\u00020\t*\u00020\u0001H\u0002ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a!\u0010\u0010\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0012"}, d2 = {"Ld8/t;", "Ll6/i;", "horizontal", "vertical", "c", "(Ld8/t;FF)Ld8/t;", OTCCPAGeolocationConstants.ALL, "b", "(Ld8/t;F)Ld8/t;", "Lm8/k;", "e", "(F)Lm8/k;", "", "", "Landroid/content/res/Resources;", "resources", "d", "(Ljava/util/List;Landroid/content/res/Resources;)F", "glance_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m {
    public static final t b(t tVar, float f11) {
        PaddingDimension paddingDimensionE = e(f11);
        return tVar.a(new PaddingModifier(null, paddingDimensionE, paddingDimensionE, null, paddingDimensionE, paddingDimensionE, 9, null));
    }

    public static final t c(t tVar, float f11, float f12) {
        return tVar.a(new PaddingModifier(null, e(f11), e(f12), null, e(f11), e(f12), 9, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float d(List<Integer> list, Resources resources) {
        float fJ = l6.i.j(0);
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            fJ = l6.i.j(fJ + l6.i.j(resources.getDimension(((Number) it.next()).intValue()) / resources.getDisplayMetrics().density));
        }
        return fJ;
    }

    private static final PaddingDimension e(float f11) {
        return new PaddingDimension(f11, null, 2, null);
    }
}
