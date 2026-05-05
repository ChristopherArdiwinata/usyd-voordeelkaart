package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;

/* JADX INFO: renamed from: f8.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: GlanceAppWidget.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0003\u001a\"\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lf8/e0;", "Lkotlin/Function0;", "Ll30/j0;", "content", "", "a", "(Lf8/e0;Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "glance-appwidget_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1915f0 {

    /* JADX INFO: renamed from: f8.f0$a */
    /* JADX INFO: compiled from: GlanceAppWidget.kt */
    @f(c = "androidx.glance.appwidget.GlanceAppWidgetKt", f = "GlanceAppWidget.kt", l = {284}, m = "provideContent")
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f27700a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f27701b;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f27700a = obj;
            this.f27701b |= Integer.MIN_VALUE;
            return C1915f0.a(null, null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(kotlin.AbstractC1912e0 r3, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r4, kotlin.coroutines.Continuation<?> r5) {
        /*
            boolean r3 = r5 instanceof kotlin.C1915f0.a
            if (r3 == 0) goto L13
            r3 = r5
            f8.f0$a r3 = (kotlin.C1915f0.a) r3
            int r0 = r3.f27701b
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r3.f27701b = r0
            goto L18
        L13:
            f8.f0$a r3 = new f8.f0$a
            r3.<init>(r5)
        L18:
            java.lang.Object r5 = r3.f27700a
            java.lang.Object r0 = q30.b.f()
            int r1 = r3.f27701b
            r2 = 1
            if (r1 == 0) goto L31
            if (r1 == r2) goto L2d
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L2d:
            l30.v.b(r5)
            goto L4b
        L31:
            l30.v.b(r5)
            p30.h r5 = r3.getContext()
            f8.o$b r1 = kotlin.InterfaceC1941o.INSTANCE
            p30.h$b r5 = r5.get(r1)
            f8.o r5 = (kotlin.InterfaceC1941o) r5
            if (r5 == 0) goto L51
            r3.f27701b = r2
            java.lang.Object r3 = r5.o0(r4, r3)
            if (r3 != r0) goto L4b
            return r0
        L4b:
            kotlin.KotlinNothingValueException r3 = new kotlin.KotlinNothingValueException
            r3.<init>()
            throw r3
        L51:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "provideContent requires a ContentReceiver and should only be called from GlanceAppWidget.provideGlance"
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C1915f0.a(f8.e0, z30.p, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
