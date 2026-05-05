package o3;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidSelectionHandles.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u0012\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0018\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0014\u001a\u0004\b\u0005\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lo3/r;", "", "<init>", "()V", "Lv4/f3;", "b", "Lv4/f3;", "c", "()Lv4/f3;", "f", "(Lv4/f3;)V", "imageBitmap", "Lv4/l1;", "Lv4/l1;", "a", "()Lv4/l1;", "d", "(Lv4/l1;)V", "canvas", "Lx4/a;", "Lx4/a;", "()Lx4/a;", "e", "(Lx4/a;)V", "canvasDrawScope", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f55900a = new r();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static v4.f3 imageBitmap;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static v4.l1 canvas;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static x4.a canvasDrawScope;

    private r() {
    }

    public final v4.l1 a() {
        return canvas;
    }

    public final x4.a b() {
        return canvasDrawScope;
    }

    public final v4.f3 c() {
        return imageBitmap;
    }

    public final void d(v4.l1 l1Var) {
        canvas = l1Var;
    }

    public final void e(x4.a aVar) {
        canvasDrawScope = aVar;
    }

    public final void f(v4.f3 f3Var) {
        imageBitmap = f3Var;
    }
}
