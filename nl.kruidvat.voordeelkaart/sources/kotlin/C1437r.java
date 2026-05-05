package kotlin;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.ImageFormat;
import com.ovolab.asw.consumer2.network.model.ImageResource;
import com.ovolab.asw.consumer2.network.model.ImageType;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.product.TopPromotion;
import com.ovolab.asw.consumer2.network.model.product.VideoMedia;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: ca0.r, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ProductExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u001a\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003*\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\f\u001a\u0004\u0018\u00010\u000b*\u00020\u0000¢\u0006\u0004\b\f\u0010\r\"\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u0003*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/Product;", "Lcom/ovolab/asw/consumer2/network/model/ImageFormat;", "format", "", "d", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;Lcom/ovolab/asw/consumer2/network/model/ImageFormat;)Ljava/lang/String;", "a", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;)Ljava/lang/String;", "Lcom/ovolab/asw/consumer2/network/model/product/VideoMedia;", "c", "(Lcom/ovolab/asw/consumer2/network/model/product/VideoMedia;)Ljava/lang/String;", "", "e", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;)Ljava/lang/Integer;", "b", "productCode", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1437r {
    public static final String a(Product product) {
        ImageResource imageResource;
        s.i(product, "<this>");
        String strD = d(product, ImageFormat.PLP);
        if (strD != null || (strD = d(product, ImageFormat.PRODUCT)) != null) {
            return strD;
        }
        List<ImageResource> images = product.getImages();
        if (images == null || (imageResource = (ImageResource) u.u0(images)) == null) {
            return null;
        }
        return imageResource.getUrl();
    }

    public static final String b(Product product) {
        s.i(product, "<this>");
        String defaultSku = product.getDefaultSku();
        return defaultSku == null ? product.getCode() : defaultSku;
    }

    public static final String c(VideoMedia videoMedia) {
        if (videoMedia == null) {
            return null;
        }
        String source = videoMedia.getSource();
        if (s.e(source, "VIMEO")) {
            return "https://player.vimeo.com/video/" + videoMedia.getSourceID() + "?autoplay=1&loop=1&autopause=0";
        }
        if (!s.e(source, "YOUTUBE")) {
            return null;
        }
        return "https://www.youtube.com/embed/" + videoMedia.getSourceID() + "?autoplay=1";
    }

    public static final String d(Product product, ImageFormat format) {
        Object next;
        s.i(product, "<this>");
        s.i(format, "format");
        List<ImageResource> images = product.getImages();
        if (images != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : images) {
                if (((ImageResource) obj).getFormat() == format) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((ImageResource) next).getImageType() == ImageType.PRIMARY) {
                    break;
                }
            }
            ImageResource imageResource = (ImageResource) next;
            if (imageResource == null) {
                imageResource = (ImageResource) u.u0(arrayList);
            }
            if (imageResource != null) {
                return imageResource.getUrl();
            }
        }
        return null;
    }

    public static final Integer e(Product product) {
        Double pointsForRedemption;
        s.i(product, "<this>");
        TopPromotion topPromotion = product.getTopPromotion();
        if (topPromotion != null) {
            if (!s.e(topPromotion.getShop4Nop(), Boolean.TRUE)) {
                topPromotion = null;
            }
            if (topPromotion != null && (pointsForRedemption = topPromotion.getPointsForRedemption()) != null) {
                return Integer.valueOf((int) pointsForRedemption.doubleValue());
            }
        }
        return null;
    }
}
