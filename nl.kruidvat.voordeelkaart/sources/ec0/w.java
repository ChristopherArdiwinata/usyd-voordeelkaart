package ec0;

import android.content.Context;
import android.webkit.JavascriptInterface;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import l30.j0;

/* JADX INFO: compiled from: EngagementWebInterface.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lec0/w;", "", "Landroid/content/Context;", "context", "Lkotlin/Function1;", "", "Ll30/j0;", "onMessageReceived", "<init>", "(Landroid/content/Context;Lz30/l;)V", "msg", "postMessage", "(Ljava/lang/String;)V", "a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "b", "Lz30/l;", "getOnMessageReceived", "()Lz30/l;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final z30.l<String, j0> onMessageReceived;

    /* JADX WARN: Multi-variable type inference failed */
    public w(Context context, z30.l<? super String, j0> onMessageReceived) {
        kotlin.jvm.internal.s.i(context, "context");
        kotlin.jvm.internal.s.i(onMessageReceived, "onMessageReceived");
        this.context = context;
        this.onMessageReceived = onMessageReceived;
    }

    @JavascriptInterface
    public final void postMessage(String msg) {
        if (msg != null) {
            this.onMessageReceived.invoke(msg);
        }
    }
}
