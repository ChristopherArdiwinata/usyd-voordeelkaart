package ee0;

import android.graphics.Bitmap;
import com.adyen.threeds2.R;
import com.google.zxing.WriterException;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.C3905q3;
import kotlin.InterfaceC2371a0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import v4.f3;

/* JADX INFO: compiled from: BarcodeImage.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aU\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u0012²\u0006\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u00108\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "", "number", "Ll6/i;", OTUXParamsKeys.OT_UX_HEIGHT, "Lcom/google/zxing/a;", "barcodeFormat", "contentDescription", "Lkotlin/Function1;", "Ll30/j0;", "onClick", "e", "(Lo4/m;Ljava/lang/String;FLcom/google/zxing/a;Ljava/lang/String;Lz30/l;Lz3/q;II)V", "Ll6/s;", "size", "Lv4/f3;", "bitmap", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k {

    /* JADX INFO: compiled from: BarcodeImage.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.utils.BarcodeImageKt$BarcodeImage$2$1", f = "BarcodeImage.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f26246a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<l6.s> f26247b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f26248c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.google.zxing.a f26249d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<f3> f26250e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC3848i2<l6.s> interfaceC3848i2, String str, com.google.zxing.a aVar, InterfaceC3848i2<f3> interfaceC3848i22, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f26247b = interfaceC3848i2;
            this.f26248c = str;
            this.f26249d = aVar;
            this.f26250e = interfaceC3848i22;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f26247b, this.f26248c, this.f26249d, this.f26250e, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws WriterException {
            q30.b.f();
            if (this.f26246a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            InterfaceC3848i2<f3> interfaceC3848i2 = this.f26250e;
            l6.s sVarH = k.h(this.f26247b);
            f3 f3VarC = null;
            if (sVarH != null) {
                String str = this.f26248c;
                com.google.zxing.a aVar = this.f26249d;
                long packedValue = sVarH.getPackedValue();
                Bitmap bitmapB = nl.kruidvat.customer.utils.m0.INSTANCE.b(str, aVar, (int) (packedValue >> 32), (int) (packedValue & 4294967295L));
                if (bitmapB != null) {
                    f3VarC = v4.o0.c(bitmapB);
                }
            }
            k.k(interfaceC3848i2, f3VarC);
            return l30.j0.f45804a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void e(o4.m r23, final java.lang.String r24, final float r25, com.google.zxing.a r26, java.lang.String r27, z30.l<? super java.lang.String, l30.j0> r28, kotlin.InterfaceC3901q r29, final int r30, final int r31) {
        /*
            Method dump skipped, instruction units count: 700
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ee0.k.e(o4.m, java.lang.String, float, com.google.zxing.a, java.lang.String, z30.l, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 f(String it) {
        kotlin.jvm.internal.s.i(it, "it");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g(o4.m mVar, String str, float f11, com.google.zxing.a aVar, String str2, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        e(mVar, str, f11, aVar, str2, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l6.s h(InterfaceC3848i2<l6.s> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void i(InterfaceC3848i2<l6.s> interfaceC3848i2, l6.s sVar) {
        interfaceC3848i2.setValue(sVar);
    }

    private static final f3 j(InterfaceC3848i2<f3> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(InterfaceC3848i2<f3> interfaceC3848i2, f3 f3Var) {
        interfaceC3848i2.setValue(f3Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l(z30.l lVar, String str) {
        lVar.invoke(str);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m(InterfaceC3848i2 interfaceC3848i2, InterfaceC2371a0 it) {
        kotlin.jvm.internal.s.i(it, "it");
        i(interfaceC3848i2, l6.s.b(it.b()));
        return l30.j0.f45804a;
    }
}
