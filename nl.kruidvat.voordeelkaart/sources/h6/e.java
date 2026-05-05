package h6;

import android.graphics.Paint;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import v4.h4;
import v4.i4;

/* JADX INFO: compiled from: DrawStyleSpan.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lv4/i4;", "Landroid/graphics/Paint$Join;", "b", "(I)Landroid/graphics/Paint$Join;", "Lv4/h4;", "Landroid/graphics/Paint$Cap;", "a", "(I)Landroid/graphics/Paint$Cap;", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {
    public static final Paint.Cap a(int i11) {
        h4.Companion companion = h4.INSTANCE;
        return h4.e(i11, companion.a()) ? Paint.Cap.BUTT : h4.e(i11, companion.b()) ? Paint.Cap.ROUND : h4.e(i11, companion.c()) ? Paint.Cap.SQUARE : Paint.Cap.BUTT;
    }

    public static final Paint.Join b(int i11) {
        i4.Companion companion = i4.INSTANCE;
        return i4.e(i11, companion.b()) ? Paint.Join.MITER : i4.e(i11, companion.c()) ? Paint.Join.ROUND : i4.e(i11, companion.a()) ? Paint.Join.BEVEL : Paint.Join.MITER;
    }
}
