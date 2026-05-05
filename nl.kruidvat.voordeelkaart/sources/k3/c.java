package k3;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.adyen.threeds2.R;
import h5.n;
import h5.t0;
import h5.v0;
import kotlin.C2560j1;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.k;
import l30.j0;
import n5.m;
import n5.w1;
import t4.h0;
import t4.j;
import t4.k0;
import z30.p;

/* JADX INFO: compiled from: StylusHandwriting.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0011\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0015\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\tR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010(\u001a\u00020%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lk3/c;", "Ln5/m;", "Ln5/w1;", "Lt4/j;", "Lt4/h0;", "Lkotlin/Function0;", "Ll30/j0;", "onHandwritingSlopExceeded", "<init>", "(Lz30/a;)V", "Lt4/k0;", "focusState", "F", "(Lt4/k0;)V", "Lh5/n;", "pointerEvent", "Lh5/p;", "pass", "Ll6/s;", "bounds", "h0", "(Lh5/n;Lh5/p;J)V", "E1", "()V", "r", "Lz30/a;", "g3", "()Lz30/a;", "h3", "", "x", "Z", "focused", "Lh5/v0;", "y", "Lh5/v0;", "suspendingPointerInputModifierNode", "Ln5/f2;", "g1", "()J", "touchBoundsExpansion", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class c extends m implements w1, j, h0 {

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private z30.a<j0> onHandwritingSlopExceeded;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private boolean focused;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final v0 suspendingPointerInputModifierNode = (v0) Z2(t0.a(new a()));

    /* JADX INFO: compiled from: StylusHandwriting.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: k3.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: StylusHandwriting.kt */
        @f(c = "androidx.compose.foundation.text.handwriting.StylusHandwritingNode$suspendingPointerInputModifierNode$1$1", f = "StylusHandwriting.kt", l = {R.styleable.AppCompatTheme_viewInflaterClass, 144, 182}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh5/c;", "Ll30/j0;", "<anonymous>", "(Lh5/c;)V"}, k = 3, mv = {2, 0, 0})
        static final class C0614a extends k implements p<h5.c, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f43037b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Object f43038c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f43039d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private /* synthetic */ Object f43040e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ c f43041f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0614a(c cVar, Continuation<? super C0614a> continuation) {
                super(2, continuation);
                this.f43041f = cVar;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(h5.c cVar, Continuation<? super j0> continuation) {
                return ((C0614a) create(cVar, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                C0614a c0614a = new C0614a(this.f43041f, continuation);
                c0614a.f43040e = obj;
                return c0614a;
            }

            /* JADX WARN: Code restructure failed: missing block: B:13:0x0059, code lost:
            
                if (r8 == r1) goto L74;
             */
            /* JADX WARN: Code restructure failed: missing block: B:40:0x00f4, code lost:
            
                if (r9 != r1) goto L42;
             */
            /* JADX WARN: Code restructure failed: missing block: B:73:0x01a3, code lost:
            
                if (r5 != r1) goto L75;
             */
            /* JADX WARN: Code restructure failed: missing block: B:74:0x01a5, code lost:
            
                return r1;
             */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00f4 -> B:42:0x00f8). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x01a3 -> B:75:0x01a6). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r18) {
                /*
                    Method dump skipped, instruction units count: 489
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: k3.c.a.C0614a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        a() {
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(h5.h0 h0Var, Continuation<? super j0> continuation) {
            Object objD = C2560j1.d(h0Var, new C0614a(c.this, null), continuation);
            return objD == q30.b.f() ? objD : j0.f45804a;
        }
    }

    public c(z30.a<j0> aVar) {
        this.onHandwritingSlopExceeded = aVar;
    }

    @Override // n5.w1
    public void E1() {
        this.suspendingPointerInputModifierNode.E1();
    }

    @Override // t4.j
    public void F(k0 focusState) {
        this.focused = focusState.a();
    }

    @Override // n5.w1
    public long g1() {
        return b.a().a(n5.k.m(this));
    }

    public final z30.a<j0> g3() {
        return this.onHandwritingSlopExceeded;
    }

    @Override // n5.w1
    public void h0(n pointerEvent, h5.p pass, long bounds) {
        this.suspendingPointerInputModifierNode.h0(pointerEvent, pass, bounds);
    }

    public final void h3(z30.a<j0> aVar) {
        this.onHandwritingSlopExceeded = aVar;
    }
}
