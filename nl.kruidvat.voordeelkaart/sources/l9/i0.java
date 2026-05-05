package l9;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: PageFetcherSnapshot.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ll9/o;", "previous", "Ll9/y;", "loadType", "", "a", "(Ll9/o;Ll9/o;Ll9/y;)Z", "paging-common"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i0 {
    public static final boolean a(GenerationalViewportHint generationalViewportHint, GenerationalViewportHint previous, y loadType) {
        kotlin.jvm.internal.s.i(generationalViewportHint, "<this>");
        kotlin.jvm.internal.s.i(previous, "previous");
        kotlin.jvm.internal.s.i(loadType, "loadType");
        if (generationalViewportHint.getGenerationId() > previous.getGenerationId()) {
            return true;
        }
        if (generationalViewportHint.getGenerationId() < previous.getGenerationId()) {
            return false;
        }
        return s.a(generationalViewportHint.getHint(), previous.getHint(), loadType);
    }
}
