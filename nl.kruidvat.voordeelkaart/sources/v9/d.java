package v9;

import com.adyen.threeds2.R;
import f70.y2;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import p30.h;

/* JADX INFO: compiled from: ThreadLocal.jvmAndroid.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\u001a1\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u0012\u0012\u0004\u0012\u00028\u00000\u0001j\b\u0012\u0004\u0012\u00028\u0000`\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\b\u0010\t*\u001c\u0010\n\u001a\u0004\b\u0000\u0010\u0000\"\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u000b"}, d2 = {"T", "Ljava/lang/ThreadLocal;", "Landroidx/room/concurrent/ThreadLocal;", "value", "Lp30/h$b;", "a", "(Ljava/lang/ThreadLocal;Ljava/lang/Object;)Lp30/h$b;", "", "b", "()J", "ThreadLocal", "room-runtime_release"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {
    public static final <T> h.b a(ThreadLocal<T> threadLocal, T t11) {
        s.i(threadLocal, "<this>");
        return y2.a(threadLocal, t11);
    }

    public static final long b() {
        return Thread.currentThread().getId();
    }
}
