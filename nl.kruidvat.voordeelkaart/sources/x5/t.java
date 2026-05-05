package x5;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import x5.e;

/* JADX INFO: compiled from: MultiParagraphIntrinsics.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u001a;\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"", "Lx5/e$d;", "Lx5/f0;", "", "start", "end", "b", "(Ljava/util/List;II)Ljava/util/List;", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class t {
    /* JADX INFO: Access modifiers changed from: private */
    public static final List<e.Range<Placeholder>> b(List<e.Range<Placeholder>> list, int i11, int i12) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i13 = 0; i13 < size; i13++) {
            e.Range<Placeholder> range = list.get(i13);
            if (g.j(i11, i12, range.h(), range.f())) {
                if (!(i11 <= range.h() && range.f() <= i12)) {
                    d6.a.a("placeholder can not overlap with paragraph.");
                }
                arrayList.add(new e.Range(range.g(), range.h() - i11, range.f() - i11));
            }
        }
        return arrayList;
    }
}
