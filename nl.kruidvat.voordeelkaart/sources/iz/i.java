package iz;

import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfBrand;
import com.ovolab.aswgandalf.model.GandalfCollapsibleParagraphComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: CollapsibleParagraphMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfCollapsibleParagraphComponent;", "Lqz/i;", "a", "(Lcom/ovolab/aswgandalf/model/GandalfCollapsibleParagraphComponent;)Lqz/i;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i {
    public static final qz.i a(GandalfCollapsibleParagraphComponent gandalfCollapsibleParagraphComponent) {
        kotlin.jvm.internal.s.i(gandalfCollapsibleParagraphComponent, "<this>");
        List<GandalfBrand> gandalfBrands = gandalfCollapsibleParagraphComponent.getGandalfBrands();
        if (gandalfBrands == null) {
            gandalfBrands = kotlin.collections.u.n();
        }
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(gandalfBrands, 10));
        Iterator<T> it = gandalfBrands.iterator();
        while (it.hasNext()) {
            arrayList.add(jz.b.a((GandalfBrand) it.next()));
        }
        return new qz.i(k.a(gandalfCollapsibleParagraphComponent), a70.a.f(arrayList));
    }
}
