package i70;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Flow.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0086@¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\u000b\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H¦@¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"Li70/a;", "T", "Li70/g;", "", "<init>", "()V", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class a<T> implements g<T> {

    /* JADX INFO: renamed from: i70.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Flow.kt */
    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.AbstractFlow", f = "Flow.kt", l = {226}, m = "collect")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class C0511a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f36831a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f36832b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a<T> f36833c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f36834d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0511a(a<T> aVar, Continuation<? super C0511a> continuation) {
            super(continuation);
            this.f36833c = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f36832b = obj;
            this.f36834d |= Integer.MIN_VALUE;
            return this.f36833c.collect(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // i70.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object collect(i70.h<? super T> r6, kotlin.coroutines.Continuation<? super l30.j0> r7) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r7 instanceof i70.a.C0511a
            if (r0 == 0) goto L13
            r0 = r7
            i70.a$a r0 = (i70.a.C0511a) r0
            int r1 = r0.f36834d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f36834d = r1
            goto L18
        L13:
            i70.a$a r0 = new i70.a$a
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f36832b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f36834d
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r6 = r0.f36831a
            j70.t r6 = (kotlin.C2364t) r6
            l30.v.b(r7)     // Catch: java.lang.Throwable -> L2d
            goto L4f
        L2d:
            r7 = move-exception
            goto L59
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            l30.v.b(r7)
            j70.t r7 = new j70.t
            p30.h r2 = r0.getContext()
            r7.<init>(r6, r2)
            r0.f36831a = r7     // Catch: java.lang.Throwable -> L55
            r0.f36834d = r3     // Catch: java.lang.Throwable -> L55
            java.lang.Object r6 = r5.f(r7, r0)     // Catch: java.lang.Throwable -> L55
            if (r6 != r1) goto L4e
            return r1
        L4e:
            r6 = r7
        L4f:
            r6.releaseIntercepted()
            l30.j0 r6 = l30.j0.f45804a
            return r6
        L55:
            r6 = move-exception
            r4 = r7
            r7 = r6
            r6 = r4
        L59:
            r6.releaseIntercepted()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: i70.a.collect(i70.h, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public abstract Object f(h<? super T> hVar, Continuation<? super l30.j0> continuation);
}
