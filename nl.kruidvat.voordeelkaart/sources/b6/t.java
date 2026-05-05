package b6;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: Font.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a5\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"", "resId", "Lb6/e0;", "weight", "Lb6/z;", "style", "Lb6/x;", "loadingStrategy", "Lb6/l;", "a", "(ILb6/e0;II)Lb6/l;", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class t {
    public static final l a(int i11, FontWeight fontWeight, int i12, int i13) {
        return new ResourceFont(i11, fontWeight, i12, new d0(new c0[0]), i13, null);
    }

    public static /* synthetic */ l b(int i11, FontWeight fontWeight, int i12, int i13, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            fontWeight = FontWeight.INSTANCE.f();
        }
        if ((i14 & 4) != 0) {
            i12 = z.INSTANCE.b();
        }
        if ((i14 & 8) != 0) {
            i13 = x.INSTANCE.b();
        }
        return a(i11, fontWeight, i12, i13);
    }
}
