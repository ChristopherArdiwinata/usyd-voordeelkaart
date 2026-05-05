package v2;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: LazyItemScope.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\u001d\u0010\u0005\u001a\u00020\u0002*\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u0007\u001a\u00020\u0002*\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0007\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lv2/f;", "", "Lo4/m;", "", "fraction", "a", "(Lo4/m;F)Lo4/m;", "d", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface f {
    static /* synthetic */ o4.m b(f fVar, o4.m mVar, float f11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fillParentMaxSize");
        }
        if ((i11 & 1) != 0) {
            f11 = 1.0f;
        }
        return fVar.a(mVar, f11);
    }

    static /* synthetic */ o4.m c(f fVar, o4.m mVar, float f11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fillParentMaxWidth");
        }
        if ((i11 & 1) != 0) {
            f11 = 1.0f;
        }
        return fVar.d(mVar, f11);
    }

    o4.m a(o4.m mVar, float f11);

    o4.m d(o4.m mVar, float f11);
}
