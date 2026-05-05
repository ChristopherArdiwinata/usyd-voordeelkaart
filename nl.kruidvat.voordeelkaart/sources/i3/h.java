package i3;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.adyen.threeds2.R;
import f3.TextContextMenuData;
import f70.o0;
import h5.h0;
import h5.t0;
import kotlin.C3837g5;
import kotlin.InterfaceC2371a0;
import kotlin.InterfaceC3848i2;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import n5.v;

/* JADX INFO: compiled from: TextContextMenuGesturesModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0002\u0018\u0000 \u001d2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u001e\u001fB-\u0012$\u0010\t\u001a \b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u000eJ3\u0010\u000f\u001a\u00020\u00072$\u0010\t\u001a \b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0004¢\u0006\u0004\b\u000f\u0010\u000bJ\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R4\u0010\t\u001a \b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R/\u0010\u001c\u001a\u0004\u0018\u00010\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u00108B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u0013¨\u0006 "}, d2 = {"Li3/h;", "Ln5/m;", "Ln5/h;", "Ln5/v;", "Lkotlin/Function2;", "Lu4/e;", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "", "onPreShowContextMenu", "<init>", "(Lz30/p;)V", "localClickOffset", "k3", "(J)V", "l3", "Ll5/a0;", "coordinates", "s", "(Ll5/a0;)V", "r", "Lz30/p;", "<set-?>", "x", "Lz3/i2;", "i3", "()Ll5/a0;", "j3", "localCoordinates", "y", "c", "b", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class h extends n5.m implements n5.h, v {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final c f36515y = new c(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private z30.p<? super u4.e, ? super Continuation<? super j0>, ? extends Object> onPreShowContextMenu;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 localCoordinates = C3837g5.i(null, C3837g5.k());

    /* JADX INFO: compiled from: TextContextMenuGesturesModifier.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: i3.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TextContextMenuGesturesModifier.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final /* synthetic */ class C0507a extends kotlin.jvm.internal.p implements z30.l<u4.e, j0> {
            C0507a(Object obj) {
                super(1, obj, h.class, "tryShowContextMenu", "tryShowContextMenu-k-4lQ0M(J)V", 0);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ j0 invoke(u4.e eVar) {
                m(eVar.getPackedValue());
                return j0.f45804a;
            }

            public final void m(long j11) {
                ((h) this.receiver).k3(j11);
            }
        }

        a() {
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(h0 h0Var, Continuation<? super j0> continuation) {
            Object objC = g3.a.c(h0Var, new C0507a(h.this), continuation);
            return objC == q30.b.f() ? objC : j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: TextContextMenuGesturesModifier.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Li3/h$b;", "Lj3/j;", "Lu4/e;", "localClickOffset", "<init>", "(Li3/h;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ll5/a0;", "destinationCoordinates", "y1", "(Ll5/a0;)J", "Lu4/g;", "D1", "(Ll5/a0;)Lu4/g;", "Lf3/c;", "u0", "()Lf3/c;", "a", "J", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private final class b implements j3.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final long localClickOffset;

        public /* synthetic */ b(h hVar, long j11, DefaultConstructorMarker defaultConstructorMarker) {
            this(j11);
        }

        @Override // j3.j
        public u4.g D1(InterfaceC2371a0 destinationCoordinates) {
            return u4.h.c(y1(destinationCoordinates), u4.k.INSTANCE.b());
        }

        @Override // j3.j
        public TextContextMenuData u0() {
            return l.c(h.this);
        }

        @Override // j3.j
        public long y1(InterfaceC2371a0 destinationCoordinates) {
            InterfaceC2371a0 interfaceC2371a0I3 = h.this.i3();
            if (interfaceC2371a0I3 != null) {
                return destinationCoordinates.Z(interfaceC2371a0I3, this.localClickOffset);
            }
            s2.e.d("Tried to open context menu before the anchor was placed.");
            throw new KotlinNothingValueException();
        }

        private b(long j11) {
            this.localClickOffset = j11;
        }
    }

    /* JADX INFO: compiled from: TextContextMenuGesturesModifier.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Li3/h$c;", "", "<init>", "()V", "", "MESSAGE", "Ljava/lang/String;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    /* JADX INFO: compiled from: TextContextMenuGesturesModifier.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuGestureNode$tryShowContextMenu$1", f = "TextContextMenuGesturesModifier.kt", l = {107, 108}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f36521a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f36523c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ j3.k f36524d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ b f36525e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(long j11, j3.k kVar, b bVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f36523c = j11;
            this.f36524d = kVar;
            this.f36525e = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return h.this.new d(this.f36523c, this.f36524d, this.f36525e, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0042, code lost:
        
            if (r7.a(r1, r6) == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r6.f36521a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                l30.v.b(r7)
                goto L45
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1a:
                l30.v.b(r7)
                goto L38
            L1e:
                l30.v.b(r7)
                i3.h r7 = i3.h.this
                z30.p r7 = i3.h.g3(r7)
                if (r7 == 0) goto L38
                long r4 = r6.f36523c
                u4.e r1 = u4.e.d(r4)
                r6.f36521a = r3
                java.lang.Object r7 = r7.invoke(r1, r6)
                if (r7 != r0) goto L38
                goto L44
            L38:
                j3.k r7 = r6.f36524d
                i3.h$b r1 = r6.f36525e
                r6.f36521a = r2
                java.lang.Object r7 = r7.a(r1, r6)
                if (r7 != r0) goto L45
            L44:
                return r0
            L45:
                l30.j0 r7 = l30.j0.f45804a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: i3.h.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public h(z30.p<? super u4.e, ? super Continuation<? super j0>, ? extends Object> pVar) {
        this.onPreShowContextMenu = pVar;
        Z2(t0.a(new a()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC2371a0 i3() {
        return (InterfaceC2371a0) this.localCoordinates.getValue();
    }

    private final void j3(InterfaceC2371a0 interfaceC2371a0) {
        this.localCoordinates.setValue(interfaceC2371a0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k3(long localClickOffset) {
        j3.k kVar = (j3.k) n5.i.a(this, j3.n.e());
        if (kVar == null) {
            return;
        }
        f70.k.d(y2(), null, null, new d(localClickOffset, kVar, new b(this, localClickOffset, null), null), 3, null);
    }

    public final void l3(z30.p<? super u4.e, ? super Continuation<? super j0>, ? extends Object> onPreShowContextMenu) {
        this.onPreShowContextMenu = onPreShowContextMenu;
    }

    @Override // n5.v
    public void s(InterfaceC2371a0 coordinates) {
        j3(coordinates);
    }
}
