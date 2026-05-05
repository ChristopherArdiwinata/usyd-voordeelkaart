package l9;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: FlowExt.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0007\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B7\u0012.\u0010\b\u001a*\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0004¢\u0006\u0004\b\t\u0010\nJ\"\u0010\u000e\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0086@¢\u0006\u0004\b\u000e\u0010\u000fR<\u0010\b\u001a*\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R \u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00110\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Ll9/k1;", "T1", "T2", "", "Lkotlin/Function4;", "Ll9/h;", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "send", "<init>", "(Lz30/r;)V", "", "index", "value", "a", "(ILjava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lz30/r;", "Lf70/x;", "b", "Lf70/x;", "initialDispatched", "Lo70/a;", "c", "Lo70/a;", "lock", "", "d", "[Lf70/x;", "valueReceived", "e", "[Ljava/lang/Object;", "values", "paging-common"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k1<T1, T2> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final z30.r<T1, T2, h, Continuation<? super l30.j0>, Object> send;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final f70.x<l30.j0> initialDispatched;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final o70.a lock;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final f70.x<l30.j0>[] valueReceived;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Object[] values;

    /* JADX INFO: compiled from: FlowExt.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.UnbatchedFlowCombiner", f = "FlowExt.kt", l = {174, 214, 191}, m = "onNext", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f46816a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f46817b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f46818c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f46819d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ k1<T1, T2> f46820e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f46821f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(k1<T1, T2> k1Var, Continuation<? super a> continuation) {
            super(continuation);
            this.f46820e = k1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f46819d = obj;
            this.f46821f |= Integer.MIN_VALUE;
            return this.f46820e.a(0, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public k1(z30.r<? super T1, ? super T2, ? super h, ? super Continuation<? super l30.j0>, ? extends Object> send) {
        kotlin.jvm.internal.s.i(send, "send");
        this.send = send;
        this.initialDispatched = f70.z.b(null, 1, null);
        this.lock = o70.g.b(false, 1, null);
        f70.x<l30.j0>[] xVarArr = new f70.x[2];
        for (int i11 = 0; i11 < 2; i11++) {
            xVarArr[i11] = f70.z.b(null, 1, null);
        }
        this.valueReceived = xVarArr;
        Object[] objArr = new Object[2];
        for (int i12 = 0; i12 < 2; i12++) {
            objArr[i12] = n.f46858a;
        }
        this.values = objArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0098 A[Catch: all -> 0x00a5, TryCatch #0 {all -> 0x00a5, blocks: (B:32:0x0091, B:34:0x0098, B:41:0x00ab, B:43:0x00b3, B:46:0x00bd, B:48:0x00c2, B:52:0x00cc, B:50:0x00c7, B:51:0x00ca, B:37:0x00a2), top: B:62:0x0091 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b3 A[Catch: all -> 0x00a5, TryCatch #0 {all -> 0x00a5, blocks: (B:32:0x0091, B:34:0x0098, B:41:0x00ab, B:43:0x00b3, B:46:0x00bd, B:48:0x00c2, B:52:0x00cc, B:50:0x00c7, B:51:0x00ca, B:37:0x00a2), top: B:62:0x0091 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c2 A[Catch: all -> 0x00a5, TryCatch #0 {all -> 0x00a5, blocks: (B:32:0x0091, B:34:0x0098, B:41:0x00ab, B:43:0x00b3, B:46:0x00bd, B:48:0x00c2, B:52:0x00cc, B:50:0x00c7, B:51:0x00ca, B:37:0x00a2), top: B:62:0x0091 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00aa A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(int r13, java.lang.Object r14, kotlin.coroutines.Continuation<? super l30.j0> r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l9.k1.a(int, java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
