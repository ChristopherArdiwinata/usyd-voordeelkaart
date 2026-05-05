package q70;

import com.adyen.threeds2.R;
import f70.l0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlinx.coroutines.internal.ExceptionSuccessfullyProcessed;
import l30.j0;
import p30.h;
import z30.l;

/* JADX INFO: compiled from: ExceptionCollector.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0017\u001a\u00060\u0010j\u0002`\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR,\u0010#\u001a\u001a\u0012\u0004\u0012\u00020\u0010\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lq70/a;", "Lp30/a;", "Lf70/l0;", "<init>", "()V", "", "exception", "", "S1", "(Ljava/lang/Throwable;)Z", "R1", "Lp30/h;", "context", "Ll30/j0;", "handleException", "(Lp30/h;Ljava/lang/Throwable;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lkotlinx/coroutines/internal/SynchronizedObject;", "b", "Ljava/lang/Object;", "lock", "c", "Z", "enabled", "", "d", "Ljava/util/List;", "unprocessedExceptions", "", "Lkotlin/Function1;", "e", "Ljava/util/Map;", "callbacks", "kotlinx-coroutines-test"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a extends p30.a implements l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static boolean enabled;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f62547a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final Object lock = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final List<Throwable> unprocessedExceptions = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final Map<Object, l<Throwable, j0>> callbacks = new LinkedHashMap();

    private a() {
        super(l0.INSTANCE);
    }

    private final boolean S1(Throwable exception) {
        Iterator<l<Throwable, j0>> it = callbacks.values().iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            it.next().invoke(exception);
            z11 = true;
        }
        return z11;
    }

    public final boolean R1(Throwable exception) {
        synchronized (lock) {
            if (!enabled) {
                return false;
            }
            if (f62547a.S1(exception)) {
                return true;
            }
            unprocessedExceptions.add(exception);
            return false;
        }
    }

    public boolean equals(Object other) {
        return (other instanceof a) || (other instanceof b);
    }

    @Override // f70.l0
    public void handleException(h context, Throwable exception) {
        if (R1(exception)) {
            throw ExceptionSuccessfullyProcessed.f45276a;
        }
    }
}
