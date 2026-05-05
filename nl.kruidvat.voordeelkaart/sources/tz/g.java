package tz;

import android.graphics.Color;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.ImageFormat;
import com.ovolab.asw.consumer2.network.model.ImageResource;
import com.ovolab.asw.consumer2.network.model.ImageType;
import com.ovolab.asw.consumer2.network.model.product.Product;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import v4.t1;
import x60.r;

/* JADX INFO: compiled from: GandalfUIProduct.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001aI\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001f\u0010\u0013\u001a\u00020\u0011*\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/Product;", "Ltz/d;", "d", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;)Ltz/d;", "Lcom/ovolab/asw/consumer2/network/model/ImageFormat;", "format", "Lcom/ovolab/asw/consumer2/network/model/ImageType;", "type", "fallback", "", "allImagesFallback", "ignoreTypeFallback", "", "Lcom/ovolab/asw/consumer2/network/model/ImageResource;", "a", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;Lcom/ovolab/asw/consumer2/network/model/ImageFormat;Lcom/ovolab/asw/consumer2/network/model/ImageType;Lcom/ovolab/asw/consumer2/network/model/ImageFormat;ZZ)Ljava/util/List;", "", "Lv4/r1;", "default", "c", "(Ljava/lang/String;J)J", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g {
    private static final List<ImageResource> a(Product product, ImageFormat imageFormat, ImageType imageType, ImageFormat imageFormat2, boolean z11, boolean z12) {
        ArrayList arrayList;
        List<ImageResource> images = product.getImages();
        if (images != null) {
            arrayList = new ArrayList();
            for (Object obj : images) {
                if (((ImageResource) obj).getFormat() == imageFormat) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (((ImageResource) obj2).getImageType() == imageType) {
                    arrayList2.add(obj2);
                }
            }
            arrayList2.isEmpty();
        } else {
            arrayList = null;
        }
        if ((arrayList == null || arrayList.isEmpty()) && imageFormat2 != null) {
            return b(product, imageFormat2, imageType, null, z11, false, 16, null);
        }
        if (!z11 || (arrayList != null && !arrayList.isEmpty())) {
            return arrayList == null ? u.n() : arrayList;
        }
        List<ImageResource> images2 = product.getImages();
        return images2 == null ? u.n() : images2;
    }

    static /* synthetic */ List b(Product product, ImageFormat imageFormat, ImageType imageType, ImageFormat imageFormat2, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            imageFormat2 = null;
        }
        ImageFormat imageFormat3 = imageFormat2;
        if ((i11 & 8) != 0) {
            z11 = true;
        }
        boolean z13 = z11;
        if ((i11 & 16) != 0) {
            z12 = false;
        }
        return a(product, imageFormat, imageType, imageFormat3, z13, z12);
    }

    private static final long c(String str, long j11) {
        if (str != null && !r.q0(str)) {
            if (!r.V(str, "#", false, 2, null)) {
                str = '#' + str;
            }
            try {
                return t1.b(Color.parseColor(str));
            } catch (Throwable unused) {
            }
        }
        return j11;
    }

    /* JADX WARN: Removed duplicated region for block: B:154:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02a3 A[PHI: r6
      0x02a3: PHI (r6v10 java.lang.String) = (r6v9 java.lang.String), (r6v54 java.lang.String) binds: [B:188:0x028b, B:195:0x029f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x04ab  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x04bb  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x04cd  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x04f7  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x051e  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x053a  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0546  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0552  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0561  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0568  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x013f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final tz.GandalfUIProduct d(com.ovolab.asw.consumer2.network.model.product.Product r73) {
        /*
            Method dump skipped, instruction units count: 1469
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tz.g.d(com.ovolab.asw.consumer2.network.model.product.Product):tz.d");
    }
}
