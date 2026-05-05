package gk;

import android.content.Context;
import android.view.LayoutInflater;
import com.adyen.checkout.ui.core.internal.ui.view.PaymentInProgressView;
import com.adyen.threeds2.R;
import ik.e;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import ol.c0;
import ol.i;
import ol.j;

/* JADX INFO: compiled from: QrCodeViewProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lgk/d;", "Lol/c0;", "<init>", "()V", "Lol/j;", "viewType", "Landroid/content/Context;", "context", "Lol/i;", "b", "(Lol/j;Landroid/content/Context;)Lol/i;", "qr-code_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f32541a = new d();

    private d() {
    }

    @Override // ol.c0
    public i a(j jVar, LayoutInflater layoutInflater) {
        return c0.a.a(this, jVar, layoutInflater);
    }

    @Override // ol.c0
    public i b(j viewType, Context context) {
        s.i(viewType, "viewType");
        s.i(context, "context");
        if (viewType == c.SIMPLE_QR_CODE) {
            return new e(context, null, 0, 6, null);
        }
        if (viewType == c.FULL_QR_CODE) {
            return new ik.b(context, null, 0, 6, null);
        }
        if (viewType == c.REDIRECT) {
            return new PaymentInProgressView(context, null, 0, 6, null);
        }
        throw new IllegalArgumentException("Unsupported view type");
    }
}
