package com.ovolab.asw.consumer2.network.extension;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.ImageFormat;
import com.ovolab.asw.consumer2.network.model.ImageResource;
import com.ovolab.asw.consumer2.network.model.ImageType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ImageResourceExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u001a\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002\u001a\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002\u001a%\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002*\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\b\u001a\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00030\u0002\u001a\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00030\u0002\u001a\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002\u001a\u0012\u0010\f\u001a\u0004\u0018\u00010\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002¨\u0006\r"}, d2 = {"getPrimaryImageOrNull", "", "", "Lcom/ovolab/asw/consumer2/network/model/ImageResource;", "getPLPImageOrNull", "getZoomImagesUrlOrNull", "imageIndex", "", "(Ljava/util/List;Ljava/lang/Integer;)Ljava/util/List;", "getGalleryImagesOrNull", "getGalleryImagesListOrNull", "getPrimaryThumbnailImageUrlOrNull", "getPrimaryListImageUrlOrNull", "network_appRelease"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ImageResourceExtKt {
    public static final List<ImageResource> getGalleryImagesListOrNull(List<ImageResource> list) {
        s.i(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            ImageResource imageResource = (ImageResource) obj;
            if (imageResource.getFormat() == ImageFormat.LIST && imageResource.getImageType() == ImageType.GALLERY) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final List<ImageResource> getGalleryImagesOrNull(List<ImageResource> list) {
        s.i(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            ImageResource imageResource = (ImageResource) obj;
            if (imageResource.getFormat() == ImageFormat.PRODUCT && imageResource.getImageType() == ImageType.GALLERY) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final String getPLPImageOrNull(List<ImageResource> list) {
        Object next;
        s.i(list, "<this>");
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            ImageResource imageResource = (ImageResource) next;
            if (imageResource.getFormat() == ImageFormat.PLP && imageResource.getImageType() == ImageType.PRIMARY) {
                break;
            }
        }
        ImageResource imageResource2 = (ImageResource) next;
        if (imageResource2 != null) {
            return imageResource2.getUrl();
        }
        return null;
    }

    public static final String getPrimaryImageOrNull(List<ImageResource> list) {
        Object next;
        s.i(list, "<this>");
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            ImageResource imageResource = (ImageResource) next;
            if (imageResource.getFormat() == ImageFormat.PRODUCT && imageResource.getImageType() == ImageType.PRIMARY) {
                break;
            }
        }
        ImageResource imageResource2 = (ImageResource) next;
        if (imageResource2 != null) {
            return imageResource2.getUrl();
        }
        return null;
    }

    public static final String getPrimaryListImageUrlOrNull(List<ImageResource> list) {
        Object next;
        s.i(list, "<this>");
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            ImageResource imageResource = (ImageResource) next;
            if (imageResource.getFormat() == ImageFormat.LIST && imageResource.getImageType() == ImageType.PRIMARY) {
                break;
            }
        }
        ImageResource imageResource2 = (ImageResource) next;
        if (imageResource2 != null) {
            return imageResource2.getUrl();
        }
        return null;
    }

    public static final String getPrimaryThumbnailImageUrlOrNull(List<ImageResource> list) {
        Object next;
        s.i(list, "<this>");
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            ImageResource imageResource = (ImageResource) next;
            if (imageResource.getFormat() == ImageFormat.THUMBNAIL && imageResource.getImageType() == ImageType.PRIMARY) {
                break;
            }
        }
        ImageResource imageResource2 = (ImageResource) next;
        if (imageResource2 != null) {
            return imageResource2.getUrl();
        }
        return null;
    }

    public static final List<String> getZoomImagesUrlOrNull(List<ImageResource> list, Integer num) {
        s.i(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((ImageResource) obj).getFormat() == ImageFormat.ZOOM) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String url = ((ImageResource) it.next()).getUrl();
            if (url != null) {
                arrayList2.add(url);
            }
        }
        Collections.rotate(arrayList2, num != null ? -num.intValue() : 0);
        return arrayList2;
    }
}
