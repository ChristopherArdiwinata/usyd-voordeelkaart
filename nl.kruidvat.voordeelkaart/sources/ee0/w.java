package ee0;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: IterableUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u001c\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0003\u001a)\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"T", "", "", "", "a", "(Ljava/lang/Iterable;)Ljava/util/Map;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class w {
    public static final <T> Map<T, Integer> a(Iterable<? extends T> iterable) {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(iterable, 10));
        int i11 = 0;
        for (T t11 : iterable) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                kotlin.collections.u.x();
            }
            arrayList.add(new l30.s(t11, Integer.valueOf(i11)));
            i11 = i12;
        }
        return kotlin.collections.r0.s(arrayList);
    }
}
