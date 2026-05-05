package yb;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import lc.ImageRequest;

/* JADX INFO: compiled from: utils.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Llc/f;", "request", "Ll30/j0;", "a", "(Llc/f;)V", "coil-compose-core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p {
    public static final void a(ImageRequest imageRequest) {
        if (imageRequest.getTarget() != null) {
            throw new IllegalArgumentException("request.target must be null.");
        }
        if (lc.h.j(imageRequest) != null) {
            throw new IllegalArgumentException("request.lifecycle must be null.");
        }
    }
}
