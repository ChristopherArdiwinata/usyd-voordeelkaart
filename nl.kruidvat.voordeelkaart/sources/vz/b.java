package vz;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import xy.GandalfHomepage;

/* JADX INFO: compiled from: GandalfUIHomepage.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a'\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lxy/a;", "Lvz/a;", "c", "(Lxy/a;)Lvz/a;", "La70/c;", "", "currentTimeMillis", "a", "(La70/c;J)La70/c;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {
    public static final a70.c<GandalfUIHomepage> a(a70.c<GandalfUIHomepage> cVar, long j11) {
        long jB;
        long jB2;
        s.i(cVar, "<this>");
        ArrayList arrayList = new ArrayList();
        for (GandalfUIHomepage gandalfUIHomepage : cVar) {
            GandalfUIHomepage gandalfUIHomepage2 = gandalfUIHomepage;
            if (gandalfUIHomepage2.getSchedule()) {
                try {
                    String scheduleStart = gandalfUIHomepage2.getScheduleStart();
                    jB = scheduleStart != null ? lz.b.b(scheduleStart) : 0L;
                    String scheduleEnd = gandalfUIHomepage2.getScheduleEnd();
                    jB2 = scheduleEnd != null ? lz.b.b(scheduleEnd) : 0L;
                } catch (Exception unused) {
                }
                if (j11 < jB || j11 > jB2) {
                }
            }
            arrayList.add(gandalfUIHomepage);
        }
        return a70.a.d(arrayList);
    }

    public static /* synthetic */ a70.c b(a70.c cVar, long j11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j11 = System.currentTimeMillis();
        }
        return a(cVar, j11);
    }

    public static final GandalfUIHomepage c(GandalfHomepage gandalfHomepage) {
        s.i(gandalfHomepage, "<this>");
        return new GandalfUIHomepage(gandalfHomepage.getPageId(), gandalfHomepage.getName(), gandalfHomepage.getTitle(), gandalfHomepage.getSchedule(), gandalfHomepage.getScheduleStart(), gandalfHomepage.getScheduleEnd(), gandalfHomepage.getActiveColor(), gandalfHomepage.getInactiveColor(), gandalfHomepage.getUrlLink());
    }
}
