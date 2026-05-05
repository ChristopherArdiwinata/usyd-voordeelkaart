package jz;

import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfImage;
import com.ovolab.aswgandalf.model.GandalfThumbnail;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import oz.GandalfUIImage;

/* JADX INFO: compiled from: GandalfImageMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfImage;", "Loz/d;", "a", "(Lcom/ovolab/aswgandalf/model/GandalfImage;)Loz/d;", "Lcom/ovolab/aswgandalf/model/GandalfThumbnail;", "b", "(Lcom/ovolab/aswgandalf/model/GandalfThumbnail;)Loz/d;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {
    public static final GandalfUIImage a(GandalfImage gandalfImage) {
        s.i(gandalfImage, "<this>");
        return new GandalfUIImage(gandalfImage.getCode(), gandalfImage.getMime(), gandalfImage.getAltText(), gandalfImage.getDescription(), gandalfImage.getUrl(), gandalfImage.getDownloadUrl());
    }

    public static final GandalfUIImage b(GandalfThumbnail gandalfThumbnail) {
        s.i(gandalfThumbnail, "<this>");
        return new GandalfUIImage(null, null, null, null, gandalfThumbnail.getThumbnail(), null);
    }
}
