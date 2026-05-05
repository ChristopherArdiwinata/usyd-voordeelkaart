package da0;

import com.adyen.threeds2.R;
import da0.b;
import kotlin.Metadata;

/* JADX INFO: compiled from: APDItem.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0004\u0010\u0003¨\u0006\u0005"}, d2 = {"Lda0/b;", "", "a", "(Lda0/b;)Z", "b", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {
    public static final boolean a(b bVar) {
        return (bVar instanceof b.TextBottomSheetItem) || (bVar instanceof b.BottomSheetItem);
    }

    public static final boolean b(b bVar) {
        String sheetVideoUrl;
        return (!(bVar instanceof b.TextBottomSheetItem) || (sheetVideoUrl = ((b.TextBottomSheetItem) bVar).getSheetVideoUrl()) == null || x60.r.q0(sheetVideoUrl)) ? false : true;
    }
}
