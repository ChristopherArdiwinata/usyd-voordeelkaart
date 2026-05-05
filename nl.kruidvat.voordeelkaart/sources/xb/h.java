package xb;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import lc.ImageRequest;
import xb.e;

/* JADX INFO: compiled from: LocalAsyncImagePreviewHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bç\u0080\u0001\u0018\u0000 \u00072\u00020\u0001:\u0001\tJ \u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H¦@¢\u0006\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lxb/h;", "", "Lwb/s;", "imageLoader", "Llc/f;", "request", "Lxb/e$c;", "a", "(Lwb/s;Llc/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "coil-compose-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface h {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f86552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f86545b = a.f86546c;

    /* JADX INFO: compiled from: LocalAsyncImagePreviewHandler.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f86546c = new a();

        /* JADX INFO: renamed from: xb.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LocalAsyncImagePreviewHandler.kt */
        @kotlin.coroutines.jvm.internal.f(c = "coil3.compose.AsyncImagePreviewHandler$Companion$Default$1", f = "LocalAsyncImagePreviewHandler.kt", l = {38}, m = "handle")
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C1280a extends kotlin.coroutines.jvm.internal.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f86547a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f86548b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            /* synthetic */ Object f86549c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            int f86551e;

            C1280a(Continuation<? super C1280a> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f86549c = obj;
                this.f86551e |= Integer.MIN_VALUE;
                return a.this.a(null, null, this);
            }
        }

        a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // xb.h
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object a(wb.s r5, lc.ImageRequest r6, kotlin.coroutines.Continuation<? super xb.e.c> r7) {
            /*
                r4 = this;
                boolean r0 = r7 instanceof xb.h.a.C1280a
                if (r0 == 0) goto L13
                r0 = r7
                xb.h$a$a r0 = (xb.h.a.C1280a) r0
                int r1 = r0.f86551e
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f86551e = r1
                goto L18
            L13:
                xb.h$a$a r0 = new xb.h$a$a
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.f86549c
                java.lang.Object r1 = q30.b.f()
                int r2 = r0.f86551e
                r3 = 1
                if (r2 == 0) goto L3a
                if (r2 != r3) goto L32
                java.lang.Object r5 = r0.f86548b
                r6 = r5
                lc.f r6 = (lc.ImageRequest) r6
                java.lang.Object r5 = r0.f86547a
                wb.s r5 = (wb.s) r5
                l30.v.b(r7)
                goto L4e
            L32:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L3a:
                l30.v.b(r7)
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.l.a(r5)
                r0.f86547a = r7
                r0.f86548b = r6
                r0.f86551e = r3
                java.lang.Object r7 = r5.c(r6, r0)
                if (r7 != r1) goto L4e
                return r1
            L4e:
                lc.i r7 = (lc.i) r7
                boolean r5 = r7 instanceof lc.SuccessResult
                r0 = 2
                r1 = 0
                r2 = 0
                if (r5 == 0) goto L6b
                xb.e$c$d r5 = new xb.e$c$d
                lc.q r7 = (lc.SuccessResult) r7
                wb.n r3 = r7.getImage()
                android.content.Context r6 = r6.getContext()
                z4.c r6 = xb.n.b(r3, r6, r1, r0, r2)
                r5.<init>(r6, r7)
                return r5
            L6b:
                boolean r5 = r7 instanceof lc.ErrorResult
                if (r5 == 0) goto L85
                xb.e$c$b r5 = new xb.e$c$b
                lc.e r7 = (lc.ErrorResult) r7
                wb.n r3 = r7.getImage()
                if (r3 == 0) goto L81
                android.content.Context r6 = r6.getContext()
                z4.c r2 = xb.n.b(r3, r6, r1, r0, r2)
            L81:
                r5.<init>(r2, r7)
                return r5
            L85:
                kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
                r5.<init>()
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: xb.h.a.a(wb.s, lc.f, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: xb.h$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LocalAsyncImagePreviewHandler.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0001¨\u0006\u0007"}, d2 = {"Lxb/h$b;", "", "<init>", "()V", "Lxb/h;", "Default", "Lxb/h;", "coil-compose-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f86552a = new Companion();

        private Companion() {
        }
    }

    Object a(wb.s sVar, ImageRequest imageRequest, Continuation<? super e.c> continuation);
}
