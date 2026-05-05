package o3;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import x5.TextLayoutResult;

/* JADX INFO: compiled from: TextSelectionDelegate.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a/\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\b\u0010\t\u001a+\u0010\u000b\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lx5/s3;", "textLayoutResult", "", "offset", "", "isStart", "areHandlesCrossed", "Lu4/e;", "b", "(Lx5/s3;IZZ)J", "", "a", "(Lx5/s3;IZZ)F", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l3 {
    public static final float a(TextLayoutResult textLayoutResult, int i11, boolean z11, boolean z12) {
        return textLayoutResult.j(i11, textLayoutResult.c(((!z11 || z12) && (z11 || !z12)) ? Math.max(i11 + (-1), 0) : i11) == textLayoutResult.y(i11));
    }

    public static final long b(TextLayoutResult textLayoutResult, int i11, boolean z11, boolean z12) {
        int iQ = textLayoutResult.q(i11);
        if (iQ >= textLayoutResult.n()) {
            return u4.e.INSTANCE.b();
        }
        return u4.e.e((((long) Float.floatToRawIntBits(f40.k.m(a(textLayoutResult, i11, z11, z12), 0.0f, (int) (textLayoutResult.getSize() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(f40.k.m(textLayoutResult.m(iQ), 0.0f, (int) (textLayoutResult.getSize() & 4294967295L)))) & 4294967295L));
    }
}
