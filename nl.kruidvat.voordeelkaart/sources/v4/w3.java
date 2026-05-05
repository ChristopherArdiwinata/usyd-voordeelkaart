package v4;

import android.graphics.Rect;
import android.graphics.RectF;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: RectHelper.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\u0007\u001a\u00020\u0000*\u00020\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0011\u0010\t\u001a\u00020\u0000*\u00020\u0004¢\u0006\u0004\b\t\u0010\n\u001a\u0011\u0010\f\u001a\u00020\u0001*\u00020\u000b¢\u0006\u0004\b\f\u0010\r\u001a\u0011\u0010\u000e\u001a\u00020\u000b*\u00020\u0001¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lu4/g;", "Landroid/graphics/Rect;", "b", "(Lu4/g;)Landroid/graphics/Rect;", "Landroid/graphics/RectF;", "c", "(Lu4/g;)Landroid/graphics/RectF;", "e", "(Landroid/graphics/Rect;)Lu4/g;", "f", "(Landroid/graphics/RectF;)Lu4/g;", "Ll6/q;", "a", "(Ll6/q;)Landroid/graphics/Rect;", "d", "(Landroid/graphics/Rect;)Ll6/q;", "ui-graphics"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class w3 {
    public static final Rect a(l6.q qVar) {
        return new Rect(qVar.getLeft(), qVar.getTop(), qVar.getRight(), qVar.getBottom());
    }

    @l30.e
    public static final Rect b(u4.g gVar) {
        return new Rect((int) gVar.getLeft(), (int) gVar.getTop(), (int) gVar.getRight(), (int) gVar.getBottom());
    }

    public static final RectF c(u4.g gVar) {
        return new RectF(gVar.getLeft(), gVar.getTop(), gVar.getRight(), gVar.getBottom());
    }

    public static final l6.q d(Rect rect) {
        return new l6.q(rect.left, rect.top, rect.right, rect.bottom);
    }

    public static final u4.g e(Rect rect) {
        return new u4.g(rect.left, rect.top, rect.right, rect.bottom);
    }

    public static final u4.g f(RectF rectF) {
        return new u4.g(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }
}
