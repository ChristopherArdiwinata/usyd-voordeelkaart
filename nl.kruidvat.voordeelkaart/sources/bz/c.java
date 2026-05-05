package bz;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import wy.GandalfCMessage;

/* JADX INFO: compiled from: GandalfUICMessage.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"", "Lwy/a;", "La70/c;", "Lbz/b;", "a", "(Ljava/util/List;)La70/c;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {
    public static final a70.c<GandalfUICMessage> a(List<GandalfCMessage> list) {
        s.i(list, "<this>");
        ArrayList arrayList = new ArrayList(u.y(list, 10));
        for (GandalfCMessage gandalfCMessage : list) {
            List<wy.d> listH = gandalfCMessage.h();
            List<d> listA = null;
            List<e> listB = listH != null ? a.b(listH) : null;
            List<wy.c> listE = gandalfCMessage.e();
            if (listE != null) {
                listA = a.a(listE);
            }
            arrayList.add(new GandalfUICMessage(gandalfCMessage.getId(), gandalfCMessage.getMessage(), gandalfCMessage.getBackgroundColor(), gandalfCMessage.getTextColor(), listA, listB, gandalfCMessage.getStartDate(), gandalfCMessage.getEndDate()));
        }
        return a70.a.d(arrayList);
    }
}
