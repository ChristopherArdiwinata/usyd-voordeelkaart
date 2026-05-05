package i6;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: TextGeometricTransform.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Li6/q;", "start", "stop", "", "fraction", "a", "(Li6/q;Li6/q;F)Li6/q;", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class r {
    public static final TextGeometricTransform a(TextGeometricTransform textGeometricTransform, TextGeometricTransform textGeometricTransform2, float f11) {
        return new TextGeometricTransform(n6.c.b(textGeometricTransform.getScaleX(), textGeometricTransform2.getScaleX(), f11), n6.c.b(textGeometricTransform.getSkewX(), textGeometricTransform2.getSkewX(), f11));
    }
}
