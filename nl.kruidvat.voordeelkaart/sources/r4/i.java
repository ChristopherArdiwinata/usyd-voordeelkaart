package r4;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: DragAndDrop.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0018\u0010\u0004\u001a\u00020\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lr4/c;", "Lu4/e;", "a", "(Lr4/c;)J", "positionInRoot", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i {
    public static final long a(c cVar) {
        float x11 = cVar.getDragEvent().getX();
        float y11 = cVar.getDragEvent().getY();
        return u4.e.e((((long) Float.floatToRawIntBits(x11)) << 32) | (((long) Float.floatToRawIntBits(y11)) & 4294967295L));
    }
}
