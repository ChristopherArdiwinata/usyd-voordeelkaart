package kf;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import l30.u;

/* JADX INFO: compiled from: DefaultPublicKeyRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0096@ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\r\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u000f"}, d2 = {"Lkf/b;", "Lkf/f;", "Lkf/g;", "publicKeyService", "<init>", "(Lkf/g;)V", "Lcom/adyen/checkout/core/Environment;", "environment", "", "clientKey", "Ll30/u;", "a", "(Lcom/adyen/checkout/core/Environment;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkf/g;", "b", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final g publicKeyService;

    /* JADX INFO: renamed from: kf.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultPublicKeyRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.components.core.internal.data.api.DefaultPublicKeyRepository", f = "DefaultPublicKeyRepository.kt", l = {29}, m = "fetchPublicKey-0E7RQCE")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class C0631b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f44428a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f44429b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f44430c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f44431d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f44432e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        /* synthetic */ Object f44433f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f44435h;

        C0631b(Continuation<? super C0631b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f44433f = obj;
            this.f44435h |= Integer.MIN_VALUE;
            Object objA = b.this.a(null, null, this);
            return objA == q30.b.f() ? objA : u.a(objA);
        }
    }

    public b(g publicKeyService) {
        s.i(publicKeyService, "publicKeyService");
        this.publicKeyService = publicKeyService;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d5 A[Catch: all -> 0x0097, CancellationException -> 0x0099, TryCatch #4 {CancellationException -> 0x0099, all -> 0x0097, blocks: (B:38:0x00c7, B:41:0x00d0, B:42:0x00d5, B:44:0x00d9, B:46:0x00e2, B:45:0x00df, B:19:0x0049, B:21:0x0059, B:25:0x007c, B:24:0x0076, B:30:0x009b), top: B:54:0x0049 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00be -> B:37:0x00c1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00cd -> B:41:0x00d0). Please report as a decompilation issue!!! */
    @Override // kf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(com.adyen.checkout.core.Environment r10, java.lang.String r11, kotlin.coroutines.Continuation<? super l30.u<java.lang.String>> r12) {
        /*
            Method dump skipped, instruction units count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kf.b.a(com.adyen.checkout.core.Environment, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
