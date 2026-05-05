package r2;

import com.adyen.threeds2.R;
import f70.o0;
import java.util.ArrayList;
import java.util.List;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3886n5;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;
import l30.v;
import r2.o;

/* JADX INFO: compiled from: PressInteraction.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lr2/k;", "Lz3/t5;", "", "a", "(Lr2/k;Lz3/q;I)Lz3/t5;", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p {

    /* JADX INFO: compiled from: PressInteraction.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.interaction.PressInteractionKt$collectIsPressedAsState$1$1", f = "PressInteraction.kt", l = {R.styleable.AppCompatTheme_listPreferredItemPaddingStart}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f64445a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ k f64446b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f64447c;

        /* JADX INFO: renamed from: r2.p$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PressInteraction.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C1000a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ List<o.b> f64448a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ InterfaceC3848i2<Boolean> f64449b;

            C1000a(List<o.b> list, InterfaceC3848i2<Boolean> interfaceC3848i2) {
                this.f64448a = list;
                this.f64449b = interfaceC3848i2;
            }

            @Override // i70.h
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(j jVar, Continuation<? super j0> continuation) {
                if (jVar instanceof o.b) {
                    this.f64448a.add(jVar);
                } else if (jVar instanceof o.c) {
                    this.f64448a.remove(((o.c) jVar).getPress());
                } else if (jVar instanceof o.a) {
                    this.f64448a.remove(((o.a) jVar).getPress());
                }
                this.f64449b.setValue(kotlin.coroutines.jvm.internal.b.a(!this.f64448a.isEmpty()));
                return j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(k kVar, InterfaceC3848i2<Boolean> interfaceC3848i2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f64446b = kVar;
            this.f64447c = interfaceC3848i2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f64446b, this.f64447c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f64445a;
            if (i11 == 0) {
                v.b(obj);
                ArrayList arrayList = new ArrayList();
                i70.g<j> gVarC = this.f64446b.c();
                C1000a c1000a = new C1000a(arrayList, this.f64447c);
                this.f64445a = 1;
                if (gVarC.collect(c1000a, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            return j0.f45804a;
        }
    }

    public static final InterfaceC3928t5<Boolean> a(k kVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-1692965168, i11, -1, "androidx.compose.foundation.interaction.collectIsPressedAsState (PressInteraction.kt:80)");
        }
        Object objE = interfaceC3901q.E();
        InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
        if (objE == companion.a()) {
            objE = C3886n5.e(Boolean.FALSE, null, 2, null);
            interfaceC3901q.w(objE);
        }
        InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
        int i12 = i11 & 14;
        boolean z11 = ((i12 ^ 6) > 4 && interfaceC3901q.X(kVar)) || (i11 & 6) == 4;
        Object objE2 = interfaceC3901q.E();
        if (z11 || objE2 == companion.a()) {
            objE2 = new a(kVar, interfaceC3848i2, null);
            interfaceC3901q.w(objE2);
        }
        C3833g1.f(kVar, (z30.p) objE2, interfaceC3901q, i12);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return interfaceC3848i2;
    }
}
