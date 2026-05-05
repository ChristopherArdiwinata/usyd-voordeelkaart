package ge0;

import android.webkit.JavascriptInterface;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import l30.j0;

/* JADX INFO: compiled from: WebScaffold.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u0000 \r2\u00020\u0001:\u0001\u000bB\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0004\b\t\u0010\nR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lge0/i0;", "", "Lkotlin/Function1;", "", "Ll30/j0;", "onUrlChangedCallback", "<init>", "(Lz30/l;)V", "url", "onUrlChanged", "(Ljava/lang/String;)V", "a", "Lz30/l;", "b", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final z30.l<String, j0> onUrlChangedCallback;

    /* JADX WARN: Multi-variable type inference failed */
    public i0(z30.l<? super String, j0> onUrlChangedCallback) {
        kotlin.jvm.internal.s.i(onUrlChangedCallback, "onUrlChangedCallback");
        this.onUrlChangedCallback = onUrlChangedCallback;
    }

    @JavascriptInterface
    public final void onUrlChanged(String url) {
        if (url == null || x60.r.q0(url)) {
            return;
        }
        this.onUrlChangedCallback.invoke(url);
    }
}
