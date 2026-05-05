package androidx.core.view;

import android.view.View;
import android.view.ViewParent;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: View.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\"\u001b\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u001b\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00000\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004¨\u0006\b"}, d2 = {"Landroid/view/View;", "Lw60/h;", "Landroid/view/ViewParent;", "b", "(Landroid/view/View;)Lw60/h;", "ancestors", "a", "allViews", "core-ktx_release"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class t0 {

    /* JADX INFO: compiled from: View.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.core.view.ViewKt$allViews$1", f = "View.kt", l = {410, 412}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lw60/j;", "Landroid/view/View;", "Ll30/j0;", "<anonymous>", "(Lw60/j;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.coroutines.jvm.internal.k implements z30.p<w60.j<? super View>, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6681b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f6682c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ View f6683d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(View view, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f6683d = view;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w60.j<? super View> jVar, Continuation<? super l30.j0> continuation) {
            return ((a) create(jVar, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f6683d, continuation);
            aVar.f6682c = obj;
            return aVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x004c, code lost:
        
            if (r1.d(r5, r4) == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r4.f6681b
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                l30.v.b(r5)
                goto L4f
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1a:
                java.lang.Object r1 = r4.f6682c
                w60.j r1 = (w60.j) r1
                l30.v.b(r5)
                goto L37
            L22:
                l30.v.b(r5)
                java.lang.Object r5 = r4.f6682c
                r1 = r5
                w60.j r1 = (w60.j) r1
                android.view.View r5 = r4.f6683d
                r4.f6682c = r1
                r4.f6681b = r3
                java.lang.Object r5 = r1.b(r5, r4)
                if (r5 != r0) goto L37
                goto L4e
            L37:
                android.view.View r5 = r4.f6683d
                boolean r3 = r5 instanceof android.view.ViewGroup
                if (r3 == 0) goto L4f
                android.view.ViewGroup r5 = (android.view.ViewGroup) r5
                w60.h r5 = androidx.core.view.s0.b(r5)
                r3 = 0
                r4.f6682c = r3
                r4.f6681b = r2
                java.lang.Object r5 = r1.d(r5, r4)
                if (r5 != r0) goto L4f
            L4e:
                return r0
            L4f:
                l30.j0 r5 = l30.j0.f45804a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.t0.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: View.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class b extends kotlin.jvm.internal.p implements z30.l<ViewParent, ViewParent> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f6684b = new b();

        b() {
            super(1, ViewParent.class, "getParent", "getParent()Landroid/view/ViewParent;", 0);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final ViewParent invoke(ViewParent viewParent) {
            return viewParent.getParent();
        }
    }

    public static final w60.h<View> a(View view) {
        return w60.k.b(new a(view, null));
    }

    public static final w60.h<ViewParent> b(View view) {
        return w60.k.n(view.getParent(), b.f6684b);
    }
}
