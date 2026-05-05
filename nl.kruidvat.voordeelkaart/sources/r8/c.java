package r8;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: ColorProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u0018\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0007\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\t"}, d2 = {"Lv4/r1;", "color", "Lr8/a;", "b", "(J)Lr8/a;", "", "resId", "a", "(I)Lr8/a;", "glance_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {
    public static final a a(int i11) {
        return new ResourceColorProvider(i11);
    }

    public static final a b(long j11) {
        return new FixedColorProvider(j11, null);
    }
}
