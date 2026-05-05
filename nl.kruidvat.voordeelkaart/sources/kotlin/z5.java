package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import u4.e;
import u4.g;

/* JADX INFO: compiled from: TextLayoutResultProxy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lu4/e;", "Lu4/g;", "rect", "b", "(JLu4/g;)J", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class z5 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final long b(long j11, g gVar) {
        int i11 = (int) (j11 >> 32);
        int i12 = (int) (j11 & 4294967295L);
        return e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat(i11) < gVar.getLeft() ? gVar.getLeft() : Float.intBitsToFloat(i11) > gVar.getRight() ? gVar.getRight() : Float.intBitsToFloat(i11))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i12) < gVar.getTop() ? gVar.getTop() : Float.intBitsToFloat(i12) > gVar.getBottom() ? gVar.getBottom() : Float.intBitsToFloat(i12))) & 4294967295L));
    }
}
