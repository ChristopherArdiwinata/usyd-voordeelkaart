package j3;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.InterfaceC2371a0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;
import l30.v;
import n2.c2;
import z30.p;
import z30.s;

/* JADX INFO: compiled from: BasicTextContextMenuProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001:\u0001\fB-\u0012$\u0010\b\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00070\u0002¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000f\u001a\u00020\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0012R2\u0010\b\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00070\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R7\u0010 \u001a\b\u0018\u00010\u0018R\u00020\u00002\f\u0010\u0019\u001a\b\u0018\u00010\u0018R\u00020\u00008B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lj3/c;", "Lj3/k;", "Lkotlin/Function3;", "Lf3/g;", "Lj3/j;", "Lkotlin/Function0;", "Ll5/a0;", "Ll30/j0;", "contextMenuBlock", "<init>", "(Lz30/s;)V", "dataProvider", "a", "(Lj3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "anchorLayoutCoordinates", "d", "(Lz30/a;Lz3/q;I)V", "h", "()V", "Lz30/s;", "Ln2/c2;", "b", "Ln2/c2;", "mutatorMutex", "Lj3/c$a;", "<set-?>", "c", "Lz3/i2;", "i", "()Lj3/c$a;", "j", "(Lj3/c$a;)V", "session", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final s<f3.g, j, z30.a<? extends InterfaceC2371a0>, InterfaceC3901q, Integer, j0> contextMenuBlock;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final c2 mutatorMutex = new c2();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 session = C3886n5.e(null, null, 2, null);

    /* JADX INFO: compiled from: BasicTextContextMenuProvider.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000f¨\u0006\u0011"}, d2 = {"Lj3/c$a;", "Lf3/g;", "Lj3/j;", "dataProvider", "<init>", "(Lj3/c;Lj3/j;)V", "Ll30/j0;", "close", "()V", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lj3/j;", "b", "()Lj3/j;", "Lh70/g;", "Lh70/g;", "channel", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private final class a implements f3.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final j dataProvider;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final h70.g<j0> channel = h70.j.b(0, null, null, 7, null);

        public a(j jVar) {
            this.dataProvider = jVar;
        }

        public final Object a(Continuation<? super j0> continuation) {
            Object objH = this.channel.h(continuation);
            return objH == q30.b.f() ? objH : j0.f45804a;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final j getDataProvider() {
            return this.dataProvider;
        }

        @Override // f3.g
        public void close() {
            this.channel.a(j0.f45804a);
        }
    }

    /* JADX INFO: compiled from: BasicTextContextMenuProvider.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProvider$showTextContextMenu$2", f = "BasicTextContextMenuProvider.kt", l = {130}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "<anonymous>", "()V"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f41008a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f41010c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(a aVar, Continuation<? super b> continuation) {
            super(1, continuation);
            this.f41010c = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return c.this.new b(this.f41010c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f41008a;
            try {
                if (i11 == 0) {
                    v.b(obj);
                    c.this.j(this.f41010c);
                    a aVar = this.f41010c;
                    this.f41008a = 1;
                    if (aVar.a(this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    v.b(obj);
                }
                c.this.j(null);
                return j0.f45804a;
            } catch (Throwable th2) {
                c.this.j(null);
                throw th2;
            }
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super j0> continuation) {
            return ((b) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c(s<? super f3.g, ? super j, ? super z30.a<? extends InterfaceC2371a0>, ? super InterfaceC3901q, ? super Integer, j0> sVar) {
        this.contextMenuBlock = sVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e(c cVar, z30.a aVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        cVar.d(aVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f(c cVar, z30.a aVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        cVar.d(aVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final a i() {
        return (a) this.session.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j(a aVar) {
        this.session.setValue(aVar);
    }

    @Override // j3.k
    public Object a(j jVar, Continuation<? super j0> continuation) {
        Object objE = c2.e(this.mutatorMutex, null, new b(new a(jVar), null), continuation, 1, null);
        return objE == q30.b.f() ? objE : j0.f45804a;
    }

    public final void d(final z30.a<? extends InterfaceC2371a0> aVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        final z30.a<? extends InterfaceC2371a0> aVar2;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(723898654);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(aVar) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.X(this) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(723898654, i12, -1, "androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProvider.ContextMenu (BasicTextContextMenuProvider.kt:137)");
            }
            a aVarI = i();
            if (aVarI == null) {
                if (C3804c0.m()) {
                    C3804c0.p();
                }
                InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
                if (interfaceC3878m4M != null) {
                    interfaceC3878m4M.a(new p() { // from class: j3.a
                        @Override // z30.p
                        public final Object invoke(Object obj, Object obj2) {
                            return c.e(this.f40996a, aVar, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            aVar2 = aVar;
            this.contextMenuBlock.y(aVarI, aVarI.getDataProvider(), aVar2, interfaceC3901qJ, Integer.valueOf((i12 << 6) & 896));
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            aVar2 = aVar;
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M2 = interfaceC3901qJ.m();
        if (interfaceC3878m4M2 != null) {
            interfaceC3878m4M2.a(new p() { // from class: j3.b
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return c.f(this.f40999a, aVar2, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void h() {
        a aVarI = i();
        if (aVarI != null) {
            aVarI.close();
        }
    }
}
