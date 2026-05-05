package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import l30.j0;
import l30.v;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: ca0.l, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: compiled from: KotlinExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\u001a.\u0010\u0005\u001a\u00020\u00022\u001c\u0010\u0004\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0000H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006\u001aX\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00072\u001c\u0010\u0004\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00002\"\u0010\n\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00030\bH\u0086@¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "", "block", "a", "(Lz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T", "Lkotlin/Function2;", "", "onError", "b", "(Lz30/l;Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1431l {

    /* JADX INFO: renamed from: ca0.l$a */
    /* JADX INFO: compiled from: KotlinExt.kt */
    @f(c = "nl.kruidvat.customer.app.ext.KotlinExtKt$catchSuspend$2", f = "KotlinExt.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Ll30/j0;", "<anonymous>", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends m implements p<Throwable, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f12578a;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Throwable th2, Continuation<? super j0> continuation) {
            return ((a) create(th2, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f12578a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: ca0.l$b */
    /* JADX INFO: compiled from: KotlinExt.kt */
    @f(c = "nl.kruidvat.customer.app.ext.KotlinExtKt", f = "KotlinExt.kt", l = {34, 36}, m = "catchSuspend", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b<T> extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f12579a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f12580b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f12581c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f12582d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f12583e;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f12582d = obj;
            this.f12583e |= Integer.MIN_VALUE;
            return C1431l.b(null, null, this);
        }
    }

    public static final Object a(l<? super Continuation<? super j0>, ? extends Object> lVar, Continuation<? super j0> continuation) {
        Object objB = b(lVar, new a(null), continuation);
        return objB == q30.b.f() ? objB : j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object b(z30.l<? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r5, z30.p<? super java.lang.Throwable, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r6, kotlin.coroutines.Continuation<? super T> r7) {
        /*
            boolean r0 = r7 instanceof kotlin.C1431l.b
            if (r0 == 0) goto L13
            r0 = r7
            ca0.l$b r0 = (kotlin.C1431l.b) r0
            int r1 = r0.f12583e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f12583e = r1
            goto L18
        L13:
            ca0.l$b r0 = new ca0.l$b
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f12582d
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f12583e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4f
            if (r2 == r4) goto L40
            if (r2 != r3) goto L38
            java.lang.Object r5 = r0.f12581c
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            java.lang.Object r5 = r0.f12580b
            z30.p r5 = (z30.p) r5
            java.lang.Object r5 = r0.f12579a
            z30.l r5 = (z30.l) r5
            l30.v.b(r7)
            goto L7f
        L38:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L40:
            java.lang.Object r5 = r0.f12580b
            r6 = r5
            z30.p r6 = (z30.p) r6
            java.lang.Object r5 = r0.f12579a
            z30.l r5 = (z30.l) r5
            l30.v.b(r7)     // Catch: java.lang.Throwable -> L4d
            return r7
        L4d:
            r7 = move-exception
            goto L64
        L4f:
            l30.v.b(r7)
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.l.a(r5)     // Catch: java.lang.Throwable -> L4d
            r0.f12579a = r7     // Catch: java.lang.Throwable -> L4d
            r0.f12580b = r6     // Catch: java.lang.Throwable -> L4d
            r0.f12583e = r4     // Catch: java.lang.Throwable -> L4d
            java.lang.Object r5 = r5.invoke(r0)     // Catch: java.lang.Throwable -> L4d
            if (r5 != r1) goto L63
            goto L7e
        L63:
            return r5
        L64:
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.l.a(r5)
            r0.f12579a = r5
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.l.a(r6)
            r0.f12580b = r5
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.l.a(r7)
            r0.f12581c = r5
            r0.f12583e = r3
            java.lang.Object r7 = r6.invoke(r7, r0)
            if (r7 != r1) goto L7f
        L7e:
            return r1
        L7f:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C1431l.b(z30.l, z30.p, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
