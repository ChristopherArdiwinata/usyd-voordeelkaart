package kotlin;

import com.adyen.threeds2.R;
import f70.o0;
import java.io.FileNotFoundException;
import kotlin.C3905q3;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import l30.j0;
import l30.v;
import lm.i;
import lm.l;
import q30.b;
import z30.p;

/* JADX INFO: renamed from: tb0.l7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KVLottie.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a3\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0001\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\r²\u0006\u000e\u0010\n\u001a\u0004\u0018\u00010\t8\nX\u008a\u0084\u0002²\u0006\f\u0010\f\u001a\u00020\u000b8\nX\u008a\u0084\u0002"}, d2 = {"Lo4/m;", "modifier", "", "rawResId", "Lkotlin/Function0;", "Ll30/j0;", "onComplete", "d", "(Lo4/m;ILz30/a;Lz3/q;II)V", "Lhm/f;", "composition", "", "progress", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3082l7 {

    /* JADX INFO: renamed from: tb0.l7$a */
    /* JADX INFO: compiled from: KVLottie.kt */
    @f(c = "nl.kruidvat.customer.app.ui.common.KVLottieKt$KVLottie$2$1", f = "KVLottie.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f72339a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.a<j0> f72340b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ i f72341c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(z30.a<j0> aVar, i iVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f72340b = aVar;
            this.f72341c = iVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f72340b, this.f72341c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.f();
            if (this.f72339a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            if (C3082l7.g(this.f72341c) > 0.9f) {
                this.f72340b.invoke();
            }
            return j0.f45804a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void d(o4.m r26, final int r27, z30.a<l30.j0> r28, kotlin.InterfaceC3901q r29, final int r30, final int r31) throws java.io.FileNotFoundException {
        /*
            Method dump skipped, instruction units count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3082l7.d(o4.m, int, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e() {
        return j0.f45804a;
    }

    private static final hm.f f(l lVar) {
        return lVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float g(i iVar) {
        return iVar.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float h(i iVar) {
        return g(iVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(o4.m mVar, int i11, z30.a aVar, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) throws FileNotFoundException {
        d(mVar, i11, aVar, interfaceC3901q, C3905q3.a(i12 | 1), i13);
        return j0.f45804a;
    }
}
