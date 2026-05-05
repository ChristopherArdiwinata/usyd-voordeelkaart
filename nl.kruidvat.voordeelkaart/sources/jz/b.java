package jz;

import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfBrand;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import oz.GandalfUIBrand;

/* JADX INFO: compiled from: GandalfBrandMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfBrand;", "Loz/b;", "a", "(Lcom/ovolab/aswgandalf/model/GandalfBrand;)Loz/b;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {
    public static final GandalfUIBrand a(GandalfBrand gandalfBrand) {
        s.i(gandalfBrand, "<this>");
        return new GandalfUIBrand(gandalfBrand.getCode(), gandalfBrand.getName(), gandalfBrand.getBrandUrl());
    }
}
