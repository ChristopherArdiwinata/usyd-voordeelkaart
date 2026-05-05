package kotlin;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.oauth.Token;
import f70.o0;
import java.io.File;
import kotlin.C2480i;
import kotlin.C3905q3;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import l30.j0;
import l30.v;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: KVPDFViewer.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001au\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\n0\b2\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\n0\bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lo4/m;", "modifier", "", "url", "userAgent", "Lcom/ovolab/asw/consumer2/network/model/oauth/Token;", "token", "cookie", "Lkotlin/Function1;", "", "Ll30/j0;", "onError", "Ljava/io/File;", "onLoadPdf", "d", "(Lo4/m;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/oauth/Token;Ljava/lang/String;Lz30/l;Lz30/l;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class aa {

    /* JADX INFO: compiled from: KVPDFViewer.kt */
    @f(c = "nl.kruidvat.customer.app.ui.common.KVPDFViewerKt$KVPDFViewer$3$1", f = "KVPDFViewer.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f71494a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2480i f71495b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l<File, j0> f71496c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(C2480i c2480i, l<? super File, j0> lVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f71495b = c2480i;
            this.f71496c = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f71495b, this.f71496c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            File fileC;
            q30.b.f();
            if (this.f71494a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            if (this.f71495b.m() && (fileC = this.f71495b.c()) != null) {
                this.f71496c.invoke(fileC);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: KVPDFViewer.kt */
    @f(c = "nl.kruidvat.customer.app.ui.common.KVPDFViewerKt$KVPDFViewer$4$1", f = "KVPDFViewer.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f71497a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2480i f71498b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l<Throwable, j0> f71499c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(C2480i c2480i, l<? super Throwable, j0> lVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f71498b = c2480i;
            this.f71499c = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f71498b, this.f71499c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f71497a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            Throwable thB = this.f71498b.b();
            if (thB != null) {
                this.f71499c.invoke(thB);
            }
            return j0.f45804a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:168:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void d(o4.m r24, final java.lang.String r25, java.lang.String r26, com.ovolab.asw.consumer2.network.model.oauth.Token r27, java.lang.String r28, z30.l<? super java.lang.Throwable, l30.j0> r29, z30.l<? super java.io.File, l30.j0> r30, kotlin.InterfaceC3901q r31, final int r32, final int r33) {
        /*
            Method dump skipped, instruction units count: 664
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.aa.d(o4.m, java.lang.String, java.lang.String, com.ovolab.asw.consumer2.network.model.oauth.Token, java.lang.String, z30.l, z30.l, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e(Throwable th2) {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f(File file) {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g(o4.m mVar, String str, String str2, Token token, String str3, l lVar, l lVar2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        d(mVar, str, str2, token, str3, lVar, lVar2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
