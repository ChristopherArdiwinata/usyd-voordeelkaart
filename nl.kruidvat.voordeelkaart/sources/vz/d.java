package vz;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import xy.GandalfHomepage;
import xy.GandalfMultipleHPResponse;

/* JADX INFO: compiled from: GandalfUIMultipleHP.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lxy/b;", "Lvz/c;", "a", "(Lxy/b;)Lvz/c;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {
    public static final GandalfUIMultipleHP a(GandalfMultipleHPResponse gandalfMultipleHPResponse) {
        s.i(gandalfMultipleHPResponse, "<this>");
        String backgroundColor = gandalfMultipleHPResponse.getBackgroundColor();
        List<GandalfHomepage> listB = gandalfMultipleHPResponse.b();
        ArrayList arrayList = new ArrayList(u.y(listB, 10));
        Iterator<T> it = listB.iterator();
        while (it.hasNext()) {
            arrayList.add(b.c((GandalfHomepage) it.next()));
        }
        return new GandalfUIMultipleHP(backgroundColor, a70.a.d(arrayList));
    }
}
