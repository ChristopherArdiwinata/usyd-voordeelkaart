package n2;

import android.view.KeyEvent;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.adyen.threeds2.R;
import h5.PointerInputChange;
import java.util.List;
import kotlin.C2517a3;
import kotlin.InterfaceC2626z1;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import n2.h0;

/* JADX INFO: compiled from: Clickable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0011\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u000eH\u0016¢\u0006\u0004\b!\u0010\"JS\u0010#\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00062\u0006\u0010&\u001a\u00020%H\u0004¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u00062\u0006\u0010&\u001a\u00020%H\u0004¢\u0006\u0004\b)\u0010(R\u001a\u0010-\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\f\n\u0004\b*\u0010+\u0012\u0004\b,\u0010\"R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u00062"}, d2 = {"Ln2/h0;", "Ln2/d;", "Lr2/m;", "interactionSource", "Ln2/t1;", "indicationNodeFactory", "", "useLocalIndication", "enabled", "", "onClickLabel", "Lu5/l;", "role", "Lkotlin/Function0;", "Ll30/j0;", "onClick", "<init>", "(Lr2/m;Ln2/t1;ZZLjava/lang/String;Lu5/l;Lz30/a;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ll6/s;", "size", "Lu4/k;", "O3", "(J)J", "Lh5/v0;", "s3", "()Lh5/v0;", "Lh5/n;", "pointerEvent", "Lh5/p;", "pass", "bounds", "h0", "(Lh5/n;Lh5/p;J)V", "E1", "()V", "P3", "(Lr2/m;Ln2/t1;ZZLjava/lang/String;Lu5/l;Lz30/a;)V", "Lf5/b;", "event", "G3", "(Landroid/view/KeyEvent;)Z", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21756q, "a2", "Z", "isSuspendingPointerInputEnabled$annotations", "isSuspendingPointerInputEnabled", "Lh5/z;", "b2", "Lh5/z;", "downEvent", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class h0 extends d {

    /* JADX INFO: renamed from: a2, reason: collision with root package name and from kotlin metadata */
    private final boolean isSuspendingPointerInputEnabled;

    /* JADX INFO: renamed from: b2, reason: collision with root package name and from kotlin metadata */
    private PointerInputChange downEvent;

    /* JADX INFO: compiled from: Clickable.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: n2.h0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Clickable.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.ClickableNode$createPointerInputNodeIfNeeded$1$1", f = "Clickable.kt", l = {885}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lp2/z1;", "Lu4/e;", "offset", "Ll30/j0;", "<anonymous>", "(Lp2/z1;Lu4/e;)V"}, k = 3, mv = {2, 0, 0})
        static final class C0767a extends kotlin.coroutines.jvm.internal.m implements z30.q<InterfaceC2626z1, u4.e, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f50637a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f50638b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            /* synthetic */ long f50639c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ h0 f50640d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0767a(h0 h0Var, Continuation<? super C0767a> continuation) {
                super(3, continuation);
                this.f50640d = h0Var;
            }

            public final Object c(InterfaceC2626z1 interfaceC2626z1, long j11, Continuation<? super l30.j0> continuation) {
                C0767a c0767a = new C0767a(this.f50640d, continuation);
                c0767a.f50638b = interfaceC2626z1;
                c0767a.f50639c = j11;
                return c0767a.invokeSuspend(l30.j0.f45804a);
            }

            @Override // z30.q
            public /* bridge */ /* synthetic */ Object invoke(InterfaceC2626z1 interfaceC2626z1, u4.e eVar, Continuation<? super l30.j0> continuation) {
                return c(interfaceC2626z1, eVar.getPackedValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f50637a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    InterfaceC2626z1 interfaceC2626z1 = (InterfaceC2626z1) this.f50638b;
                    long j11 = this.f50639c;
                    if (this.f50640d.getEnabled()) {
                        h0 h0Var = this.f50640d;
                        this.f50637a = 1;
                        if (h0Var.z3(interfaceC2626z1, j11, this) == objF) {
                            return objF;
                        }
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                }
                return l30.j0.f45804a;
            }
        }

        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 b(h0 h0Var, u4.e eVar) {
            if (h0Var.getEnabled()) {
                h0Var.y3().invoke();
            }
            return l30.j0.f45804a;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(h5.h0 h0Var, Continuation<? super l30.j0> continuation) {
            C0767a c0767a = new C0767a(h0.this, null);
            final h0 h0Var2 = h0.this;
            Object objI = C2517a3.i(h0Var, c0767a, new z30.l() { // from class: n2.g0
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return h0.a.b(h0Var2, (u4.e) obj);
                }
            }, continuation);
            return objI == q30.b.f() ? objI : l30.j0.f45804a;
        }
    }

    public /* synthetic */ h0(r2.m mVar, t1 t1Var, boolean z11, boolean z12, String str, u5.l lVar, z30.a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(mVar, t1Var, z11, z12, str, lVar, aVar);
    }

    private final long O3(long size) {
        long jI2 = n5.k.m(this).i2(((androidx.compose.ui.platform.h3) n5.i.a(this, androidx.compose.ui.platform.c1.u())).e());
        float fMax = Math.max(0.0f, Float.intBitsToFloat((int) (jI2 >> 32)) - ((int) (size >> 32))) / 2.0f;
        return u4.k.d((((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (jI2 & 4294967295L)) - ((int) (size & 4294967295L))) / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(fMax) << 32));
    }

    @Override // n2.d, n5.w1
    public void E1() {
        super.E1();
        if (this.downEvent != null) {
            this.downEvent = null;
            A3(false);
        }
    }

    @Override // n2.d
    protected final boolean G3(KeyEvent event) {
        return false;
    }

    @Override // n2.d
    protected final boolean H3(KeyEvent event) {
        y3().invoke();
        return true;
    }

    public final void P3(r2.m interactionSource, t1 indicationNodeFactory, boolean useLocalIndication, boolean enabled, String onClickLabel, u5.l role, z30.a<l30.j0> onClick) {
        N3(interactionSource, indicationNodeFactory, useLocalIndication, enabled, onClickLabel, role, onClick);
    }

    @Override // n2.d, n5.w1
    public void h0(h5.n pointerEvent, h5.p pass, long bounds) {
        super.h0(pointerEvent, pass, bounds);
        if (this.isSuspendingPointerInputEnabled) {
            return;
        }
        if (pass != h5.p.Main) {
            if (pass != h5.p.Final || this.downEvent == null) {
                return;
            }
            List<PointerInputChange> listC = pointerEvent.c();
            int size = listC.size();
            for (int i11 = 0; i11 < size; i11++) {
                PointerInputChange pointerInputChange = listC.get(i11);
                if (pointerInputChange.p() && !kotlin.jvm.internal.s.e(pointerInputChange, this.downEvent)) {
                    this.downEvent = null;
                    A3(false);
                    return;
                }
            }
            return;
        }
        PointerInputChange pointerInputChange2 = this.downEvent;
        if (pointerInputChange2 == null) {
            if (C2517a3.n(pointerEvent, true, false, 2, null)) {
                PointerInputChange pointerInputChange3 = pointerEvent.c().get(0);
                pointerInputChange3.a();
                this.downEvent = pointerInputChange3;
                if (getEnabled()) {
                    D3(pointerInputChange3.getPosition(), false);
                    return;
                }
                return;
            }
            return;
        }
        List<PointerInputChange> listC2 = pointerEvent.c();
        int size2 = listC2.size();
        for (int i12 = 0; i12 < size2; i12++) {
            if (!h5.o.c(listC2.get(i12))) {
                long jO3 = O3(bounds);
                List<PointerInputChange> listC3 = pointerEvent.c();
                int size3 = listC3.size();
                for (int i13 = 0; i13 < size3; i13++) {
                    PointerInputChange pointerInputChange4 = listC3.get(i13);
                    if (pointerInputChange4.p() || h5.o.f(pointerInputChange4, bounds, jO3)) {
                        this.downEvent = null;
                        A3(false);
                        return;
                    }
                }
                return;
            }
        }
        pointerEvent.c().get(0).a();
        if (getEnabled()) {
            C3(pointerInputChange2.getPosition(), false);
            y3().invoke();
        }
        this.downEvent = null;
    }

    @Override // n2.d
    public h5.v0 s3() {
        if (this.isSuspendingPointerInputEnabled) {
            return h5.t0.a(new a());
        }
        return null;
    }

    private h0(r2.m mVar, t1 t1Var, boolean z11, boolean z12, String str, u5.l lVar, z30.a<l30.j0> aVar) {
        super(mVar, t1Var, z11, z12, str, lVar, aVar, null);
        this.isSuspendingPointerInputEnabled = (q0.isDetectTapGesturesImmediateCoroutineDispatchEnabled && q0.isNonSuspendingPointerInputInClickableEnabled) ? false : true;
    }
}
