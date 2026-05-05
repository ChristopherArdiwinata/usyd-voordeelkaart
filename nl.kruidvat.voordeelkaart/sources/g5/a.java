package g5;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l6.z;

/* JADX INFO: compiled from: NestedScrollModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\f\u0010\rJ \u0010\u000e\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lg5/a;", "", "Lu4/e;", "available", "Lg5/g;", "source", "M1", "(JI)J", "consumed", "W0", "(JJI)J", "Ll6/z;", "T1", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "W", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface a {
    static /* synthetic */ Object l0(a aVar, long j11, Continuation<? super z> continuation) {
        return z.b(z.INSTANCE.a());
    }

    static /* synthetic */ Object m0(a aVar, long j11, long j12, Continuation<? super z> continuation) {
        return z.b(z.INSTANCE.a());
    }

    default long M1(long available, int source) {
        return u4.e.INSTANCE.c();
    }

    default Object T1(long j11, Continuation<? super z> continuation) {
        return l0(this, j11, continuation);
    }

    default Object W(long j11, long j12, Continuation<? super z> continuation) {
        return m0(this, j11, j12, continuation);
    }

    default long W0(long consumed, long available, int source) {
        return u4.e.INSTANCE.c();
    }
}
