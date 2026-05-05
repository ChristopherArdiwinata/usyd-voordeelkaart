package m3;

import android.view.inputmethod.CursorAnchorInfo;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import v4.w3;

/* JADX INFO: compiled from: LegacyCursorAnchorInfoBuilder.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lm3/x;", "", "<init>", "()V", "Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "builder", "Lu4/g;", "decorationBoxBounds", "a", "(Landroid/view/inputmethod/CursorAnchorInfo$Builder;Lu4/g;)Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f49127a = new x();

    private x() {
    }

    public static final CursorAnchorInfo.Builder a(CursorAnchorInfo.Builder builder, u4.g decorationBoxBounds) {
        return builder.setEditorBoundsInfo(w.a().setEditorBounds(w3.c(decorationBoxBounds)).setHandwritingBounds(w3.c(decorationBoxBounds)).build());
    }
}
