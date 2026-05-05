package dz;

import bz.GandalfUICMessage;
import com.adyen.threeds2.R;
import j$.util.DesugarTimeZone;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import x60.r;

/* JADX INFO: compiled from: CMessagesExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\b\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"", "Ljava/util/Date;", "b", "(Ljava/lang/String;)Ljava/util/Date;", "Lbz/b;", "Lbz/e;", "where", "", "a", "(Lbz/b;Lbz/e;)Z", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {
    public static final boolean a(GandalfUICMessage gandalfUICMessage, bz.e where) {
        List<bz.e> listH;
        s.i(gandalfUICMessage, "<this>");
        s.i(where, "where");
        Date date = new Date();
        String startDate = gandalfUICMessage.getStartDate();
        Date dateB = startDate != null ? b(startDate) : null;
        if (dateB != null && dateB.after(date)) {
            return false;
        }
        String endDate = gandalfUICMessage.getEndDate();
        Date dateB2 = endDate != null ? b(endDate) : null;
        if (dateB2 != null && dateB2.before(date)) {
            return false;
        }
        List<bz.d> listE = gandalfUICMessage.e();
        return (listE == null || !(listE.isEmpty() ^ true) || gandalfUICMessage.e().contains(bz.d.f11456android)) && (listH = gandalfUICMessage.h()) != null && listH.contains(where);
    }

    private static final Date b(String str) {
        String strH1 = r.h1(str, "Z", null, 2, null);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault());
        simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("GMT+0"));
        return simpleDateFormat.parse(strH1);
    }
}
