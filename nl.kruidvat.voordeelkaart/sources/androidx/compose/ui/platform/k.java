package androidx.compose.ui.platform;

import android.content.ClipboardManager;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: AndroidClipboard.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0096@¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\rR\u0018\u0010\u0012\u001a\u00060\u000ej\u0002`\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/platform/k;", "Landroidx/compose/ui/platform/z0;", "Landroidx/compose/ui/platform/l;", "androidClipboardManager", "<init>", "(Landroidx/compose/ui/platform/l;)V", "Landroidx/compose/ui/platform/y0;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clipEntry", "Ll30/j0;", "b", "(Landroidx/compose/ui/platform/y0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/platform/l;", "Landroid/content/ClipboardManager;", "Landroidx/compose/ui/platform/NativeClipboard;", "c", "()Landroid/content/ClipboardManager;", "nativeClipboard", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k implements z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final l androidClipboardManager;

    public k(l lVar) {
        this.androidClipboardManager = lVar;
    }

    @Override // androidx.compose.ui.platform.z0
    public Object a(Continuation<? super y0> continuation) {
        return this.androidClipboardManager.b();
    }

    @Override // androidx.compose.ui.platform.z0
    public Object b(y0 y0Var, Continuation<? super l30.j0> continuation) {
        this.androidClipboardManager.e(y0Var);
        return l30.j0.f45804a;
    }

    @Override // androidx.compose.ui.platform.z0
    public ClipboardManager c() {
        return this.androidClipboardManager.getClipboardManager();
    }
}
