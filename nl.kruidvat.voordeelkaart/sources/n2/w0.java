package n2;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: Focusable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a)\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lo4/m;", "", "enabled", "Lr2/m;", "interactionSource", "a", "(Lo4/m;ZLr2/m;)Lo4/m;", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class w0 {
    public static final o4.m a(o4.m mVar, boolean z11, r2.m mVar2) {
        return mVar.x(z11 ? new v0(mVar2) : o4.m.INSTANCE);
    }

    public static /* synthetic */ o4.m b(o4.m mVar, boolean z11, r2.m mVar2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        if ((i11 & 2) != 0) {
            mVar2 = null;
        }
        return a(mVar, z11, mVar2);
    }
}
