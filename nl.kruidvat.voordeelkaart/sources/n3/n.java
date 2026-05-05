package n3;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.adyen.threeds2.R;
import h5.h0;
import h5.t0;
import kotlin.InterfaceC2371a0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.g4;
import l30.j0;
import o3.q1;
import o3.r0;
import o3.s1;
import o3.z0;
import u4.e;

/* JADX INFO: compiled from: SelectionController.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lo3/q1;", "", "selectableId", "Lkotlin/Function0;", "Ll5/a0;", "layoutCoordinates", "Lo4/m;", "a", "(Lo3/q1;JLz30/a;)Lo4/m;", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n {

    /* JADX INFO: compiled from: SelectionController.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f50975a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f50976b;

        a(c cVar, b bVar) {
            this.f50975a = cVar;
            this.f50976b = bVar;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(h0 h0Var, Continuation<? super j0> continuation) {
            Object objI = z0.i(h0Var, this.f50975a, this.f50976b, continuation);
            return objI == q30.b.f() ? objI : j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: SelectionController.kt */
    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J'\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0019\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"n3/n$c", "Lo3/t;", "Lu4/e;", "downPosition", "", "e", "(J)Z", "dragPosition", "d", "Lo3/r0;", "adjustment", "", "clickCount", "c", "(JLo3/r0;I)Z", "a", "(JLo3/r0;)Z", "Ll30/j0;", "b", "()V", "J", "getLastPosition", "()J", "setLastPosition", "(J)V", "lastPosition", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements o3.t {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private long lastPosition = u4.e.INSTANCE.c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.a<InterfaceC2371a0> f50984b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ q1 f50985c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f50986d;

        /* JADX WARN: Multi-variable type inference failed */
        c(z30.a<? extends InterfaceC2371a0> aVar, q1 q1Var, long j11) {
            this.f50984b = aVar;
            this.f50985c = q1Var;
            this.f50986d = j11;
        }

        @Override // o3.t
        public boolean a(long dragPosition, r0 adjustment) {
            InterfaceC2371a0 interfaceC2371a0Invoke = this.f50984b.invoke();
            if (interfaceC2371a0Invoke == null) {
                return true;
            }
            q1 q1Var = this.f50985c;
            long j11 = this.f50986d;
            if (!interfaceC2371a0Invoke.d() || !s1.d(q1Var, j11)) {
                return false;
            }
            if (!q1Var.i(interfaceC2371a0Invoke, dragPosition, this.lastPosition, false, adjustment, false)) {
                return true;
            }
            this.lastPosition = dragPosition;
            return true;
        }

        @Override // o3.t
        public void b() {
            this.f50985c.h();
        }

        @Override // o3.t
        public boolean c(long downPosition, r0 adjustment, int clickCount) {
            InterfaceC2371a0 interfaceC2371a0Invoke = this.f50984b.invoke();
            if (interfaceC2371a0Invoke == null) {
                return false;
            }
            q1 q1Var = this.f50985c;
            long j11 = this.f50986d;
            if (!interfaceC2371a0Invoke.d()) {
                return false;
            }
            q1Var.c(interfaceC2371a0Invoke, downPosition, adjustment, false);
            this.lastPosition = downPosition;
            return s1.d(q1Var, j11);
        }

        @Override // o3.t
        public boolean d(long dragPosition) {
            InterfaceC2371a0 interfaceC2371a0Invoke = this.f50984b.invoke();
            if (interfaceC2371a0Invoke == null) {
                return true;
            }
            q1 q1Var = this.f50985c;
            long j11 = this.f50986d;
            if (!interfaceC2371a0Invoke.d() || !s1.d(q1Var, j11)) {
                return false;
            }
            if (!q1Var.i(interfaceC2371a0Invoke, dragPosition, this.lastPosition, false, r0.INSTANCE.l(), false)) {
                return true;
            }
            this.lastPosition = dragPosition;
            return true;
        }

        @Override // o3.t
        public boolean e(long downPosition) {
            InterfaceC2371a0 interfaceC2371a0Invoke = this.f50984b.invoke();
            if (interfaceC2371a0Invoke == null) {
                return false;
            }
            q1 q1Var = this.f50985c;
            long j11 = this.f50986d;
            if (!interfaceC2371a0Invoke.d()) {
                return false;
            }
            if (q1Var.i(interfaceC2371a0Invoke, downPosition, this.lastPosition, false, r0.INSTANCE.l(), false)) {
                this.lastPosition = downPosition;
            }
            return s1.d(q1Var, j11);
        }
    }

    public static final o4.m a(q1 q1Var, long j11, z30.a<? extends InterfaceC2371a0> aVar) {
        b bVar = new b(aVar, q1Var, j11);
        c cVar = new c(aVar, q1Var, j11);
        return t0.d(o4.m.INSTANCE, cVar, bVar, new a(cVar, bVar));
    }

    /* JADX INFO: compiled from: SelectionController.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0019*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0006J\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\bJ\u000f\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\bR\"\u0010\u0017\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0006R\"\u0010\u001b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0006R\"\u0010\"\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006#"}, d2 = {"n3/n$b", "Lc3/g4;", "Lu4/e;", "point", "Ll30/j0;", "l", "(J)V", "n", "()V", "startPoint", "Lo3/r0;", "selectionAdjustment", "m", "(JLo3/r0;)V", "delta", "o", "k", "onCancel", "a", "J", "getLastPosition", "()J", "setLastPosition", "lastPosition", "b", "getDragTotalDistance", "setDragTotalDistance", "dragTotalDistance", "c", "Lo3/r0;", "getSelectionAdjustmentMode", "()Lo3/r0;", "setSelectionAdjustmentMode", "(Lo3/r0;)V", "selectionAdjustmentMode", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements g4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private long lastPosition;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private long dragTotalDistance;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private r0 selectionAdjustmentMode;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a<InterfaceC2371a0> f50980d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ q1 f50981e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f50982f;

        /* JADX WARN: Multi-variable type inference failed */
        b(z30.a<? extends InterfaceC2371a0> aVar, q1 q1Var, long j11) {
            this.f50980d = aVar;
            this.f50981e = q1Var;
            this.f50982f = j11;
            e.Companion companion = u4.e.INSTANCE;
            this.lastPosition = companion.c();
            this.dragTotalDistance = companion.c();
            this.selectionAdjustmentMode = r0.INSTANCE.l();
        }

        @Override // kotlin.g4
        public void k() {
            if (s1.d(this.f50981e, this.f50982f)) {
                this.f50981e.h();
            }
        }

        @Override // kotlin.g4
        public void m(long startPoint, r0 selectionAdjustment) {
            this.selectionAdjustmentMode = selectionAdjustment;
            InterfaceC2371a0 interfaceC2371a0Invoke = this.f50980d.invoke();
            if (interfaceC2371a0Invoke != null) {
                q1 q1Var = this.f50981e;
                if (!interfaceC2371a0Invoke.d()) {
                    return;
                }
                q1Var.c(interfaceC2371a0Invoke, startPoint, this.selectionAdjustmentMode, true);
                this.lastPosition = startPoint;
            }
            if (s1.d(this.f50981e, this.f50982f)) {
                this.dragTotalDistance = u4.e.INSTANCE.c();
            }
        }

        @Override // kotlin.g4
        public void o(long delta) {
            InterfaceC2371a0 interfaceC2371a0Invoke = this.f50980d.invoke();
            if (interfaceC2371a0Invoke != null) {
                q1 q1Var = this.f50981e;
                long j11 = this.f50982f;
                if (interfaceC2371a0Invoke.d() && s1.d(q1Var, j11)) {
                    long jQ = u4.e.q(this.dragTotalDistance, delta);
                    this.dragTotalDistance = jQ;
                    long jQ2 = u4.e.q(this.lastPosition, jQ);
                    if (q1Var.i(interfaceC2371a0Invoke, jQ2, this.lastPosition, false, this.selectionAdjustmentMode, true)) {
                        this.lastPosition = jQ2;
                        this.dragTotalDistance = u4.e.INSTANCE.c();
                    }
                }
            }
        }

        @Override // kotlin.g4
        public void onCancel() {
            if (s1.d(this.f50981e, this.f50982f)) {
                this.f50981e.h();
            }
        }

        @Override // kotlin.g4
        public void n() {
        }

        @Override // kotlin.g4
        public void l(long point) {
        }
    }
}
