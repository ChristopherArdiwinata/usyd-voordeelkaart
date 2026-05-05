package u5;

import com.adyen.threeds2.R;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;

/* JADX INFO: compiled from: SemanticsModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a/\u0010\n\u001a\u00020\u0003*\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000b\u001a%\u0010\f\u001a\u00020\u0003*\u00020\u00032\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\f\u0010\r\"\u001a\u0010\u0011\u001a\u00060\u000ej\u0002`\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0010¨\u0006\u0012"}, d2 = {"", "b", "()I", "Lo4/m;", "", "mergeDescendants", "Lkotlin/Function1;", "Lu5/i0;", "Ll30/j0;", "properties", "c", "(Lo4/m;ZLz30/l;)Lo4/m;", "a", "(Lo4/m;Lz30/l;)Lo4/m;", "Ljava/util/concurrent/atomic/AtomicInteger;", "Landroidx/compose/ui/platform/AtomicInt;", "Ljava/util/concurrent/atomic/AtomicInteger;", "lastIdentifier", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static AtomicInteger f75246a = new AtomicInteger(0);

    public static final o4.m a(o4.m mVar, z30.l<? super i0, l30.j0> lVar) {
        return mVar.x(new c(lVar));
    }

    public static final int b() {
        return f75246a.addAndGet(1);
    }

    public static final o4.m c(o4.m mVar, boolean z11, z30.l<? super i0, l30.j0> lVar) {
        return mVar.x(new b(z11, lVar));
    }

    public static /* synthetic */ o4.m d(o4.m mVar, boolean z11, z30.l lVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        return c(mVar, z11, lVar);
    }
}
