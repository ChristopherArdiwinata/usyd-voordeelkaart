package fb;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import z30.l;

/* JADX INFO: compiled from: EntriesDataSource.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"", "Lfb/a;", "", "a", "(Ljava/util/List;)Ljava/lang/String;", "analytics-core_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {

    /* JADX INFO: compiled from: EntriesDataSource.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lfb/a;", "it", "", "a", "(Lfb/a;)Ljava/lang/CharSequence;"}, k = 3, mv = {1, 8, 0})
    static final class a extends u implements l<AnalyticEntry, CharSequence> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f28360b = new a();

        a() {
            super(1);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(AnalyticEntry it) {
            s.i(it, "it");
            return String.valueOf(it.getId());
        }
    }

    public static final String a(List<AnalyticEntry> list) {
        s.i(list, "<this>");
        return kotlin.collections.u.C0(list, null, null, null, 0, null, a.f28360b, 31, null);
    }
}
