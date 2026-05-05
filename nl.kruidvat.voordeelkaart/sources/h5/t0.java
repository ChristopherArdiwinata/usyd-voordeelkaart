package h5;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: SuspendingPointerInputFilter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aA\u0010\b\u001a\u00020\u0000*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003H\u0007¢\u0006\u0004\b\b\u0010\t\u001a#\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0007\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\f\u001a-\u0010\u000e\u001a\u00020\u0000*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\r\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0007\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013\"\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0015¨\u0006\u0017"}, d2 = {"Lo4/m;", "", "key1", "Lkotlin/Function2;", "Lh5/h0;", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "block", "e", "(Lo4/m;Ljava/lang/Object;Lz30/p;)Lo4/m;", "Landroidx/compose/ui/input/pointer/PointerInputEventHandler;", "c", "(Lo4/m;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Lo4/m;", "key2", "d", "(Lo4/m;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Lo4/m;", "pointerInputEventHandler", "Lh5/v0;", "a", "(Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Lh5/v0;", "Lh5/n;", "Lh5/n;", "EmptyPointerEvent", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final n f34441a = new n(kotlin.collections.u.n());

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: compiled from: SuspendingPointerInputFilter.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements PointerInputEventHandler, kotlin.jvm.internal.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ z30.p f34442a;

        a(z30.p pVar) {
            this.f34442a = pVar;
        }

        @Override // kotlin.jvm.internal.m
        public final l30.i<?> c() {
            return this.f34442a;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof PointerInputEventHandler) && (obj instanceof kotlin.jvm.internal.m)) {
                return kotlin.jvm.internal.s.e(c(), ((kotlin.jvm.internal.m) obj).c());
            }
            return false;
        }

        public final int hashCode() {
            return c().hashCode();
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final /* synthetic */ Object invoke(h0 h0Var, Continuation continuation) {
            return this.f34442a.invoke(h0Var, continuation);
        }
    }

    public static final v0 a(PointerInputEventHandler pointerInputEventHandler) {
        return new w0(null, null, null, pointerInputEventHandler);
    }

    public static final o4.m c(o4.m mVar, Object obj, PointerInputEventHandler pointerInputEventHandler) {
        return mVar.x(new s0(obj, null, null, pointerInputEventHandler, 6, null));
    }

    public static final o4.m d(o4.m mVar, Object obj, Object obj2, PointerInputEventHandler pointerInputEventHandler) {
        return mVar.x(new s0(obj, obj2, null, pointerInputEventHandler, 4, null));
    }
}
