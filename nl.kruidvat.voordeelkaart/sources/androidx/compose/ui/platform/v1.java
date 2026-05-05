package androidx.compose.ui.platform;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import p30.h;

/* JADX INFO: compiled from: InfiniteAnimationPolicy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u0000 \r2\u00020\u0001:\u0001\u000eJ4\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\u001c\u0010\u0006\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003H¦@¢\u0006\u0004\b\u0007\u0010\bR\u0018\u0010\f\u001a\u0006\u0012\u0002\b\u00030\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Landroidx/compose/ui/platform/v1;", "Lp30/h$b;", "R", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "block", "d1", "(Lz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lp30/h$c;", "getKey", "()Lp30/h$c;", "key", "s", "a", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface v1 extends h.b {

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f4964a;

    /* JADX INFO: renamed from: androidx.compose.ui.platform.v1$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: InfiniteAnimationPolicy.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/platform/v1$a;", "Lp30/h$c;", "Landroidx/compose/ui/platform/v1;", "<init>", "()V", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion implements h.c<v1> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f4964a = new Companion();

        private Companion() {
        }
    }

    <R> Object d1(z30.l<? super Continuation<? super R>, ? extends Object> lVar, Continuation<? super R> continuation);

    @Override // p30.h.b
    default h.c<?> getKey() {
        return INSTANCE;
    }
}
