package v4;

import android.graphics.ColorSpace;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidColorSpace.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lv4/w2;", "", "<init>", "()V", "Lw4/c;", "colorSpace", "Landroid/graphics/ColorSpace;", "a", "(Lw4/c;)Landroid/graphics/ColorSpace;", "ui-graphics"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class w2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w2 f80010a = new w2();

    private w2() {
    }

    public static final ColorSpace a(w4.c colorSpace) {
        w4.k kVar = w4.k.f82934a;
        if (kotlin.jvm.internal.s.e(colorSpace, kVar.q())) {
            return ColorSpace.get(ColorSpace.Named.BT2020_HLG);
        }
        if (kotlin.jvm.internal.s.e(colorSpace, kVar.r())) {
            return ColorSpace.get(ColorSpace.Named.BT2020_PQ);
        }
        return null;
    }
}
