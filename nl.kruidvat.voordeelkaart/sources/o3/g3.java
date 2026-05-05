package o3;

import android.content.Context;
import android.os.Build;
import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.C3886n5;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.d4;
import x5.a4;
import x5.z3;

/* JADX INFO: compiled from: TextFieldSelectionManager.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a#\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0014\u0010\n\u001a\u00020\t*\u00020\u0001H\u0080@¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\r\u001a\u00020\t*\u00020\u00012\u0006\u0010\f\u001a\u00020\tH\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011²\u0006\u000e\u0010\u0010\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "Lo3/g2;", "manager", "z", "(Lo4/m;Lo3/g2;)Lo4/m;", "Lf70/o0;", "coroutineScope", "m", "(Lo4/m;Lo3/g2;Lf70/o0;)Lo4/m;", "", "x", "(Lo3/g2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isStartHandle", "y", "(Lo3/g2;Z)Z", "Ll6/s;", "magnifierSize", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g3 {

    /* JADX INFO: compiled from: TextFieldSelectionManager.android.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$addBasicTextFieldTextContextMenuComponents$1$2$1$1", f = "TextFieldSelectionManager.android.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "<anonymous>", "()V"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f55815a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g2 f55816b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(g2 g2Var, Continuation<? super a> continuation) {
            super(1, continuation);
            this.f55816b = g2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Continuation<?> continuation) {
            return new a(this.f55816b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f55815a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            this.f55816b.I();
            return l30.j0.f45804a;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super l30.j0> continuation) {
            return ((a) create(continuation)).invokeSuspend(l30.j0.f45804a);
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionManager.android.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$addBasicTextFieldTextContextMenuComponents$1$2$1$2", f = "TextFieldSelectionManager.android.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "<anonymous>", "()V"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f55817a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g2 f55818b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(g2 g2Var, Continuation<? super b> continuation) {
            super(1, continuation);
            this.f55818b = g2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Continuation<?> continuation) {
            return new b(this.f55818b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f55817a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            g2 g2Var = this.f55818b;
            g2Var.C(g2Var.m0());
            return l30.j0.f45804a;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super l30.j0> continuation) {
            return ((b) create(continuation)).invokeSuspend(l30.j0.f45804a);
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionManager.android.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$addBasicTextFieldTextContextMenuComponents$1$2$1$3", f = "TextFieldSelectionManager.android.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "<anonymous>", "()V"}, k = 3, mv = {2, 0, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f55819a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g2 f55820b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(g2 g2Var, Continuation<? super c> continuation) {
            super(1, continuation);
            this.f55820b = g2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Continuation<?> continuation) {
            return new c(this.f55820b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f55819a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            this.f55820b.w0();
            return l30.j0.f45804a;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super l30.j0> continuation) {
            return ((c) create(continuation)).invokeSuspend(l30.j0.f45804a);
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionManager.android.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$addBasicTextFieldTextContextMenuComponents$1$textFieldSuspendItem$1$1", f = "TextFieldSelectionManager.android.kt", l = {R.styleable.AppCompatTheme_selectableItemBackgroundBorderless}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f55821a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l<Continuation<? super l30.j0>, Object> f55822b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(z30.l<? super Continuation<? super l30.j0>, ? extends Object> lVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f55822b = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new d(this.f55822b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f55821a;
            if (i11 == 0) {
                l30.v.b(obj);
                z30.l<Continuation<? super l30.j0>, Object> lVar = this.f55822b;
                this.f55821a = 1;
                if (lVar.invoke(this) == objF) {
                    return objF;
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final o4.m A(final g2 g2Var, o4.m mVar, InterfaceC3901q interfaceC3901q, int i11) {
        interfaceC3901q.Y(1980580247);
        if (C3804c0.m()) {
            C3804c0.q(1980580247, i11, -1, "androidx.compose.foundation.text.selection.textFieldMagnifier.<anonymous> (TextFieldSelectionManager.android.kt:54)");
        }
        final l6.e eVar = (l6.e) interfaceC3901q.Q(androidx.compose.ui.platform.c1.h());
        Object objE = interfaceC3901q.E();
        InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
        if (objE == companion.a()) {
            objE = C3886n5.e(l6.s.b(l6.s.INSTANCE.a()), null, 2, null);
            interfaceC3901q.w(objE);
        }
        final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
        boolean zG = interfaceC3901q.G(g2Var);
        Object objE2 = interfaceC3901q.E();
        if (zG || objE2 == companion.a()) {
            objE2 = new z30.a() { // from class: o3.z2
                @Override // z30.a
                public final Object invoke() {
                    return g3.D(g2Var, interfaceC3848i2);
                }
            };
            interfaceC3901q.w(objE2);
        }
        z30.a aVar = (z30.a) objE2;
        boolean zX = interfaceC3901q.X(eVar);
        Object objE3 = interfaceC3901q.E();
        if (zX || objE3 == companion.a()) {
            objE3 = new z30.l() { // from class: o3.a3
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return g3.E(eVar, interfaceC3848i2, (z30.a) obj);
                }
            };
            interfaceC3901q.w(objE3);
        }
        o4.m mVarH = o1.h(mVar, aVar, (z30.l) objE3);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return mVarH;
    }

    private static final long B(InterfaceC3848i2<l6.s> interfaceC3848i2) {
        return interfaceC3848i2.getValue().getPackedValue();
    }

    private static final void C(InterfaceC3848i2<l6.s> interfaceC3848i2, long j11) {
        interfaceC3848i2.setValue(l6.s.b(j11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u4.e D(g2 g2Var, InterfaceC3848i2 interfaceC3848i2) {
        return u4.e.d(t2.j(g2Var, B(interfaceC3848i2)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o4.m E(final l6.e eVar, final InterfaceC3848i2 interfaceC3848i2, final z30.a aVar) {
        return n2.a2.f(o4.m.INSTANCE, new z30.l() { // from class: o3.e3
            @Override // z30.l
            public final Object invoke(Object obj) {
                return g3.F(aVar, (l6.e) obj);
            }
        }, null, new z30.l() { // from class: o3.f3
            @Override // z30.l
            public final Object invoke(Object obj) {
                return g3.G(eVar, interfaceC3848i2, (l6.l) obj);
            }
        }, 0.0f, true, 0L, 0.0f, 0.0f, false, n2.m2.INSTANCE.a(), 490, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u4.e F(z30.a aVar, l6.e eVar) {
        return (u4.e) aVar.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 G(l6.e eVar, InterfaceC3848i2 interfaceC3848i2, l6.l lVar) {
        C(interfaceC3848i2, l6.s.c((((long) eVar.O0(l6.l.j(lVar.getPackedValue()))) << 32) | (((long) eVar.O0(l6.l.i(lVar.getPackedValue()))) & 4294967295L)));
        return l30.j0.f45804a;
    }

    public static final o4.m m(o4.m mVar, final g2 g2Var, final f70.o0 o0Var) {
        return i3.m.a(mVar, new z30.p() { // from class: o3.x2
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return g3.n(g2Var, o0Var, (e3.a) obj, (Context) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 n(final g2 g2Var, final f70.o0 o0Var, e3.a aVar, final Context context) {
        boolean zX = g2Var.X();
        x5.e eVarO0 = g2Var.o0();
        z3 z3VarB = null;
        String text = eVarO0 != null ? eVarO0.getText() : null;
        z3 latestSelection = g2Var.getLatestSelection();
        if (latestSelection != null) {
            long packedValue = latestSelection.getPackedValue();
            c6.i0 offsetMapping = g2Var.getOffsetMapping();
            z3VarB = z3.b(a4.b(offsetMapping.b(z3.n(packedValue)), offsetMapping.b(z3.i(packedValue))));
        }
        h0.f(aVar, context, zX, text, z3VarB, g2Var.getPlatformSelectionBehaviors(), new z30.l() { // from class: o3.y2
            @Override // z30.l
            public final Object invoke(Object obj) {
                return g3.o(g2Var, o0Var, context, (e3.a) obj);
            }
        });
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o(final g2 g2Var, f70.o0 o0Var, Context context, e3.a aVar) {
        aVar.d();
        v(aVar, o0Var, context, d4.Cut, g2Var.y(), new a(g2Var, null));
        v(aVar, o0Var, context, d4.Copy, g2Var.x(), new b(g2Var, null));
        v(aVar, o0Var, context, d4.Paste, g2Var.z(), new c(g2Var, null));
        s(aVar, context, d4.SelectAll, g2Var.A(), new z30.a() { // from class: o3.b3
            @Override // z30.a
            public final Object invoke() {
                return Boolean.valueOf(g3.p(g2Var));
            }
        }, new z30.a() { // from class: o3.c3
            @Override // z30.a
            public final Object invoke() {
                return g3.q(g2Var);
            }
        });
        if (Build.VERSION.SDK_INT >= 26) {
            u(aVar, context, d4.Autofill, g2Var.w(), null, new z30.a() { // from class: o3.d3
                @Override // z30.a
                public final Object invoke() {
                    return g3.r(g2Var);
                }
            }, 8, null);
        }
        aVar.d();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p(g2 g2Var) {
        return !g2Var.m0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q(g2 g2Var) {
        g2Var.y0();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r(g2 g2Var) {
        g2Var.v();
        return l30.j0.f45804a;
    }

    private static final void s(e3.a aVar, Context context, d4 d4Var, boolean z11, final z30.a<Boolean> aVar2, final z30.a<l30.j0> aVar3) {
        kotlin.m1.d(aVar, context.getResources(), d4Var, z11, new z30.l() { // from class: o3.v2
            @Override // z30.l
            public final Object invoke(Object obj) {
                return g3.t(aVar3, aVar2, (f3.g) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 t(z30.a aVar, z30.a aVar2, f3.g gVar) {
        aVar.invoke();
        if (aVar2 != null ? ((Boolean) aVar2.invoke()).booleanValue() : true) {
            gVar.close();
        }
        return l30.j0.f45804a;
    }

    static /* synthetic */ void u(e3.a aVar, Context context, d4 d4Var, boolean z11, z30.a aVar2, z30.a aVar3, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            aVar2 = null;
        }
        s(aVar, context, d4Var, z11, aVar2, aVar3);
    }

    private static final void v(e3.a aVar, final f70.o0 o0Var, Context context, d4 d4Var, boolean z11, final z30.l<? super Continuation<? super l30.j0>, ? extends Object> lVar) {
        u(aVar, context, d4Var, z11, null, new z30.a() { // from class: o3.w2
            @Override // z30.a
            public final Object invoke() {
                return g3.w(o0Var, lVar);
            }
        }, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 w(f70.o0 o0Var, z30.l lVar) {
        f70.k.d(o0Var, null, f70.q0.UNDISPATCHED, new d(lVar, null), 1, null);
        return l30.j0.f45804a;
    }

    public static final Object x(g2 g2Var, Continuation<? super Boolean> continuation) {
        androidx.compose.ui.platform.z0 clipboard = g2Var.getClipboard();
        return kotlin.coroutines.jvm.internal.b.a(clipboard != null ? s2.a.a(clipboard) : false);
    }

    public static final boolean y(g2 g2Var, boolean z11) {
        return t2.s(g2Var, z11);
    }

    public static final o4.m z(o4.m mVar, final g2 g2Var) {
        return !n2.a2.d(0, 1, null) ? mVar : o4.k.c(mVar, null, new z30.q() { // from class: o3.u2
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return g3.A(g2Var, (o4.m) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
            }
        }, 1, null);
    }
}
